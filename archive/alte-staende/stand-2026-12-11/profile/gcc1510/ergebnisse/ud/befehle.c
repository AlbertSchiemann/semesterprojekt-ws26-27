#include <stdint.h>

// ersetzt: neg slli
uint32_t ud_k1(uint32_t rs1) {
    return (-rs1) << 2;
}

// ersetzt: addi add
uint32_t ud_k3(uint32_t rs1, uint32_t rs2) {
    return (rs1 + -4) + rs2;
}

// ersetzt: addi add
uint32_t ud_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 + -80) + rs2;
}

// ersetzt: li mul
uint32_t ud_k2(uint32_t rs1) {
    return rs1 * 84;
}
