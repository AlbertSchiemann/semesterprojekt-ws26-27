#include <stdint.h>

// ersetzt: neg slli
uint32_t ud_k1(uint32_t rs1) {
    return (-rs1) << 2;
}

// ersetzt: sh2add slli add
uint32_t ud_k2(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 2) + rs1) << 4) + rs2;
}

// ersetzt: sh2add sh2add
uint32_t ud_k3(uint32_t rs1) {
    return (((rs1 << 2) + rs1) << 2) + rs1;
}

// ersetzt: addi sh2add
uint32_t ud_k6(uint32_t rs1, uint32_t rs2) {
    return (rs2 << 2) + (rs1 + -4);
}
