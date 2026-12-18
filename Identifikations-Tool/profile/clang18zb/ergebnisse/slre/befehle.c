#include <stdint.h>

// ersetzt: slti addi and add
uint32_t slre_k1(uint32_t rs1, uint32_t rs2) {
    return rs1 + ((((int32_t)rs2 < (int32_t)1) + -1) & rs2);
}

// ersetzt: addi addi
uint32_t slre_k3(uint32_t rs1) {
    return (rs1 + 2047) + 361;
}

// ersetzt: addi add
uint32_t slre_k6(uint32_t rs1, uint32_t rs2) {
    return (rs1 + 1) + rs2;
}
