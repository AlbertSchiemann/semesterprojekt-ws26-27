#include <stdint.h>

// ersetzt: neg addi
uint32_t statemate_k1(uint32_t rs1) {
    return (-rs1) + 128;
}
