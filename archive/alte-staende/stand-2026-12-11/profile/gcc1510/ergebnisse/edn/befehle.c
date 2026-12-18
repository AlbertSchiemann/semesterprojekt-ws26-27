#include <stdint.h>

// ersetzt: slli add srai add
uint32_t edn_k1(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)((rs2 << 1) + rs2) >> 15) + rs1;
}

// ersetzt: srai add   k = 15, 16
uint32_t edn_k3(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (uint32_t)((int32_t)rs2 >> k);
}

// ersetzt: add slli srai
uint32_t edn_k5(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)((rs1 + rs2) << 16) >> 16);
}

// ersetzt: slli srai mul
uint32_t edn_k6(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(rs1 << 16) >> 16) * rs2;
}
