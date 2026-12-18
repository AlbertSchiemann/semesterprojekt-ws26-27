#include <stdint.h>

// ersetzt: andi seqz li sub addi and
uint32_t sglib_combined_k1(uint32_t rs1) {
    return (((rs1 & 3) == 0) + -1) & (4 - (rs1 & 3));
}

// ersetzt: seqz li sub addi and
uint32_t sglib_combined_k2(uint32_t rs1) {
    return ((rs1 == 0) + -1) & (4 - rs1);
}

// ersetzt: andi seqz sub addi and
uint32_t sglib_combined_k3(uint32_t rs1, uint32_t rs2) {
    return (((rs1 & 3) == 0) + -1) & (rs2 - (rs1 & 3));
}

// ersetzt: li sub addi and
uint32_t sglib_combined_k4(uint32_t rs1, uint32_t rs2) {
    return (rs2 + -1) & (4 - rs1);
}

// ersetzt: seqz sub addi and
uint32_t sglib_combined_k5(uint32_t rs1, uint32_t rs2) {
    return ((rs1 == 0) + -1) & (rs2 - rs1);
}

// ersetzt: addi mulh srli srai add li mul sub
uint32_t sglib_combined_k6(uint32_t rs1, uint32_t rs2) {
    return (rs1 + 1) - (((uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)(rs1 + 1) * (int64_t)(int32_t)rs2) >> 32) >> 4) + ((uint32_t)(((int64_t)(int32_t)(rs1 + 1) * (int64_t)(int32_t)rs2) >> 32) >> 31)) * 101);
}

// ersetzt: mulhu srli sh2add slli sub
uint32_t sglib_combined_k13(uint32_t rs1, uint32_t rs2) {
    return rs1 - (((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2);
}

// ersetzt: zext.h addi
uint32_t sglib_combined_k22(uint32_t rs1) {
    return (rs1 & 65535) + -1;
}
