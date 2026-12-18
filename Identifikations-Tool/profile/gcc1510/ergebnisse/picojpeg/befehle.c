#include <stdint.h>

// ersetzt: add slli srli
uint32_t picojpeg_k1(uint32_t rs1, uint32_t rs2) {
    return ((rs1 + rs2) << 16) >> 16;
}

// ersetzt: add slli
uint32_t picojpeg_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 + rs2) << 16;
}

// ersetzt: slli srli
uint32_t picojpeg_k3(uint32_t rs1) {
    return (rs1 << 16) >> 16;
}

// ersetzt: mul srli
uint32_t picojpeg_k4(uint32_t rs1, uint32_t rs2) {
    return (rs1 * rs2) >> 8;
}

// ersetzt: mul addi srli add
uint32_t picojpeg_k5(uint32_t rs1, uint32_t rs2) {
    return ((rs1 * rs2) >> 8) + (rs1 + -227);
}

// ersetzt: slli add
uint32_t picojpeg_k6(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 1) + rs2;
}

// ersetzt: slli srai mul addi srai
uint32_t picojpeg_k7(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(((uint32_t)((int32_t)(rs2 << 16) >> 16) * rs1) + 128) >> 8);
}

// ersetzt: slli srai mul addi
uint32_t picojpeg_k8(uint32_t rs1, uint32_t rs2) {
    return ((uint32_t)((int32_t)(rs2 << 16) >> 16) * rs1) + 128;
}

// ersetzt: srai mul addi srai
uint32_t picojpeg_k9(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)(((uint32_t)((int32_t)rs1 >> 16) * rs2) + 128) >> 8);
}

// ersetzt: addi srli add
uint32_t picojpeg_k10(uint32_t rs1, uint32_t rs2) {
    return (rs2 >> 8) + (rs1 + -227);
}

// ersetzt: srli add
uint32_t picojpeg_k11(uint32_t rs1, uint32_t rs2) {
    return (rs2 >> 8) + rs1;
}

// ersetzt: srli sub
uint32_t picojpeg_k12(uint32_t rs1, uint32_t rs2) {
    return rs1 - (rs2 >> 8);
}

// ersetzt: slli srai
uint32_t picojpeg_k13(uint32_t rs1) {
    return (uint32_t)((int32_t)(rs1 << 16) >> 16);
}

// ersetzt: sub slli srai
uint32_t picojpeg_k14(uint32_t rs1, uint32_t rs2) {
    return (uint32_t)((int32_t)((rs2 - rs1) << 16) >> 16);
}
