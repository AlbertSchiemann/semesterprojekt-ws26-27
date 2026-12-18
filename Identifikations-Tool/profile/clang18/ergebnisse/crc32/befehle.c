#include <stdint.h>

// ersetzt: addi add slli srli
uint32_t crc32_k1(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 + 57)) << 1) >> 1;
}

// ersetzt: xor zext.b slli
uint32_t crc32_k4(uint32_t rs1, uint32_t rs2) {
    return ((rs1 ^ rs2) & 255) << 2;
}

// ersetzt: zext.b slli add
uint32_t crc32_k2(uint32_t rs1, uint32_t rs2) {
    return ((rs1 & 255) << 2) + rs2;
}

// ersetzt: add slli srli
uint32_t crc32_k3(uint32_t rs1, uint32_t rs2) {
    return ((rs1 + rs2) << 1) >> 1;
}

// ersetzt: addi add slli
uint32_t crc32_k5(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 + 57)) << 1;
}

// ersetzt: xor zext.b
uint32_t crc32_k10(uint32_t rs1, uint32_t rs2) {
    return (rs1 ^ rs2) & 255;
}

// ersetzt: srli xor
uint32_t crc32_k11(uint32_t rs1, uint32_t rs2) {
    return (rs2 >> 8) ^ rs1;
}

// ersetzt: zext.b slli
uint32_t crc32_k6(uint32_t rs1) {
    return (rs1 & 255) << 2;
}

// ersetzt: slli srli
uint32_t crc32_k8(uint32_t rs1) {
    return (rs1 << 1) >> 1;
}

// ersetzt: addi add
uint32_t crc32_k13(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 + 57);
}

// ersetzt: add slli
uint32_t crc32_k7(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) << 1;
}

// ersetzt: slli add
uint32_t crc32_k9(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 2) + rs2;
}

// ersetzt: addi mul
uint32_t crc32_k12(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}
