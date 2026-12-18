#include <stdint.h>

// ersetzt: slli add
uint32_t huffbench_k1(uint32_t rs1, uint32_t rs2) {
    return (rs1 << 2) + rs2;
}

// ersetzt: and snez
uint32_t huffbench_k2(uint32_t rs1, uint32_t rs2) {
    return (rs1 & rs2) != 0;
}
