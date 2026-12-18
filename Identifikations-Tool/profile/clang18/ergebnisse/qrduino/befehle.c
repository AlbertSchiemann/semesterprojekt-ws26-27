#include <stdint.h>

// ersetzt: not andi srl andi
uint32_t qrduino_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 >> (((~rs2) & 7) & 31)) & 1;
}

// ersetzt: not andi sll
uint32_t qrduino_k2(uint32_t rs1, uint32_t rs2) {
    return rs1 << (((~rs2) & 7) & 31);
}

// ersetzt: srli add   k = 1, 3, 27
uint32_t qrduino_k3(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 >> k);
}

// ersetzt: not andi
uint32_t qrduino_k4(uint32_t rs1) {
    return (~rs1) & 7;
}

// ersetzt: andi srl andi
uint32_t qrduino_k5(uint32_t rs1, uint32_t rs2) {
    return (rs1 >> ((rs2 & 7) & 31)) & 1;
}

// ersetzt: not andi srl
uint32_t qrduino_k6(uint32_t rs1, uint32_t rs2) {
    return rs1 >> (((~rs2) & 7) & 31);
}

// ersetzt: srl andi
uint32_t qrduino_k7(uint32_t rs1, uint32_t rs2) {
    return (rs1 >> (rs2 & 31)) & 1;
}

// ersetzt: zext.b add
uint32_t qrduino_k8(uint32_t rs1, uint32_t rs2) {
    return rs1 + (rs2 & 255);
}

// ersetzt: slli srli add
uint32_t qrduino_k10(uint32_t rs1, uint32_t rs2) {
    return rs1 + ((rs2 << 24) >> 27);
}

// ersetzt: snez addi ori
uint32_t qrduino_k9(uint32_t rs1) {
    return ((rs1 != 0) + -1) | 1;
}

// ersetzt: andi sll
uint32_t qrduino_k11(uint32_t rs1, uint32_t rs2) {
    return rs1 << ((rs2 & 7) & 31);
}

// ersetzt: addi and   k = -2, -1
uint32_t qrduino_k12(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return (k + rs1) & rs2;
}

// ersetzt: andi srl
uint32_t qrduino_k13(uint32_t rs1, uint32_t rs2) {
    return rs1 >> ((rs2 & 7) & 31);
}
