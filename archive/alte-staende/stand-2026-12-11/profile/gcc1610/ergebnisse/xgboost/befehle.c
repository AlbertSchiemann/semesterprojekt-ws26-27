#include <stdint.h>

// ersetzt: slli srai
uint32_t xgboost_k1(uint32_t rs1) {
    return (uint32_t)((int32_t)(rs1 << 24) >> 24);
}

// ersetzt: addi add
uint32_t xgboost_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 + 1) + rs2;
}

// ersetzt: andi add
uint32_t xgboost_k3(uint32_t rs1, uint32_t rs2) {
    return (rs2 & 127) + rs1;
}
