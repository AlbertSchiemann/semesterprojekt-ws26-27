#include <stdint.h>

// ersetzt: slli srli add   k = 7, 10, 13, 14, 15, 19, 21, 25, 26, 30
uint32_t nettle_sha256_k1(uint32_t rs1, uint32_t k) {
    return (rs1 << k) | (rs1 >> (32 - k));
}

// ersetzt: slli srli add xor   k = 7, 10, 13, 14, 15, 19, 21, 25, 26, 30
uint32_t nettle_sha256_k2(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return ((rs1 << k) | (rs1 >> (32 - k))) ^ rs2;
}

// ersetzt: srli slli add srli slli add xor srli slli add xor add
uint32_t nettle_sha256_f1(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7))) + rs2;
}

// ersetzt: slli srli add slli srli add xor slli srli add xor add
uint32_t nettle_sha256_f2(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10))) + rs2;
}

// ersetzt: srli slli add srli slli add xor srli slli add xor add
uint32_t nettle_sha256_k3(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7))) + rs2;
}

// ersetzt: slli srli add slli srli add xor slli srli add xor add
uint32_t nettle_sha256_k4(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10))) + rs2;
}

// ersetzt: srli slli add srli slli add xor srli slli add xor
uint32_t nettle_sha256_k5(uint32_t rs1) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: slli srli add slli srli add xor slli srli add xor
uint32_t nettle_sha256_k6(uint32_t rs1) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: srli slli add srli add xor srli slli add xor
uint32_t nettle_sha256_k10(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + rs2)) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: srli slli add slli add xor srli slli add xor
uint32_t nettle_sha256_k11(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ (rs2 + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: slli srli add slli srli add xor srli add xor
uint32_t nettle_sha256_k12(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + rs2);
}

// ersetzt: slli srli add slli srli add xor slli add xor
uint32_t nettle_sha256_k13(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ (rs2 + (rs1 << 10));
}

// ersetzt: slli srli add srli add xor slli srli add xor
uint32_t nettle_sha256_k14(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + rs2)) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: slli srli add slli add xor slli srli add xor
uint32_t nettle_sha256_k15(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ (rs2 + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: srli add slli srli add xor slli srli add xor
uint32_t nettle_sha256_k16(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + rs2) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: slli add slli srli add xor slli srli add xor
uint32_t nettle_sha256_k17(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: srli add srli slli add xor srli slli add xor
uint32_t nettle_sha256_k18(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: srli slli add srli slli add xor srli add xor
uint32_t nettle_sha256_k8(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + rs2);
}

// ersetzt: srli slli add srli slli add xor slli add xor
uint32_t nettle_sha256_k9(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ (rs2 + (rs1 << 7));
}

// ersetzt: slli add   k = 7, 10, 13, 14, 15, 19, 21, 25, 26, 30
uint32_t nettle_sha256_k7(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 << k);
}

// ersetzt: srli add   k = 2, 6, 7, 11, 13, 17, 18, 19, 22, 25
uint32_t nettle_sha256_k19(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 + (rs2 >> k);
}

// ersetzt: slli slli add srli add slli xor srli add xor
uint32_t nettle_sha256_k20(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 << 26)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: srli slli add srli slli add xor xor
uint32_t nettle_sha256_k21(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21))) ^ rs2;
}

// ersetzt: srli slli add xor srli slli add xor
uint32_t nettle_sha256_k22(uint32_t rs1, uint32_t rs2) {
    return (((rs1 << 26) + (rs1 >> 6)) ^ rs2) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: slli srli add slli srli add xor xor
uint32_t nettle_sha256_k23(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19))) ^ rs2;
}

// ersetzt: slli srli add xor slli srli add xor
uint32_t nettle_sha256_k24(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 2) + (rs1 << 30)) ^ rs2) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: srli slli add xor srli slli add xor
uint32_t nettle_sha256_k25(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ((rs1 >> 11) + (rs1 << 21))) ^ ((rs1 >> 25) + (rs1 << 7));
}

// ersetzt: slli srli add xor slli srli add xor
uint32_t nettle_sha256_k26(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ((rs1 >> 13) + (rs1 << 19))) ^ ((rs1 >> 22) + (rs1 << 10));
}

// ersetzt: slli srli slli add srli add xor srli xor add
uint32_t nettle_sha256_f23(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10)) + rs2;
}

// ersetzt: slli srli slli add srli add xor srli xor add
uint32_t nettle_sha256_k27(uint32_t rs1, uint32_t rs2) {
    return ((((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10)) + rs2;
}

// ersetzt: srli slli add srli slli add xor
uint32_t nettle_sha256_k28(uint32_t rs1) {
    return ((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21));
}

// ersetzt: slli srli add slli srli add xor
uint32_t nettle_sha256_k29(uint32_t rs1) {
    return ((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19));
}

// ersetzt: slli srli slli add srli add xor srli xor
uint32_t nettle_sha256_k30(uint32_t rs1) {
    return (((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10);
}

// ersetzt: srli slli add srli slli add xor srli xor add
uint32_t nettle_sha256_f27(uint32_t rs1, uint32_t rs2) {
    return rs2 + ((((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3));
}

// ersetzt: srli slli add srli slli add xor srli xor add
uint32_t nettle_sha256_k31(uint32_t rs1, uint32_t rs2) {
    return rs2 + ((((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3));
}

// ersetzt: srli slli add srli add xor
uint32_t nettle_sha256_k32(uint32_t rs1, uint32_t rs2) {
    return ((rs1 << 26) + (rs1 >> 6)) ^ ((rs1 >> 11) + rs2);
}

// ersetzt: srli slli add slli add xor
uint32_t nettle_sha256_k33(uint32_t rs1, uint32_t rs2) {
    return ((rs1 << 26) + (rs1 >> 6)) ^ (rs2 + (rs1 << 21));
}

// ersetzt: slli add srli slli add xor
uint32_t nettle_sha256_k34(uint32_t rs1, uint32_t rs2) {
    return ((rs1 << 26) + rs2) ^ ((rs1 >> 11) + (rs1 << 21));
}

// ersetzt: slli srli add srli add xor
uint32_t nettle_sha256_k35(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 2) + (rs1 << 30)) ^ ((rs1 >> 13) + rs2);
}

// ersetzt: slli srli add slli add xor
uint32_t nettle_sha256_k36(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 2) + (rs1 << 30)) ^ (rs2 + (rs1 << 19));
}

// ersetzt: srli add slli srli add xor
uint32_t nettle_sha256_k37(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 2) + rs2) ^ ((rs1 >> 13) + (rs1 << 19));
}

// ersetzt: slli add slli srli add xor
uint32_t nettle_sha256_k38(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 << 30)) ^ ((rs1 >> 13) + (rs1 << 19));
}

// ersetzt: srli add srli slli add xor
uint32_t nettle_sha256_k39(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 >> 6)) ^ ((rs1 >> 11) + (rs1 << 21));
}

// ersetzt: slli srli slli add srli add xor xor
uint32_t nettle_sha256_k40(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13))) ^ rs2;
}

// ersetzt: slli srli add srli add xor srli xor
uint32_t nettle_sha256_k41(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + rs2)) ^ (rs1 >> 10);
}

// ersetzt: slli slli add srli add xor srli xor
uint32_t nettle_sha256_k42(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10);
}

// ersetzt: srli slli add srli slli add xor srli xor
uint32_t nettle_sha256_k43(uint32_t rs1) {
    return (((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3);
}

// ersetzt: slli slli srli add add xor srli xor
uint32_t nettle_sha256_k44(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 17) + (rs1 << 15)) ^ (rs2 + (rs1 << 13))) ^ (rs1 >> 10);
}

// ersetzt: srli slli add srli slli add xor xor
uint32_t nettle_sha256_k45(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14))) ^ rs2;
}

// ersetzt: srli slli add srli add xor srli xor
uint32_t nettle_sha256_k46(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + rs2)) ^ (rs1 >> 3);
}

// ersetzt: srli slli add slli add xor srli xor
uint32_t nettle_sha256_k47(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 7) + (rs1 << 25)) ^ (rs2 + (rs1 << 14))) ^ (rs1 >> 3);
}

// ersetzt: srli add srli slli add xor srli xor
uint32_t nettle_sha256_k48(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 7) + rs2) ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3);
}

// ersetzt: slli add srli slli add xor srli xor
uint32_t nettle_sha256_k49(uint32_t rs1, uint32_t rs2) {
    return ((rs2 + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3);
}

// ersetzt: slli srli slli add srli add xor
uint32_t nettle_sha256_k50(uint32_t rs1) {
    return ((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13));
}

// ersetzt: srli slli add srli slli add xor
uint32_t nettle_sha256_k51(uint32_t rs1) {
    return ((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14));
}

// ersetzt: slli srli add srli add xor
uint32_t nettle_sha256_k52(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 17) + (rs1 << 15)) ^ ((rs1 >> 19) + rs2);
}

// ersetzt: slli srli slli add add xor
uint32_t nettle_sha256_k53(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 17) + (rs1 << 15)) ^ (rs2 + (rs1 << 13));
}

// ersetzt: srli slli add srli add xor
uint32_t nettle_sha256_k54(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 17) + rs2) ^ ((rs1 >> 19) + (rs1 << 13));
}

// ersetzt: slli slli add srli add xor
uint32_t nettle_sha256_k55(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 << 15)) ^ ((rs1 >> 19) + (rs1 << 13));
}

// ersetzt: slli srli add xor srli xor
uint32_t nettle_sha256_k56(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10);
}

// ersetzt: srli slli add slli add xor
uint32_t nettle_sha256_k57(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 7) + (rs1 << 25)) ^ (rs2 + (rs1 << 14));
}

// ersetzt: srli add srli slli add xor
uint32_t nettle_sha256_k58(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 7) + rs2) ^ ((rs1 >> 18) + (rs1 << 14));
}

// ersetzt: slli add srli slli add xor
uint32_t nettle_sha256_k59(uint32_t rs1, uint32_t rs2) {
    return (rs2 + (rs1 << 25)) ^ ((rs1 >> 18) + (rs1 << 14));
}

// ersetzt: slli srli add xor srli xor
uint32_t nettle_sha256_k60(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 17) + (rs1 << 15)) ^ rs2) ^ (rs1 >> 10);
}

// ersetzt: slli srli add srli add xor srli xor
uint32_t nettle_sha256_k61(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 17) + rs2) ^ ((rs1 >> 19) + (rs1 << 13))) ^ (rs1 >> 10);
}

// ersetzt: srli slli add srli add xor
uint32_t nettle_sha256_k62(uint32_t rs1, uint32_t rs2) {
    return ((rs1 >> 7) + (rs1 << 25)) ^ ((rs1 >> 18) + rs2);
}

// ersetzt: srli slli add xor srli xor
uint32_t nettle_sha256_k63(uint32_t rs1, uint32_t rs2) {
    return (((rs1 >> 7) + (rs1 << 25)) ^ rs2) ^ (rs1 >> 3);
}

// ersetzt: srli slli add xor srli xor
uint32_t nettle_sha256_k64(uint32_t rs1, uint32_t rs2) {
    return (rs2 ^ ((rs1 >> 18) + (rs1 << 14))) ^ (rs1 >> 3);
}

// ersetzt: srli xor   k = 3, 10
uint32_t nettle_sha256_k65(uint32_t rs1, uint32_t rs2, uint32_t k) {
    return rs1 ^ (rs2 >> k);
}
