#include <stdint.h>

// ersetzt: sh1add slli add addi srli add add zext.h
uint32_t picojpeg_k1(uint32_t rs1, uint32_t rs2) {
    return ((((((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << 5)) >> 7) + (rs1 + -227)) + rs2) & 65535;
}

// ersetzt: sh1add slli add addi srli add add
uint32_t picojpeg_k2(uint32_t rs1, uint32_t rs2) {
    return (((((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << 5)) >> 7) + (rs1 + -227)) + rs2;
}

// ersetzt: sh1add slli add addi srli add
uint32_t picojpeg_k3(uint32_t rs1) {
    return ((((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << 5)) >> 7) + (rs1 + -227);
}

// ersetzt: sh1add sh2add slli sub srli add
uint32_t picojpeg_k4(uint32_t rs1, uint32_t rs2) {
    return (((((((rs2 << 1) + rs2) << 2) + rs2) << 3) - rs2) >> 8) + rs1;
}

// ersetzt: add zext.h
uint32_t picojpeg_k5(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) & 65535;
}

// ersetzt: slli add addi srli add
uint32_t picojpeg_k6(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs2 << 5)) >> 7) + (rs1 + -227);
}

// ersetzt: sh1add sh2add slli sub srli
uint32_t picojpeg_k7(uint32_t rs1) {
    return ((((((rs1 << 1) + rs1) << 2) + rs1) << 3) - rs1) >> 8;
}

// ersetzt: sh1add slli add srli
uint32_t picojpeg_k10(uint32_t rs1) {
    return (((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << 5)) >> 7;
}

// ersetzt: slli add srli add
uint32_t picojpeg_k11(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs2 << 5)) >> 7) + rs1;
}

// ersetzt: sh2add sh1add srli sub
uint32_t picojpeg_k12(uint32_t rs1, uint32_t rs2) {
    return rs1 - (((((rs2 << 2) + rs2) << 1) + rs2) >> 5);
}

// ersetzt: sh1add sh2add slli sub
uint32_t picojpeg_k8(uint32_t rs1) {
    return (((((rs1 << 1) + rs1) << 2) + rs1) << 3) - rs1;
}

// ersetzt: sh2add slli sub srli
uint32_t picojpeg_k9(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 << 2) + rs2) << 3) - rs2) >> 8;
}

// ersetzt: addi srli add
uint32_t picojpeg_k13(uint32_t rs1, uint32_t rs2) {
    return (rs2 >> 7) + (rs1 + -227);
}

// ersetzt: sh1add sh2add slli
uint32_t picojpeg_k16(uint32_t rs1) {
    return ((((rs1 << 1) + rs1) << 2) + rs1) << 3;
}

// ersetzt: sh2add sh1add srli
uint32_t picojpeg_k17(uint32_t rs1) {
    return ((((rs1 << 2) + rs1) << 1) + rs1) >> 5;
}

// ersetzt: sh2add slli sub
uint32_t picojpeg_k18(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 2) + rs2) << 3) - rs2;
}

// ersetzt: sh1add slli add
uint32_t picojpeg_k19(uint32_t rs1) {
    return ((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << 5);
}

// ersetzt: slli sub srli
uint32_t picojpeg_k20(uint32_t rs1, uint32_t rs2) {
    return ((rs2 << 3) - rs1) >> 8;
}

// ersetzt: slli add srli
uint32_t picojpeg_k21(uint32_t rs1) {
    return (rs1 + (rs1 << 5)) >> 7;
}

// ersetzt: srli add   k = 7, 8
uint32_t picojpeg_k14(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 >> k);
}

// ersetzt: srli sub   k = 5, 8
uint32_t picojpeg_k15(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 - (rs2 >> k);
}
