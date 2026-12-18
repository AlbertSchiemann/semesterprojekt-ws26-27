#include <stdint.h>

// ersetzt: add bclri
uint32_t wikisort_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) & ~(1u << 31);
}

// ersetzt: addi mul
uint32_t wikisort_k2(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}
