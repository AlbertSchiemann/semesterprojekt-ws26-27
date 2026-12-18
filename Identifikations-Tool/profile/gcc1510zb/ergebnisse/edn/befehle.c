#include <stdint.h>

// ersetzt: sh1add srai add
uint32_t edn_k1(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)((rs2 << 1) + rs2) >> 15) + rs1;
}

// ersetzt: srai add   k = 15, 16
uint32_t edn_k2(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (uint32_t)((int32_t)rs2 >> k);
}

// ersetzt: add sext.h
uint32_t edn_k4(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)(int16_t)(rs1 + rs2);
}

// ersetzt: add srai
uint32_t edn_k5(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(rs1 + rs2) >> 15);
}
