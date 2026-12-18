#include <stdint.h>

// ersetzt: addi slli
uint32_t huffbench_k1(uint32_t rs1) {
    return (rs1 + 1) << 1;
}

// ersetzt: slli addi
uint32_t huffbench_k2(uint32_t rs1) {
    return (rs1 << 1) + 1;
}
