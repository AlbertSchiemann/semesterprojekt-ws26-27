#include <stdint.h>

// ersetzt: srli andi add   k = 6, 14
uint32_t nettle_aes_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return (1020 & (rs1 >> k)) + rs2;
}

// ersetzt: slli add   k = 2, 4
uint32_t nettle_aes_k2(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 << k);
}

// ersetzt: andi add
uint32_t nettle_aes_k3(uint32_t rs1, uint32_t rs2) {
    return (rs2 & 1020) + rs1;
}

// ersetzt: zext.b slli add
uint32_t nettle_aes_k4(uint32_t rs1, uint32_t rs2) {
    return ((rs1 & 255) << 2) + rs2;
}

// ersetzt: srli slli add
uint32_t nettle_aes_k5(uint32_t rs1, uint32_t rs2) {
    return ((rs2 >> 24) << 2) + rs1;
}

// ersetzt: srli andi   k = 6, 14
uint32_t nettle_aes_k6(uint32_t rs1, uint32_t k) {
    return 1020 & (rs1 >> k);
}

// ersetzt: zext.b slli
uint32_t nettle_aes_k7(uint32_t rs1) {
    return (rs1 & 255) << 2;
}

// ersetzt: srli slli
uint32_t nettle_aes_k8(uint32_t rs1) {
    return (rs1 >> 24) << 2;
}

// ersetzt: slli or   k = 8, 16, 24
uint32_t nettle_aes_k9(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 | (rs2 << k);
}

// ersetzt: slli srli add   k = 8, 16
uint32_t nettle_aes_k10(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + ((rs2 << k) >> 24);
}
