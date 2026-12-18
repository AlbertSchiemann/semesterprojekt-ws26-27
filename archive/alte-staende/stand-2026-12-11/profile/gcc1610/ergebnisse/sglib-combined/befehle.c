#include <stdint.h>

// ersetzt: slli add
uint32_t sglib_combined_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 2) + rs2;
}

// ersetzt: mulh srai srai sub
uint32_t sglib_combined_k2(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(uint32_t)(((int64_t)(int32_t)rs1 * (int64_t)(int32_t)rs2) >> 32) >> 4) - (uint32_t)((int32_t)rs1 >> 31);
}

// ersetzt: mulhu srli slli add slli sub
uint32_t sglib_combined_k5(uint32_t rs1, uint32_t rs2) {
    return rs1 - (((((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4) << 2) + ((uint32_t)(((uint64_t)rs1 * (uint64_t)rs2) >> 32) >> 4)) << 2);
}

// ersetzt: slli srai
uint32_t sglib_combined_k13(uint32_t rs1) {
    return (uint32_t)((int32_t)(rs1 << 16) >> 16);
}
