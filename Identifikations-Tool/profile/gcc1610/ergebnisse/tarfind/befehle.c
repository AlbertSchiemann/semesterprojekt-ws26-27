#include <stdint.h>

// ersetzt: addi add slli
uint32_t tarfind_k1(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 + 57)) << 1;
}

// ersetzt: add slli
uint32_t tarfind_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) << 1;
}

// ersetzt: sub addi
uint32_t tarfind_k3(uint32_t rs1, uint32_t rs2) {
    return (rs1 - rs2) + 65;
}

// ersetzt: srai sub
uint32_t tarfind_k5(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)rs2 >> 3) - rs1;
}

// ersetzt: addi add
uint32_t tarfind_k7(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 + 57);
}

// ersetzt: mulh srai
uint32_t tarfind_k4(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 3);
}

// ersetzt: addi mul
uint32_t tarfind_k6(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}
