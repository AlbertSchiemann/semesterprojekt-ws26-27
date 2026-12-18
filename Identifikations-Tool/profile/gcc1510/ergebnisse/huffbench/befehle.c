#include <stdint.h>

// ersetzt: slli add   k = 2, 3
uint32_t huffbench_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 << k);
}

// ersetzt: addi slli
uint32_t huffbench_k2(uint32_t rs1) {
    return (rs1 + 1) << 1;
}

// ersetzt: slli addi
uint32_t huffbench_k3(uint32_t rs1) {
    return (rs1 << 1) + 1;
}
