#include <stdint.h>

// ersetzt: sll neg srl or
uint32_t md5sum_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 >> ((-rs2) & 31)) | (rs1 << (rs2 & 31));
}

// ersetzt: slli add
uint32_t md5sum_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 2) + rs2;
}

// ersetzt: neg srl
uint32_t md5sum_k3(uint32_t rs1, uint32_t rs2) {
    return rs1 >> ((-rs2) & 31);
}

// ersetzt: not and
uint32_t md5sum_k4(uint32_t rs1, uint32_t rs2) {
    return rs1 & (~rs2);
}

// ersetzt: not or
uint32_t md5sum_k5(uint32_t rs1, uint32_t rs2) {
    return rs1 | (~rs2);
}
