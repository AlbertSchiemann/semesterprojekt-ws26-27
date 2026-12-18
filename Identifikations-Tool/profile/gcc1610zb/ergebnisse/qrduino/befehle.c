#include <stdint.h>

// ersetzt: not andi bext
uint32_t qrduino_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 >> (((~rs2) & 7) & 31)) & 1;
}

// ersetzt: not andi
uint32_t qrduino_k2(uint32_t rs1) {
    return (~rs1) & 7;
}

// ersetzt: zext.b srli add
uint32_t qrduino_k3(uint32_t rs1, uint32_t rs2) {
    return ((rs2 & 255) >> 3) + rs1;
}

// ersetzt: srli add   k = 1, 3
uint32_t qrduino_k4(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 >> k);
}

// ersetzt: addi zext.b
uint32_t qrduino_k5(uint32_t rs1) {
    return (rs1 + 1) & 255;
}

// ersetzt: addi ori
uint32_t qrduino_k6(uint32_t rs1) {
    return (rs1 + -1) | 1;
}
