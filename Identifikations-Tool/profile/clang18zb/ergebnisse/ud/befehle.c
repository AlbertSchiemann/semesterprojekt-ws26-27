#include <stdint.h>

// ersetzt: sh2add slli add
uint32_t ud_k1(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 2) + rs1) << 4) + rs2;
}

// ersetzt: sh2add slli
uint32_t ud_k2(uint32_t rs1) {
    return ((rs1 << 2) + rs1) << 4;
}

// ersetzt: slli add
uint32_t ud_k3(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 4) + rs2;
}

// ersetzt: sh2add slli add sh2add
uint32_t ud_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 2) + ((((rs1 << 2) + rs1) << 4) + rs2);
}

// ersetzt: sh2add addi
uint32_t ud_k5(uint32_t rs1, uint32_t rs2) {
    return ((rs1 << 2) + rs2) + 4;
}
