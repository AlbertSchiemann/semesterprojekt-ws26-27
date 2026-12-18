#include <stdint.h>

// ersetzt: addi add
uint32_t slre_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 + 1) + rs2;
}

// ersetzt: not srli
uint32_t slre_k3(uint32_t rs1) {
    return (~rs1) >> 31;
}

// ersetzt: sgtz and
uint32_t slre_k2(uint32_t rs1, uint32_t rs2) {
    return ((int32_t)rs1 > 0) & rs2;
}

// ersetzt: sub addi
uint32_t slre_k4(uint32_t rs1, uint32_t rs2) {
    return (rs2 - rs1) + -1;
}
