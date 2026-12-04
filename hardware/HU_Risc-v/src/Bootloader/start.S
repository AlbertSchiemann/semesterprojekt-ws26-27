.section .init
.globl _start
_start:

    li   t0, 0
    mv   ra, t0
    mv   sp, t0
    mv   gp, t0
    mv   tp, t0
    mv   t1, t0
    mv   t2, t0
    mv   s0, t0
    mv   s1, t0
    mv   a0, t0
    mv   a1, t0
    mv   a2, t0
    mv   a3, t0
    mv   a4, t0
    mv   a5, t0
    mv   a6, t0
    mv   a7, t0
    mv   s2, t0
    mv   s3, t0
    mv   s4, t0
    mv   s5, t0
    mv   s6, t0
    mv   s7, t0
    mv   s8, t0
    mv   s9, t0
    mv   s10, t0
    mv   s11, t0
    mv   t3, t0
    mv   t4, t0
    mv   t5, t0
    mv   t6, t0

    la   t0, trap
    csrw mtvec, t0

    lui  t0, 0x64001
    addi t0, t0, -8
    li   t1, 0xFF
    sw   t1, 0(t0)

    lui  s0, 0x69000
    addi s1, s0, 0x14

    li   t1, 0x83
    sw   t1, 0x0C(s0)

    li   t1, 43
    sw   t1, 0x00(s0)
    sw   zero, 0x04(s0)

    li   t1, 0x03
    sw   t1, 0x0C(s0)

    li   t1, 0x07
    sw   t1, 0x08(s0)

    lui  s3, 0x65000

    li   a0, 'B'
    jal  ra, uart_putc

sync_I:
    jal  ra, uart_getc
    li   t0, 'I'
    bne  a0, t0, sync_I

sync_Mi:
    jal  ra, uart_getc
    li   t0, 'M'
    beq  a0, t0, sync_Ei
    li   t0, 'I'
    beq  a0, t0, sync_Mi
    j    sync_I

sync_Ei:
    jal  ra, uart_getc
    li   t0, 'E'
    beq  a0, t0, sync_M2i
    li   t0, 'I'
    beq  a0, t0, sync_Mi
    j    sync_I

sync_M2i:
    jal  ra, uart_getc
    li   t0, 'M'
    beq  a0, t0, read_len_imem
    li   t0, 'I'
    beq  a0, t0, sync_Mi
    j    sync_I

read_len_imem:
    jal  ra, uart_getc
    mv   t3, a0
    jal  ra, uart_getc
    slli a0, a0, 8
    or   t3, t3, a0
    jal  ra, uart_getc
    slli a0, a0, 16
    or   t3, t3, a0
    jal  ra, uart_getc
    slli a0, a0, 24
    or   t3, t3, a0

    andi t0, t3, 3
    bnez t0, error

    srli t5, t3, 2

    lui  t0, 0x64001
    addi t0, t0, -8
    li   t1, 0x03
    sw   t1, 0(t0)

imem_loop:
    beqz t5, imem_done
    jal  ra, uart_getc
    mv   t6, a0
    jal  ra, uart_getc
    slli a0, a0, 8
    or   t6, t6, a0
    jal  ra, uart_getc
    slli a0, a0, 16
    or   t6, t6, a0
    jal  ra, uart_getc
    slli a0, a0, 24
    or   t6, t6, a0
    sw   t6, 0(s3)
    addi t5, t5, -1
    j    imem_loop

imem_done:
    li   a0, 'I'
    jal  ra, uart_putc

    li   t4, 0x00000000
    li   t5, 8192
    li   t6, 0

clear_dmem_loop:
    beqz t5, clear_dmem_done
    sw   t6, 0(t4)
    addi t4, t4, 4
    addi t5, t5, -1
    j    clear_dmem_loop

clear_dmem_done:

sync_D:
    jal  ra, uart_getc
    li   t0, 'D'
    bne  a0, t0, sync_D

sync_M:
    jal  ra, uart_getc
    li   t0, 'M'
    beq  a0, t0, sync_E
    li   t0, 'D'
    beq  a0, t0, sync_M
    j    sync_D

sync_E:
    jal  ra, uart_getc
    li   t0, 'E'
    beq  a0, t0, sync_M2
    li   t0, 'D'
    beq  a0, t0, sync_M
    j    sync_D

sync_M2:
    jal  ra, uart_getc
    li   t0, 'M'
    beq  a0, t0, read_len
    li   t0, 'D'
    beq  a0, t0, sync_M
    j    sync_D

read_len:
    jal  ra, uart_getc
    mv   t3, a0
    jal  ra, uart_getc
    slli a0, a0, 8
    or   t3, t3, a0
    jal  ra, uart_getc
    slli a0, a0, 16
    or   t3, t3, a0
    jal  ra, uart_getc
    slli a0, a0, 24
    or   t3, t3, a0

    li   t0, 32768
    bgtu t3, t0, error

    li   t4, 0x00000000
    mv   t5, t3

dmem_loop:
    beqz t5, done
    jal  ra, uart_getc
    sb   a0, 0(t4)
    addi t4, t4, 1
    addi t5, t5, -1
    j    dmem_loop

done:
    li   a0, 'O'
    jal  ra, uart_putc

    lui  t0, 0x64001
    addi t0, t0, -8
    li   t1, 0xFF
    sw   t1, 0(t0)

    lui  t0, 0x80000
    jalr x0, 0(t0)

hang:
    j    hang

error:
    li   a0, 'E'
    jal  ra, uart_putc

    lui  t0, 0x64001
    addi t0, t0, -8
    li   t1, 0x80
    sw   t1, 0(t0)
    j    hang

uart_getc:
1:  lw   t0, 0(s1)
    andi t0, t0, 1
    beqz t0, 1b
    lw   a0, 0(s0)
    andi a0, a0, 0xFF
    ret

uart_putc:
2:  lw   t0, 0(s1)
    andi t0, t0, 0x20
    beqz t0, 2b
    sw   a0, 0(s0)
    ret

trap:
    j trap
