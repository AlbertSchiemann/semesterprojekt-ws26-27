#include <stdint.h>

// ersetzt: slli add   k = 2, 8, 24
uint32_t nettle_aes_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 << k);
}

// ersetzt: zext.b slli add
uint32_t nettle_aes_k2(uint32_t rs1, uint32_t rs2) {
    return ((rs1 & 255) << 2) + rs2;
}

// ersetzt: srli addi slli add
uint32_t nettle_aes_k3(uint32_t rs1, uint32_t rs2) {
    return (((rs2 >> 24) + 832) << 2) + rs1;
}

// ersetzt: srli zext.b addi slli add
uint32_t nettle_aes_k4(uint32_t rs1, uint32_t rs2) {
    return ((((rs2 >> 16) & 255) + 576) << 2) + rs1;
}

// ersetzt: srli zext.b   k = 8, 16
uint32_t nettle_aes_k5(uint32_t rs1, uint32_t k) {
    return (rs1 >> k) & 255;
}

// ersetzt: addi slli add
uint32_t nettle_aes_k6(uint32_t rs1, uint32_t rs2) {
    return ((rs1 + 576) << 2) + rs2;
}

// ersetzt: zext.b addi slli add
uint32_t nettle_aes_k7(uint32_t rs1, uint32_t rs2) {
    return (((rs1 & 255) + 576) << 2) + rs2;
}

// ersetzt: srli zext.b addi slli
uint32_t nettle_aes_k8(uint32_t rs1) {
    return (((rs1 >> 16) & 255) + 576) << 2;
}

// ersetzt: srli zext.b slli add
uint32_t nettle_aes_k9(uint32_t rs1, uint32_t rs2) {
    return (((rs2 >> 8) & 255) << 2) + rs1;
}

// ersetzt: zext.b slli
uint32_t nettle_aes_k10(uint32_t rs1) {
    return (rs1 & 255) << 2;
}

// ersetzt: addi slli add
uint32_t nettle_aes_k11(uint32_t rs1, uint32_t rs2) {
    return ((rs1 + 832) << 2) + rs2;
}

// ersetzt: srli addi slli
uint32_t nettle_aes_k12(uint32_t rs1) {
    return ((rs1 >> 24) + 832) << 2;
}

// ersetzt: srli zext.b slli
uint32_t nettle_aes_k15(uint32_t rs1) {
    return ((rs1 >> 8) & 255) << 2;
}

// ersetzt: zext.b addi slli
uint32_t nettle_aes_k13(uint32_t rs1) {
    return ((rs1 & 255) + 576) << 2;
}

// ersetzt: srli zext.b addi
uint32_t nettle_aes_k14(uint32_t rs1) {
    return ((rs1 >> 16) & 255) + 576;
}

// ersetzt: addi slli
uint32_t nettle_aes_k16(uint32_t rs1) {
    return (rs1 + 576) << 2;
}

// ersetzt: srli addi
uint32_t nettle_aes_k17(uint32_t rs1) {
    return (rs1 >> 24) + 832;
}

// ersetzt: addi slli
uint32_t nettle_aes_k18(uint32_t rs1) {
    return (rs1 + 832) << 2;
}

// ersetzt: zext.b addi
uint32_t nettle_aes_k19(uint32_t rs1) {
    return (rs1 & 255) + 576;
}

// ersetzt: srli zext.b add   k = 8, 16
uint32_t nettle_aes_k20(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + ((rs2 >> k) & 255);
}

// ersetzt: slli or   k = 8, 16, 24
uint32_t nettle_aes_k21(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 | (rs2 << k);
}

// ersetzt: zext.b add
uint32_t nettle_aes_k22(uint32_t rs1, uint32_t rs2) {
    return (rs2 & 255) + rs1;
}
