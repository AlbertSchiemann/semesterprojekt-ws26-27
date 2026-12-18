#include <stdint.h>

static inline uint32_t max_u(uint32_t a, uint32_t b) { return a > b ? a : b; }
static inline uint32_t min_u(uint32_t a, uint32_t b) { return a < b ? a : b; }

// ersetzt: srli add   k = 1, 3, 27
uint32_t qrduino_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 >> k);
}

// ersetzt: zext.b add
uint32_t qrduino_k2(uint32_t rs1, uint32_t rs2) {
    return rs1 + (rs2 & 255);
}

// ersetzt: snez addi ori
uint32_t qrduino_k3(uint32_t rs1) {
    return ((rs1 != 0) + -1) | 1;
}

// ersetzt: slli srli add
uint32_t qrduino_k4(uint32_t rs1, uint32_t rs2) {
    return rs1 + ((rs2 << 24) >> 27);
}

// ersetzt: zext.b minu maxu addi mul srli add
uint32_t qrduino_k5(uint32_t rs1, uint32_t rs2) {
    return min_u((rs2 & 255), rs1) + (((max_u((rs2 & 255), rs1) + 1) * max_u((rs2 & 255), rs1)) >> 1);
}

// ersetzt: andn bset
uint32_t qrduino_k6(uint32_t rs1, uint32_t rs2) {
    return 0 | (1u << ((rs1 & ~rs2) & 31));
}

// ersetzt: minu maxu addi mul srli add
uint32_t qrduino_k7(uint32_t rs1, uint32_t rs2) {
    return min_u(rs1, rs2) + (((max_u(rs1, rs2) + 1) * max_u(rs1, rs2)) >> 1);
}

// ersetzt: addi and   k = -2, -1
uint32_t qrduino_k8(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return (k + rs1) & rs2;
}
