# OLED demo for SaCriS-V (RV32I) on the Nexys Video. Result: instruction_mem.bin +
# data_mem.bin for software/uart_loader.py. Needs a configuration with the SPI
# master (I_SPI or IMB_SPI). riscv32-unknown-elf-gcc must be on the PATH.

PREFIX  ?= riscv32-unknown-elf-
ARCH    ?= rv32i_zicsr          # IMB_SPI: rv32im_zba_zbb_zbc_zbs_zicsr
OUT     ?= .
CC       = $(PREFIX)gcc
OBJCOPY  = $(PREFIX)objcopy
CFLAGS   = -march=$(ARCH) -mabi=ilp32 -O2 -Wall -ffreestanding -fno-builtin -std=gnu99

OBJS = $(OUT)/start.o $(OUT)/main.o $(OUT)/mini_printf.o

all: $(OUT)/instruction_mem.bin $(OUT)/data_mem.bin

$(OUT)/oled_demo.elf: $(OBJS) linker_script.ld
	$(CC) $(CFLAGS) -nostartfiles -Tlinker_script.ld -o $@ $(OBJS)
	$(PREFIX)size $@

$(OUT)/instruction_mem.bin: $(OUT)/oled_demo.elf
	$(OBJCOPY) -O binary -j .init -j .text $< $@

$(OUT)/data_mem.bin: $(OUT)/oled_demo.elf
	$(OBJCOPY) -O binary -j .rodata -j .data -j .sdata $< $@

$(OUT)/%.o: %.c | $(OUT)
	$(CC) $(CFLAGS) -c -o $@ $<

$(OUT)/%.o: %.S | $(OUT)
	$(CC) $(CFLAGS) -c -o $@ $<

$(OUT):
	mkdir -p $(OUT)

clean:
	$(RM) $(OBJS) $(OUT)/oled_demo.elf $(OUT)/instruction_mem.bin $(OUT)/data_mem.bin

.PHONY: all clean
