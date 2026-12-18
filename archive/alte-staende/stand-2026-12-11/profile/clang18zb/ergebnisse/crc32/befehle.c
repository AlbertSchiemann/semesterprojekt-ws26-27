#include <stdint.h>

// ersetzt: addi add bclri
uint32_t crc32_k1(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 + 57)) & ~(1u << 31);
}

// ersetzt: xor zext.b
uint32_t crc32_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 ^ rs2) & 255;
}

// ersetzt: srli xor
uint32_t crc32_k5(uint32_t rs1, uint32_t rs2) {
    return (rs2 >> 8) ^ rs1;
}

// ersetzt: zext.b sh2add
uint32_t crc32_k2(uint32_t rs1, uint32_t rs2) {
    return ((rs1 & 255) << 2) + rs2;
}

// ersetzt: add bclri
uint32_t crc32_k3(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) & ~(1u << 31);
}

// ersetzt: addi add
uint32_t crc32_k7(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 + 57);
}

// ersetzt: addi mul
uint32_t crc32_k6(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}
