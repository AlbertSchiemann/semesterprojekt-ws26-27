module hu_riscv_ip (
  (* X_INTERFACE_INFO = "xilinx.com:signal:clock:1.0 clock CLK" *)
  (* X_INTERFACE_PARAMETER = "ASSOCIATED_RESET reset" *)
  input  wire        clock,
  (* X_INTERFACE_INFO = "xilinx.com:signal:reset:1.0 reset RST" *)
  (* X_INTERFACE_PARAMETER = "POLARITY ACTIVE_HIGH" *)
  input  wire        reset,

  output wire [15:0] io_GPO,
  output wire        io_timerIRQ,
  input  wire        io_faultIRQ,
  output wire        io_END,
  input  wire [31:0] io_reset_vector,

  output wire [7:0]  io_seg,
  output wire [3:0]  io_an,

  output wire        io_spi_sclk,
  output wire        io_spi_mosi,
  input  wire        io_spi_miso,
  output wire        io_spi_cs,
  output wire        io_spi_dc,
  output wire        io_spi_rst,
  output wire        io_spi_bl,

  output wire        io_i2c_scl,
  output wire        io_i2c_sda_o,
  output wire        io_i2c_sda_oe,
  input  wire        io_i2c_sda_i,

  output wire        io_uart16550_tx,
  input  wire        io_uart16550_rx
);

  TopLevel u_hu_riscv (
    .clock           (clock),
    .reset           (reset),
    .io_GPO          (io_GPO),
    .io_timerIRQ     (io_timerIRQ),
    .io_faultIRQ     (io_faultIRQ),
    .io_END          (io_END),
    .io_reset_vector (io_reset_vector),
    .io_seg          (io_seg),
    .io_an           (io_an),
    .io_spi_sclk     (io_spi_sclk),
    .io_spi_mosi     (io_spi_mosi),
    .io_spi_miso     (io_spi_miso),
    .io_spi_cs       (io_spi_cs),
    .io_spi_dc       (io_spi_dc),
    .io_spi_rst      (io_spi_rst),
    .io_spi_bl       (io_spi_bl),
    .io_i2c_scl      (io_i2c_scl),
    .io_i2c_sda_o    (io_i2c_sda_o),
    .io_i2c_sda_oe   (io_i2c_sda_oe),
    .io_i2c_sda_i    (io_i2c_sda_i),
    .io_uart16550_tx (io_uart16550_tx),
    .io_uart16550_rx (io_uart16550_rx)
  );

endmodule
