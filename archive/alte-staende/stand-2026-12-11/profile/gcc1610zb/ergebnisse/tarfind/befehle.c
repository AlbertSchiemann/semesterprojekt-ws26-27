#include <stdint.h>

// ersetzt: mulh srai srai sub
uint32_t tarfind_k1(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 3) - (uint32_t)((int32_t)rs1 >> 31);
}

// ersetzt: srai srai sub
uint32_t tarfind_k2(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)rs1 >> 3) - (uint32_t)((int32_t)rs2 >> 31);
}

// ersetzt: sh2add slli
uint32_t tarfind_k3(uint32_t rs1, uint32_t rs2) {
    return ((rs1 << 2) + rs2) << 1;
}

// ersetzt: add bclri
uint32_t tarfind_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) & ~(1u << 31);
}

// ersetzt: sub addi
uint32_t tarfind_k5(uint32_t rs1, uint32_t rs2) {
    return (rs1 - rs2) + 65;
}

// ersetzt: srai sub
uint32_t tarfind_k7(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)rs2 >> 3) - rs1;
}

// ersetzt: srai sub
uint32_t tarfind_k9(uint32_t rs1, uint32_t rs2) {
    return rs1 - (uint32_t)((int32_t)rs2 >> 31);
}

// ersetzt: mulh srai
uint32_t tarfind_k6(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 3);
}

// ersetzt: addi mul
uint32_t tarfind_k8(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}
