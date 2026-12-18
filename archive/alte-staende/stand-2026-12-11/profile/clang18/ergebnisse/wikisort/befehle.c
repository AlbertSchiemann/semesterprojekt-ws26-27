#include <stdint.h>

// ersetzt: slli add
uint32_t wikisort_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 3) + rs2;
}

// ersetzt: addi add slli srli
uint32_t wikisort_k2(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 + 57)) << 1) >> 1;
}

// ersetzt: add slli srli
uint32_t wikisort_k3(uint32_t rs1, uint32_t rs2) {
    return ((rs1 + rs2) << 1) >> 1;
}

// ersetzt: addi add slli
uint32_t wikisort_k4(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 + 57)) << 1;
}

// ersetzt: addi mul
uint32_t wikisort_k7(uint32_t rs1, uint32_t rs2) {
    return rs1 * (rs2 + -403);
}

// ersetzt: add addi
uint32_t wikisort_k9(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) + -2;
}
