#include <stdint.h>

static inline uint32_t ror32(uint32_t a, uint32_t b) { return (a >> (b & 31)) | (a << ((32 - (b & 31)) & 31)); }
static inline uint32_t rev8(uint32_t a) { return a << 24 | (a & 0xff00) << 8 | (a >> 8 & 0xff00) | a >> 24; }

// ersetzt: rori xor   k = 2, 6, 7, 11, 13, 17, 18, 19, 22, 25
uint32_t nettle_sha256_k1(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return ror32(rs1, k) ^ rs2;
}

// ersetzt: rori rori xor rori xor add
uint32_t nettle_sha256_f1(uint32_t rs1, uint32_t rs2) {
    return ((ror32(rs1, 6) ^ ror32(rs1, 11)) ^ ror32(rs1, 25)) + rs2;
}

// ersetzt: rori rori xor rori xor add
uint32_t nettle_sha256_f2(uint32_t rs1, uint32_t rs2) {
    return rs2 + ((ror32(rs1, 2) ^ ror32(rs1, 13)) ^ ror32(rs1, 22));
}

// ersetzt: rori rori xor rori xor add
uint32_t nettle_sha256_k2(uint32_t rs1, uint32_t rs2) {
    return ((ror32(rs1, 6) ^ ror32(rs1, 11)) ^ ror32(rs1, 25)) + rs2;
}

// ersetzt: rori rori xor rori xor add
uint32_t nettle_sha256_k3(uint32_t rs1, uint32_t rs2) {
    return rs2 + ((ror32(rs1, 2) ^ ror32(rs1, 13)) ^ ror32(rs1, 22));
}

// ersetzt: rori rori xor rori xor
uint32_t nettle_sha256_k4(uint32_t rs1) {
    return (ror32(rs1, 2) ^ ror32(rs1, 13)) ^ ror32(rs1, 22);
}

// ersetzt: rori rori xor rori xor
uint32_t nettle_sha256_k5(uint32_t rs1) {
    return (ror32(rs1, 6) ^ ror32(rs1, 11)) ^ ror32(rs1, 25);
}

// ersetzt: rori rori xor srli xor add
uint32_t nettle_sha256_f5(uint32_t rs1, uint32_t rs2) {
    return rs2 + ((ror32(rs1, 17) ^ ror32(rs1, 19)) ^ (rs1 >> 10));
}

// ersetzt: rori rori xor srli xor add
uint32_t nettle_sha256_k6(uint32_t rs1, uint32_t rs2) {
    return rs2 + ((ror32(rs1, 17) ^ ror32(rs1, 19)) ^ (rs1 >> 10));
}

// ersetzt: rori rori xor srli xor add
uint32_t nettle_sha256_f6(uint32_t rs1, uint32_t rs2) {
    return ((ror32(rs1, 7) ^ ror32(rs1, 18)) ^ (rs1 >> 3)) + rs2;
}

// ersetzt: rori rori xor srli xor add
uint32_t nettle_sha256_k7(uint32_t rs1, uint32_t rs2) {
    return ((ror32(rs1, 7) ^ ror32(rs1, 18)) ^ (rs1 >> 3)) + rs2;
}

// ersetzt: rori rori xor xor
uint32_t nettle_sha256_k10(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 6) ^ ror32(rs1, 11)) ^ rs2;
}

// ersetzt: rori xor rori xor
uint32_t nettle_sha256_k11(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 6) ^ rs2) ^ ror32(rs1, 25);
}

// ersetzt: rori xor rori xor
uint32_t nettle_sha256_k12(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ror32(rs1, 11)) ^ ror32(rs1, 25);
}

// ersetzt: rori xor rori xor
uint32_t nettle_sha256_k13(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ror32(rs1, 13)) ^ ror32(rs1, 22);
}

// ersetzt: rori rori xor xor
uint32_t nettle_sha256_k8(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 2) ^ ror32(rs1, 13)) ^ rs2;
}

// ersetzt: rori xor rori xor
uint32_t nettle_sha256_k9(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 2) ^ rs2) ^ ror32(rs1, 22);
}

// ersetzt: rori rori xor srli xor
uint32_t nettle_sha256_k14(uint32_t rs1) {
    return (ror32(rs1, 17) ^ ror32(rs1, 19)) ^ (rs1 >> 10);
}

// ersetzt: rori rori xor srli xor
uint32_t nettle_sha256_k15(uint32_t rs1) {
    return (ror32(rs1, 7) ^ ror32(rs1, 18)) ^ (rs1 >> 3);
}

// ersetzt: rori xor srli xor
uint32_t nettle_sha256_k16(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ror32(rs1, 18)) ^ (rs1 >> 3);
}

// ersetzt: rori xor srli xor
uint32_t nettle_sha256_k17(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ror32(rs1, 19)) ^ (rs1 >> 10);
}

// ersetzt: rori rori xor xor
uint32_t nettle_sha256_k18(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 17) ^ ror32(rs1, 19)) ^ rs2;
}

// ersetzt: rori xor srli xor
uint32_t nettle_sha256_k19(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 17) ^ rs2) ^ (rs1 >> 10);
}

// ersetzt: rori rori xor
uint32_t nettle_sha256_k20(uint32_t rs1) {
    return ror32(rs1, 2) ^ ror32(rs1, 13);
}

// ersetzt: rori rori xor
uint32_t nettle_sha256_k21(uint32_t rs1) {
    return ror32(rs1, 6) ^ ror32(rs1, 11);
}

// ersetzt: rori rori xor xor
uint32_t nettle_sha256_k22(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 7) ^ ror32(rs1, 18)) ^ rs2;
}

// ersetzt: rori xor srli xor
uint32_t nettle_sha256_k23(uint32_t rs1, uint32_t rs2) {
    return (ror32(rs1, 7) ^ rs2) ^ (rs1 >> 3);
}

// ersetzt: srli xor   k = 3, 10
uint32_t nettle_sha256_k24(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 ^ (rs2 >> k);
}

// ersetzt: rori rori xor
uint32_t nettle_sha256_k25(uint32_t rs1) {
    return ror32(rs1, 17) ^ ror32(rs1, 19);
}

// ersetzt: rori rori xor
uint32_t nettle_sha256_k26(uint32_t rs1) {
    return ror32(rs1, 7) ^ ror32(rs1, 18);
}

// ersetzt: slli or   k = 8, 16, 24
uint32_t nettle_sha256_k27(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 | (rs2 << k);
}

// ersetzt: slli or rev8
uint32_t nettle_sha256_k28(uint32_t rs1, uint32_t rs2) {
    return rev8(((rs2 << 24) | rs1));
}

// ersetzt: rori rori xor srli rori xor rori xor srli xor add
uint32_t nettle_sha256_k29(uint32_t rs1, uint32_t rs2) {
    return ((ror32(rs1, 7) ^ ror32(rs1, 18)) ^ (rs1 >> 3)) + ((ror32(rs2, 17) ^ ror32(rs2, 19)) ^ (rs2 >> 10));
}
