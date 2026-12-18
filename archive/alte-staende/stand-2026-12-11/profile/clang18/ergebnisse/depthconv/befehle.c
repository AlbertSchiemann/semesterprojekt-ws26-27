#include <stdint.h>

// ersetzt: addi mul
uint32_t depthconv_k1(uint32_t rs1, uint32_t rs2) {
    return (rs2 + 128) * rs1;
}

// ersetzt: neg and
uint32_t depthconv_k2(uint32_t rs1, uint32_t rs2) {
    return (-rs2) & rs1;
}

// ersetzt: addi and
uint32_t depthconv_k3(uint32_t rs1, uint32_t rs2) {
    return rs1 & (rs2 + -1);
}

// ersetzt: addi addi
uint32_t depthconv_k4(uint32_t rs1) {
    return (rs1 + -1984) + 64;
}
