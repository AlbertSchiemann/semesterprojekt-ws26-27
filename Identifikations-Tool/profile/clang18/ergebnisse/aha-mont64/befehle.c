#include <stdint.h>

// ersetzt: srli slli or   k = 1, 31
uint32_t aha_mont64_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return (rs1 << k) | (rs2 >> (32 - k));
}

// ersetzt: slli or   k = 1, 31
uint32_t aha_mont64_k2(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 | (rs2 << k);
}

// ersetzt: srli or   k = 1, 31
uint32_t aha_mont64_k3(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 | (rs2 >> k);
}

// ersetzt: sltiu seqz and
uint32_t aha_mont64_k4(uint32_t rs1, uint32_t rs2) {
    return (rs2 == 0) & (rs1 < 64);
}

// ersetzt: seqz and
uint32_t aha_mont64_k5(uint32_t rs1, uint32_t rs2) {
    return (rs2 == 0) & rs1;
}

// ersetzt: sltiu and
uint32_t aha_mont64_k6(uint32_t rs1, uint32_t rs2) {
    return rs1 & (rs2 < 64);
}

// ersetzt: seqz add
uint32_t aha_mont64_k7(uint32_t rs1, uint32_t rs2) {
    return rs1 + (rs2 == 0);
}
