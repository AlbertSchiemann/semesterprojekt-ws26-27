#include <stdint.h>

// ersetzt: sh2add slli
uint32_t matmult_int_k1(uint32_t rs1) {
    return ((rs1 << 2) + rs1) << 4;
}

// ersetzt: add addi
uint32_t matmult_int_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) + 80;
}
