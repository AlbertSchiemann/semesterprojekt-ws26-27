#include <stdint.h>

// ersetzt: addi slli add
uint32_t picojpeg_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 1) + (rs2 + -412);
}

// ersetzt: mul srli
uint32_t picojpeg_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 * rs2) >> 8;
}

// ersetzt: slli add
uint32_t picojpeg_k3(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 1) + rs2;
}

// ersetzt: addi add
uint32_t picojpeg_k4(uint32_t rs1, uint32_t rs2) {
    return rs2 + (rs1 + -412);
}

// ersetzt: slli srai mul addi srli
uint32_t picojpeg_k5(uint32_t rs1, uint32_t rs2) {
    return (((uint32_t)((int32_t)(rs2 << 16) >> 16) * rs1) + 128) >> 8;
}

// ersetzt: srai mul addi srli
uint32_t picojpeg_k6(uint32_t rs1, uint32_t rs2) {
    return (((uint32_t)((int32_t)rs1 >> 16) * rs2) + 128) >> 8;
}

// ersetzt: srli sub
uint32_t picojpeg_k7(uint32_t rs1, uint32_t rs2) {
    return rs1 - (rs2 >> 8);
}

// ersetzt: addi addi
uint32_t picojpeg_k8(uint32_t rs1) {
    return (rs1 + -412) + 128;
}

// ersetzt: srli add
uint32_t picojpeg_k9(uint32_t rs1, uint32_t rs2) {
    return rs1 + (rs2 >> 8);
}

// ersetzt: srli add addi
uint32_t picojpeg_k10(uint32_t rs1, uint32_t rs2) {
    return (rs1 + (rs2 >> 8)) + -179;
}

// ersetzt: srli add addi
uint32_t picojpeg_k11(uint32_t rs1, uint32_t rs2) {
    return (rs1 + (rs2 >> 8)) + -227;
}

// ersetzt: srli sub addi
uint32_t picojpeg_k12(uint32_t rs1, uint32_t rs2) {
    return (rs1 - (rs2 >> 8)) + 44;
}

// ersetzt: slli srai mul addi
uint32_t picojpeg_k13(uint32_t rs1, uint32_t rs2) {
    return ((uint32_t)((int32_t)(rs2 << 16) >> 16) * rs1) + 128;
}
