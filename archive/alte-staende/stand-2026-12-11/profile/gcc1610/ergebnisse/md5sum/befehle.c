#include <stdint.h>

// ersetzt: slli add
uint32_t md5sum_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 2) + rs2;
}

// ersetzt: not or
uint32_t md5sum_k2(uint32_t rs1, uint32_t rs2) {
    return (~rs2) | rs1;
}
