// OLED demo for the Nexys Video on-board display (Univision UG-2832HSWEG04,
// SSD1306 controller, 128x32 pixels, 4-wire SPI) driven by the SaCriS-V SPI
// master (configuration I_SPI / IMB_SPI, SCLK 5 MHz; the display allows 10 MHz).
//
// Wiring in fpga/nexys_video (see create_project.tcl, section 3.7):
//   SPI SCLK/MOSI        -> oled_sclk / oled_sdin     (CS# is tied to GND on the board)
//   SPI_GPIO bit 0 (CS)  -> oled_vdd  (VDD#, active low: bit 0 = 0 means VDD on)
//   SPI_GPIO bit 1 (DC)  -> oled_dc   (1 = display data, 0 = command)
//   SPI_GPIO bit 2 (RST) -> oled_res  (RES#, active low)
//   SPI_GPIO bit 3 (BL)  -> oled_vbat inverted (VBAT#: bit 3 = 1 means VBAT on)
// After reset SPI_GPIO is 0b0101: both supplies off, RES# released.
//
// The program follows the start-up sequence of the Nexys Video reference manual
// (section 15): VDD on, 1 ms, RES# pulse, configuration commands, VBAT on,
// 100 ms, clear screen, Display On. It then shows two text lines, an uptime
// counter and a bouncing bar. It never writes SIMULATION_END (that would reset
// the core into the bootloader).

#include <stdint.h>
#include "mini_printf.h"

/* SPI master MMIO (0x6600_0000) */
#define SPI_DATA     (*(volatile uint32_t *)0x66000000u)   /* W: enqueue TX byte */
#define SPI_STATUS   (*(volatile uint32_t *)0x66000004u)
#define SPI_GPIO     (*(volatile uint32_t *)0x66000008u)   /* RW: CS, DC, RST, BL */
#define SPI_CTRL     (*(volatile uint32_t *)0x6600000Cu)

#define SPI_TX_READY (1u << 0)
#define SPI_TX_EMPTY (1u << 1)   /* TX FIFO empty and shift register idle */

#define GPIO_VDD_OFF (1u << 0)   /* CS bit  -> VDD#  (1 = off) */
#define GPIO_DC      (1u << 1)
#define GPIO_RES_N   (1u << 2)   /* RST bit -> RES#  (0 = reset asserted) */
#define GPIO_VBAT_ON (1u << 3)   /* BL bit  -> ~VBAT# (1 = on) */

#define GPO            (*(volatile uint32_t *)0x64000FF8u)   /* LEDs 0..7 */

/* ACLINT mtime, 1 MHz (50 MHz / timerTickCompare 50) */
#define MTIME_LO (*(volatile uint32_t *)0x0200BFF8u)
#define MTIME_HI (*(volatile uint32_t *)0x0200BFFCu)

#define OLED_W     128
#define OLED_PAGES 4            /* 32 rows = 4 pages of 8 pixels */
#define FRAME_MS   250

static uint64_t mtime(void) {
  uint32_t hi, lo;
  do {
    hi = MTIME_HI;
    lo = MTIME_LO;
  } while (hi != MTIME_HI);
  return ((uint64_t)hi << 32) | lo;
}

static void delay_us(uint32_t us) {
  uint64_t end = mtime() + us;
  while (mtime() < end) {
  }
}

static void delay_ms(uint32_t ms) {
  delay_us(ms * 1000u);
}

/* ---------------------------------------------------------------- SPI/GPIO */

static uint32_t gpio_shadow = GPIO_VDD_OFF | GPIO_RES_N;   /* hardware reset value */

static void gpio_write(uint32_t v) {
  gpio_shadow = v;
  SPI_GPIO = v;
}

static void spi_wait_idle(void) {
  while (!(SPI_STATUS & SPI_TX_EMPTY)) {
  }
}

static void spi_send(uint8_t b) {
  while (!(SPI_STATUS & SPI_TX_READY)) {
  }
  SPI_DATA = b;
}

/* D/C# may only change when nothing is being shifted out. */
static void oled_set_dc(int data) {
  uint32_t v = data ? (gpio_shadow | GPIO_DC) : (gpio_shadow & ~GPIO_DC);
  if (v != gpio_shadow) {
    spi_wait_idle();
    gpio_write(v);
  }
}

static void oled_cmd(uint8_t c) {
  oled_set_dc(0);
  spi_send(c);
}

static void oled_cmd2(uint8_t c, uint8_t a) {
  oled_cmd(c);
  spi_send(a);
}

/* ------------------------------------------------------------ framebuffer */

static uint8_t fb[OLED_PAGES][OLED_W];

static void oled_flush(void) {
  oled_cmd2(0x21, 0x00); spi_send(OLED_W - 1);        /* column range 0..127 */
  oled_cmd2(0x22, 0x00); spi_send(OLED_PAGES - 1);    /* page range 0..3 */
  oled_set_dc(1);
  for (int p = 0; p < OLED_PAGES; p++)
    for (int x = 0; x < OLED_W; x++)
      spi_send(fb[p][x]);
  spi_wait_idle();
}

static void fb_clear(void) {
  for (int p = 0; p < OLED_PAGES; p++)
    for (int x = 0; x < OLED_W; x++)
      fb[p][x] = 0;
}

/* 5x7 font, ASCII 0x20..0x7E, one byte per column, bit 0 = top row. */
static const uint8_t font5x7[95][5] = {
  {0x00,0x00,0x00,0x00,0x00}, {0x00,0x00,0x5F,0x00,0x00}, {0x00,0x07,0x00,0x07,0x00},
  {0x14,0x7F,0x14,0x7F,0x14}, {0x24,0x2A,0x7F,0x2A,0x12}, {0x23,0x13,0x08,0x64,0x62},
  {0x36,0x49,0x55,0x22,0x50}, {0x00,0x05,0x03,0x00,0x00}, {0x00,0x1C,0x22,0x41,0x00},
  {0x00,0x41,0x22,0x1C,0x00}, {0x14,0x08,0x3E,0x08,0x14}, {0x08,0x08,0x3E,0x08,0x08},
  {0x00,0x50,0x30,0x00,0x00}, {0x08,0x08,0x08,0x08,0x08}, {0x00,0x60,0x60,0x00,0x00},
  {0x20,0x10,0x08,0x04,0x02}, {0x3E,0x51,0x49,0x45,0x3E}, {0x00,0x42,0x7F,0x40,0x00},
  {0x42,0x61,0x51,0x49,0x46}, {0x21,0x41,0x45,0x4B,0x31}, {0x18,0x14,0x12,0x7F,0x10},
  {0x27,0x45,0x45,0x45,0x39}, {0x3C,0x4A,0x49,0x49,0x30}, {0x01,0x71,0x09,0x05,0x03},
  {0x36,0x49,0x49,0x49,0x36}, {0x06,0x49,0x49,0x29,0x1E}, {0x00,0x36,0x36,0x00,0x00},
  {0x00,0x56,0x36,0x00,0x00}, {0x08,0x14,0x22,0x41,0x00}, {0x14,0x14,0x14,0x14,0x14},
  {0x00,0x41,0x22,0x14,0x08}, {0x02,0x01,0x51,0x09,0x06}, {0x32,0x49,0x79,0x41,0x3E},
  {0x7E,0x11,0x11,0x11,0x7E}, {0x7F,0x49,0x49,0x49,0x36}, {0x3E,0x41,0x41,0x41,0x22},
  {0x7F,0x41,0x41,0x22,0x1C}, {0x7F,0x49,0x49,0x49,0x41}, {0x7F,0x09,0x09,0x09,0x01},
  {0x3E,0x41,0x49,0x49,0x7A}, {0x7F,0x08,0x08,0x08,0x7F}, {0x00,0x41,0x7F,0x41,0x00},
  {0x20,0x40,0x41,0x3F,0x01}, {0x7F,0x08,0x14,0x22,0x41}, {0x7F,0x40,0x40,0x40,0x40},
  {0x7F,0x02,0x0C,0x02,0x7F}, {0x7F,0x04,0x08,0x10,0x7F}, {0x3E,0x41,0x41,0x41,0x3E},
  {0x7F,0x09,0x09,0x09,0x06}, {0x3E,0x41,0x51,0x21,0x5E}, {0x7F,0x09,0x19,0x29,0x46},
  {0x46,0x49,0x49,0x49,0x31}, {0x01,0x01,0x7F,0x01,0x01}, {0x3F,0x40,0x40,0x40,0x3F},
  {0x1F,0x20,0x40,0x20,0x1F}, {0x3F,0x40,0x38,0x40,0x3F}, {0x63,0x14,0x08,0x14,0x63},
  {0x07,0x08,0x70,0x08,0x07}, {0x61,0x51,0x49,0x45,0x43}, {0x00,0x7F,0x41,0x41,0x00},
  {0x02,0x04,0x08,0x10,0x20}, {0x00,0x41,0x41,0x7F,0x00}, {0x04,0x02,0x01,0x02,0x04},
  {0x40,0x40,0x40,0x40,0x40}, {0x00,0x01,0x02,0x04,0x00}, {0x20,0x54,0x54,0x54,0x78},
  {0x7F,0x48,0x44,0x44,0x38}, {0x38,0x44,0x44,0x44,0x20}, {0x38,0x44,0x44,0x48,0x7F},
  {0x38,0x54,0x54,0x54,0x18}, {0x08,0x7E,0x09,0x01,0x02}, {0x0C,0x52,0x52,0x52,0x3E},
  {0x7F,0x08,0x04,0x04,0x78}, {0x00,0x44,0x7D,0x40,0x00}, {0x20,0x40,0x44,0x3D,0x00},
  {0x7F,0x10,0x28,0x44,0x00}, {0x00,0x41,0x7F,0x40,0x00}, {0x7C,0x04,0x18,0x04,0x78},
  {0x7C,0x08,0x04,0x04,0x78}, {0x38,0x44,0x44,0x44,0x38}, {0x7C,0x14,0x14,0x14,0x08},
  {0x08,0x14,0x14,0x18,0x7C}, {0x7C,0x08,0x04,0x04,0x08}, {0x48,0x54,0x54,0x54,0x20},
  {0x04,0x3F,0x44,0x40,0x20}, {0x3C,0x40,0x40,0x20,0x7C}, {0x1C,0x20,0x40,0x20,0x1C},
  {0x3C,0x40,0x30,0x40,0x3C}, {0x44,0x28,0x10,0x28,0x44}, {0x0C,0x50,0x50,0x50,0x3C},
  {0x44,0x64,0x54,0x4C,0x44}, {0x00,0x08,0x36,0x41,0x00}, {0x00,0x00,0x7F,0x00,0x00},
  {0x00,0x41,0x36,0x08,0x00}, {0x08,0x04,0x08,0x10,0x08},
};

/* 6-pixel cell per character: 21 characters per line, 4 lines. */
static void fb_text(int page, int col, const char *s) {
  while (*s && col + 5 <= OLED_W) {
    unsigned c = (unsigned char)*s++;
    const uint8_t *g = (c >= 0x20 && c <= 0x7E) ? font5x7[c - 0x20] : font5x7[0];
    for (int i = 0; i < 5; i++) fb[page][col + i] = g[i];
    if (col + 5 < OLED_W) fb[page][col + 5] = 0;
    col += 6;
  }
}

/* Bar of width w on page 3 at column x, framed line above it. */
static void fb_bar(int x, int w) {
  for (int i = 0; i < OLED_W; i++) fb[3][i] = 0x01;        /* top line of the lane */
  for (int i = x; i < x + w && i < OLED_W; i++) fb[3][i] = 0x7F;
}

/* -------------------------------------------------------------- SSD1306 */

static void oled_power_on(void) {
  SPI_CTRL = 0;                                             /* no loopback */
  gpio_write(GPIO_VDD_OFF | GPIO_RES_N);                    /* known state: all off */
  delay_ms(1);

  gpio_write(GPIO_RES_N);                                   /* 1. VDD on (VDD# low) */
  delay_ms(1);

  gpio_write(0);                                            /* 2. RES# low ... */
  delay_us(10);                                             /*    >= 3 us */
  gpio_write(GPIO_RES_N);                                   /*    ... and release */
  delay_ms(1);

  /* 3. configuration (reference manual table 12 plus the usual 128x32 settings) */
  oled_cmd(0xAE);                                           /* display off */
  oled_cmd2(0xD5, 0x80);                                    /* clock divide / oscillator */
  oled_cmd2(0xA8, 0x1F);                                    /* multiplex ratio: 32 rows */
  oled_cmd2(0xD3, 0x00);                                    /* display offset 0 */
  oled_cmd(0x40);                                           /* start line 0 */
  oled_cmd2(0x8D, 0x14);                                    /* charge pump enable */
  oled_cmd2(0xD9, 0xF1);                                    /* pre-charge period */
  oled_cmd2(0x20, 0x00);                                    /* horizontal addressing mode */
  oled_cmd(0xA0);                                           /* column address 0 -> SEG0 */
  oled_cmd(0xC0);                                           /* COM scan direction normal */
  oled_cmd2(0xDA, 0x02);                                    /* COM pins: sequential */
  oled_cmd2(0x81, 0x8F);                                    /* contrast */
  oled_cmd2(0xDB, 0x40);                                    /* VCOMH deselect level */
  oled_cmd(0xA4);                                           /* show RAM content */
  oled_cmd(0xA6);                                           /* non-inverted */
  spi_wait_idle();

  gpio_write(GPIO_RES_N | GPIO_VBAT_ON);                    /* 4. VBAT on (VBAT# low) */
  delay_ms(100);

  fb_clear();                                               /* 5. clear screen */
  oled_flush();

  oled_cmd(0xAF);                                           /* 6. display on */
  spi_wait_idle();
}

/* ----------------------------------------------------------------- main */

static void fmt_uptime(char *out, uint32_t s) {
  uint32_t h = s / 3600u, m = (s / 60u) % 60u, sec = s % 60u;
  out[0] = '0' + (h / 10u) % 10u; out[1] = '0' + h % 10u; out[2] = ':';
  out[3] = '0' + m / 10u;         out[4] = '0' + m % 10u; out[5] = ':';
  out[6] = '0' + sec / 10u;       out[7] = '0' + sec % 10u; out[8] = 0;
}

void main(void) {
  mini_printf("SaCriS-V OLED demo (SSD1306 128x32 via SPI master)\n");
  mini_printf("SPI_STATUS before init: 0x%x, SPI_GPIO: 0x%x\n", SPI_STATUS, SPI_GPIO);
  if ((SPI_STATUS & SPI_TX_READY) == 0u) {
    mini_printf("ERROR: SPI master not present (configuration without withSPI?)\n");
    for (;;) {
    }
  }

  oled_power_on();
  mini_printf("display on\n");

  uint32_t frame = 0;
  int pos = 0, dir = 1;
  const int bar_w = 16;
  uint64_t t0 = mtime();

  for (;;) {
    char up[9];
    fmt_uptime(up, (uint32_t)((mtime() - t0) / 1000000u));
    fb_clear();
    fb_text(0, 0, "SaCriS-V  Nexys Video");
    fb_text(1, 0, "HU Berlin   RV32 50MHz");
    fb_text(2, 0, "up ");
    fb_text(2, 18, up);
    fb_bar(pos, bar_w);
    oled_flush();

    GPO = frame & 0xFFu;
    frame++;
    if (frame % 40u == 0u) mini_printf("frame %u, uptime %s\n", frame, up);

    pos += dir;
    if (pos <= 0 || pos + bar_w >= OLED_W) dir = -dir;

    delay_ms(FRAME_MS);
  }
}
