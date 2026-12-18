#include <stdint.h>

// ersetzt: slli srli add   k = 1, 31
uint32_t aha_mont64_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return (rs1 << k) | (rs2 >> (32 - k));
}

// ersetzt: srli sh1add
uint32_t aha_mont64_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 1) + (rs2 >> 31);
}

// ersetzt: slli or
uint32_t aha_mont64_k3(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 1) | rs2;
}

// ersetzt: srli or
uint32_t aha_mont64_k4(uint32_t rs1, uint32_t rs2) {
    return rs1 | (rs2 >> 31);
}

// ersetzt: srli add
uint32_t aha_mont64_k5(uint32_t rs1, uint32_t rs2) {
    return (rs2 >> 1) + rs1;
}

// ersetzt: slli add
uint32_t aha_mont64_k6(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 << 31);
}
