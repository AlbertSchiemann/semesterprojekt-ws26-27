#include <stdint.h>

// ersetzt: sext.h mul
uint32_t edn_k1(uint32_t rs1, uint32_t rs2) {
    return rs2 * (uint32_t)(int16_t)rs1;
}

// ersetzt: sh1add srli add
uint32_t edn_k2(uint32_t rs1, uint32_t rs2) {
    return (((rs2 << 1) + rs2) >> 15) + rs1;
}

// ersetzt: srai mul srli
uint32_t edn_k4(uint32_t rs1, uint32_t rs2) {
    return ((uint32_t)((int32_t)rs1 >> 16) * rs2) >> 16;
}

// ersetzt: mul add
uint32_t edn_k6(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 * rs1);
}
