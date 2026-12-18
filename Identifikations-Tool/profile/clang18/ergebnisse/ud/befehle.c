#include <stdint.h>

// ersetzt: slli add
uint32_t ud_k1(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 << 2);
}

// ersetzt: add addi
uint32_t ud_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) + 84;
}
