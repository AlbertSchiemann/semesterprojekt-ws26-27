#include <stdint.h>

// ersetzt: add slli srli
uint32_t wikisort_k1(uint32_t rs1, uint32_t rs2) {
    return ((rs1 + rs2) << 1) >> 1;
}

// ersetzt: addi mul
uint32_t wikisort_k4(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}
