#include <stdint.h>

// ersetzt: addi mul
uint32_t depthconv_k1(uint32_t rs1, uint32_t rs2) {
    return (rs2 + 128) * rs1;
}

// ersetzt: bset add
uint32_t depthconv_k2(uint32_t rs1, uint32_t rs2) {
    return rs2 + (0 | (1u << (rs1 & 31)));
}
