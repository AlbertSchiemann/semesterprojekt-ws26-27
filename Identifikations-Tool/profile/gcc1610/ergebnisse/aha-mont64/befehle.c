#include <stdint.h>

// ersetzt: srli slli add   k = 1, 31
uint32_t aha_mont64_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return (rs1 << k) | (rs2 >> (32 - k));
}

// ersetzt: srli add   k = 1, 31
uint32_t aha_mont64_k2(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 >> k);
}

// ersetzt: slli add   k = 1, 31
uint32_t aha_mont64_k3(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 << k);
}

// ersetzt: slli or
uint32_t aha_mont64_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 1) | rs2;
}

// ersetzt: srli or
uint32_t aha_mont64_k5(uint32_t rs1, uint32_t rs2) {
    return rs1 | (rs2 >> 31);
}
