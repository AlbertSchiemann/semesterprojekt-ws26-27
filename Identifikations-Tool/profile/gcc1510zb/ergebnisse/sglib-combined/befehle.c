#include <stdint.h>

// ersetzt: mulh srai srai sub sh2add sh2add sh2add
uint32_t sglib_combined_k1(uint32_t rs1, uint32_t rs2) {
    return (((((((uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31)) << 2) + ((uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31))) << 2) + ((((uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31)) << 2) + ((uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31)))) << 2) + ((uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31));
}

// ersetzt: srai srai sub sh2add sh2add sh2add
uint32_t sglib_combined_k2(uint32_t rs1, uint32_t rs2) {
    return (((((((uint32_t)((int32_t)rs1 >> 4) - (uint32_t)((int32_t)rs2 >> 31)) << 2) + ((uint32_t)((int32_t)rs1 >> 4) - (uint32_t)((int32_t)rs2 >> 31))) << 2) + ((((uint32_t)((int32_t)rs1 >> 4) - (uint32_t)((int32_t)rs2 >> 31)) << 2) + ((uint32_t)((int32_t)rs1 >> 4) - (uint32_t)((int32_t)rs2 >> 31)))) << 2) + ((uint32_t)((int32_t)rs1 >> 4) - (uint32_t)((int32_t)rs2 >> 31));
}

// ersetzt: srai sub sh2add sh2add sh2add
uint32_t sglib_combined_k3(uint32_t rs1, uint32_t rs2) {
    return (((((((uint32_t)((int32_t)rs2 >> 4) - rs1) << 2) + ((uint32_t)((int32_t)rs2 >> 4) - rs1)) << 2) + ((((uint32_t)((int32_t)rs2 >> 4) - rs1) << 2) + ((uint32_t)((int32_t)rs2 >> 4) - rs1))) << 2) + ((uint32_t)((int32_t)rs2 >> 4) - rs1);
}

// ersetzt: srai sub sh2add sh2add sh2add
uint32_t sglib_combined_k4(uint32_t rs1, uint32_t rs2) {
    return ((((((rs1 - (uint32_t)((int32_t)rs2 >> 31)) << 2) + (rs1 - (uint32_t)((int32_t)rs2 >> 31))) << 2) + (((rs1 - (uint32_t)((int32_t)rs2 >> 31)) << 2) + (rs1 - (uint32_t)((int32_t)rs2 >> 31)))) << 2) + (rs1 - (uint32_t)((int32_t)rs2 >> 31));
}

// ersetzt: mulhu srli sh2add slli sub
uint32_t sglib_combined_k12(uint32_t rs1, uint32_t rs2) {
    return rs1 - (((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2);
}
