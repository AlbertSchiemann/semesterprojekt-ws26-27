#include <stdint.h>

// ersetzt: addi add bclri
uint32_t wikisort_k1(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 + 57)) & ~(1u << 31);
}

// ersetzt: addi mul
uint32_t wikisort_k3(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}

// ersetzt: add addi
uint32_t wikisort_k5(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) + -2;
}
