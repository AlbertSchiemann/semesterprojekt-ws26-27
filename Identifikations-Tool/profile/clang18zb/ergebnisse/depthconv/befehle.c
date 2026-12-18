#include <stdint.h>

// ersetzt: addi mul
uint32_t depthconv_k1(uint32_t rs1, uint32_t rs2) {
    return (rs2 + 128) * rs1;
}

// ersetzt: bset and
uint32_t depthconv_k3(uint32_t rs1, uint32_t rs2) {
    return rs1 & (0 | (1u << (rs2 & 31)));
}

// ersetzt: bset addi and
uint32_t depthconv_k2(uint32_t rs1, uint32_t rs2) {
    return (rs2 + -1) & (0 | (1u << (rs1 & 31)));
}

// ersetzt: addi and
uint32_t depthconv_k4(uint32_t rs1, uint32_t rs2) {
    return (rs2 + -1) & rs1;
}

// ersetzt: sub bset
uint32_t depthconv_k5(uint32_t rs1, uint32_t rs2) {
    return 0 | (1u << ((rs2 - rs1) & 31));
}

// ersetzt: addi addi
uint32_t depthconv_k6(uint32_t rs1) {
    return (rs1 + -2000) + 64;
}
