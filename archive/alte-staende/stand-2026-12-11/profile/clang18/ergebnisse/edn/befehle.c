#include <stdint.h>

// ersetzt: slli srai mul
uint32_t edn_k1(uint32_t rs1, uint32_t rs2) {
    return rs2 * (uint32_t)((int32_t)(rs1 << 16) >> 16);
}

// ersetzt: srai mul
uint32_t edn_k2(uint32_t rs1, uint32_t rs2) {
    return rs2 * (uint32_t)((int32_t)rs1 >> 16);
}

// ersetzt: slli srai
uint32_t edn_k3(uint32_t rs1) {
    return (uint32_t)((int32_t)(rs1 << 16) >> 16);
}

// ersetzt: slli srli
uint32_t edn_k4(uint32_t rs1) {
    return (rs1 << 16) >> 16;
}

// ersetzt: slli add srli add
uint32_t edn_k5(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs2 << 1)) >> 15) + rs1;
}

// ersetzt: srai mul srli
uint32_t edn_k9(uint32_t rs1, uint32_t rs2) {
    return ((uint32_t)((int32_t)rs1 >> 16) * rs2) >> 16;
}
