#include <stdint.h>

// ersetzt: sub snez neg ori
uint32_t slre_k1(uint32_t rs1, uint32_t rs2) {
    return (-((rs1 - rs2) != 0)) | 1;
}

// ersetzt: addi add
uint32_t slre_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 + 1) + rs2;
}

// ersetzt: snez neg ori
uint32_t slre_k3(uint32_t rs1) {
    return (-(rs1 != 0)) | 1;
}

// ersetzt: sub snez neg
uint32_t slre_k4(uint32_t rs1, uint32_t rs2) {
    return -((rs1 - rs2) != 0);
}

// ersetzt: not srli
uint32_t slre_k9(uint32_t rs1) {
    return (~rs1) >> 31;
}

// ersetzt: sgtz and
uint32_t slre_k8(uint32_t rs1, uint32_t rs2) {
    return ((int32_t)rs1 > 0) & rs2;
}
