`timescale 1ns/1ns

// ersetzt: slli srli add   k = 7, 10, 13, 14, 15, 19, 21, 25, 26, 30
module nettle_sha256_k1 (
  input  [31:0] rs1,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = (rs1 << (kk & 32'd31)) | (rs1 >> ((32'd32 - kk) & 32'd31));
endmodule

// ersetzt: slli srli add xor   k = 7, 10, 13, 14, 15, 19, 21, 25, 26, 30
module nettle_sha256_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = ((rs1 << (kk & 32'd31)) | (rs1 >> ((32'd32 - kk) & 32'd31))) ^ rs2;
endmodule

// ersetzt: srli slli add srli slli add xor srli slli add xor add
module nettle_sha256_f1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)))) + rs2;
endmodule

// ersetzt: slli srli add slli srli add xor slli srli add xor add
module nettle_sha256_f2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)))) + rs2;
endmodule

// ersetzt: srli slli add srli slli add xor srli slli add xor add
module nettle_sha256_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)))) + rs2;
endmodule

// ersetzt: slli srli add slli srli add xor slli srli add xor add
module nettle_sha256_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)))) + rs2;
endmodule

// ersetzt: srli slli add srli slli add xor srli slli add xor
module nettle_sha256_k5 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: slli srli add slli srli add xor slli srli add xor
module nettle_sha256_k6 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: srli slli add srli add xor srli slli add xor
module nettle_sha256_k10 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + rs2)) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: srli slli add slli add xor srli slli add xor
module nettle_sha256_k11 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ (rs2 + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: slli srli add slli srli add xor srli add xor
module nettle_sha256_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + rs2);
endmodule

// ersetzt: slli srli add slli srli add xor slli add xor
module nettle_sha256_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ (rs2 + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: slli srli add srli add xor slli srli add xor
module nettle_sha256_k14 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + rs2)) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: slli srli add slli add xor slli srli add xor
module nettle_sha256_k15 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ (rs2 + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: srli add slli srli add xor slli srli add xor
module nettle_sha256_k16 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + rs2) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: slli add slli srli add xor slli srli add xor
module nettle_sha256_k17 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: srli add srli slli add xor srli slli add xor
module nettle_sha256_k18 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: srli slli add srli slli add xor srli add xor
module nettle_sha256_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + rs2);
endmodule

// ersetzt: srli slli add srli slli add xor slli add xor
module nettle_sha256_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ (rs2 + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: slli add   k = 7, 10, 13, 14, 15, 19, 21, 25, 26, 30
module nettle_sha256_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 << (kk & 32'd31));
endmodule

// ersetzt: srli add   k = 2, 6, 7, 11, 13, 17, 18, 19, 22, 25
module nettle_sha256_k19 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 >> (kk & 32'd31));
endmodule

// ersetzt: slli slli add srli add slli xor srli add xor
module nettle_sha256_k20 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 << (32'h0000001a & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: srli slli add srli slli add xor xor
module nettle_sha256_k21 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ rs2;
endmodule

// ersetzt: srli slli add xor srli slli add xor
module nettle_sha256_k22 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ rs2) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: slli srli add slli srli add xor xor
module nettle_sha256_k23 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ rs2;
endmodule

// ersetzt: slli srli add xor slli srli add xor
module nettle_sha256_k24 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ rs2) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: srli slli add xor srli slli add xor
module nettle_sha256_k25 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)))) ^ ((rs1 >> (32'h00000019 & 32'd31)) + (rs1 << (32'h00000007 & 32'd31)));
endmodule

// ersetzt: slli srli add xor slli srli add xor
module nettle_sha256_k26 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)))) ^ ((rs1 >> (32'h00000016 & 32'd31)) + (rs1 << (32'h0000000a & 32'd31)));
endmodule

// ersetzt: slli srli slli add srli add xor srli xor add
module nettle_sha256_f23 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31))) + rs2;
endmodule

// ersetzt: slli srli slli add srli add xor srli xor add
module nettle_sha256_k27 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31))) + rs2;
endmodule

// ersetzt: srli slli add srli slli add xor
module nettle_sha256_k28 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)));
endmodule

// ersetzt: slli srli add slli srli add xor
module nettle_sha256_k29 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)));
endmodule

// ersetzt: slli srli slli add srli add xor srli xor
module nettle_sha256_k30 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: srli slli add srli slli add xor srli xor add
module nettle_sha256_f27 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + ((((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31)));
endmodule

// ersetzt: srli slli add srli slli add xor srli xor add
module nettle_sha256_k31 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + ((((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31)));
endmodule

// ersetzt: srli slli add srli add xor
module nettle_sha256_k32 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + rs2);
endmodule

// ersetzt: srli slli add slli add xor
module nettle_sha256_k33 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 << (32'h0000001a & 32'd31)) + (rs1 >> (32'h00000006 & 32'd31))) ^ (rs2 + (rs1 << (32'h00000015 & 32'd31)));
endmodule

// ersetzt: slli add srli slli add xor
module nettle_sha256_k34 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 << (32'h0000001a & 32'd31)) + rs2) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)));
endmodule

// ersetzt: slli srli add srli add xor
module nettle_sha256_k35 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + rs2);
endmodule

// ersetzt: slli srli add slli add xor
module nettle_sha256_k36 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000002 & 32'd31)) + (rs1 << (32'h0000001e & 32'd31))) ^ (rs2 + (rs1 << (32'h00000013 & 32'd31)));
endmodule

// ersetzt: srli add slli srli add xor
module nettle_sha256_k37 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000002 & 32'd31)) + rs2) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)));
endmodule

// ersetzt: slli add slli srli add xor
module nettle_sha256_k38 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 << (32'h0000001e & 32'd31))) ^ ((rs1 >> (32'h0000000d & 32'd31)) + (rs1 << (32'h00000013 & 32'd31)));
endmodule

// ersetzt: srli add srli slli add xor
module nettle_sha256_k39 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 >> (32'h00000006 & 32'd31))) ^ ((rs1 >> (32'h0000000b & 32'd31)) + (rs1 << (32'h00000015 & 32'd31)));
endmodule

// ersetzt: slli srli slli add srli add xor xor
module nettle_sha256_k40 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ rs2;
endmodule

// ersetzt: slli srli add srli add xor srli xor
module nettle_sha256_k41 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + rs2)) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: slli slli add srli add xor srli xor
module nettle_sha256_k42 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: srli slli add srli slli add xor srli xor
module nettle_sha256_k43 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: slli slli srli add add xor srli xor
module nettle_sha256_k44 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ (rs2 + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: srli slli add srli slli add xor xor
module nettle_sha256_k45 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ rs2;
endmodule

// ersetzt: srli slli add srli add xor srli xor
module nettle_sha256_k46 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + rs2)) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: srli slli add slli add xor srli xor
module nettle_sha256_k47 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ (rs2 + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: srli add srli slli add xor srli xor
module nettle_sha256_k48 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000007 & 32'd31)) + rs2) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: slli add srli slli add xor srli xor
module nettle_sha256_k49 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: slli srli slli add srli add xor
module nettle_sha256_k50 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)));
endmodule

// ersetzt: srli slli add srli slli add xor
module nettle_sha256_k51 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)));
endmodule

// ersetzt: slli srli add srli add xor
module nettle_sha256_k52 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + rs2);
endmodule

// ersetzt: slli srli slli add add xor
module nettle_sha256_k53 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ (rs2 + (rs1 << (32'h0000000d & 32'd31)));
endmodule

// ersetzt: srli slli add srli add xor
module nettle_sha256_k54 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000011 & 32'd31)) + rs2) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)));
endmodule

// ersetzt: slli slli add srli add xor
module nettle_sha256_k55 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 << (32'h0000000f & 32'd31))) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)));
endmodule

// ersetzt: slli srli add xor srli xor
module nettle_sha256_k56 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: srli slli add slli add xor
module nettle_sha256_k57 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ (rs2 + (rs1 << (32'h0000000e & 32'd31)));
endmodule

// ersetzt: srli add srli slli add xor
module nettle_sha256_k58 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000007 & 32'd31)) + rs2) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)));
endmodule

// ersetzt: slli add srli slli add xor
module nettle_sha256_k59 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)));
endmodule

// ersetzt: slli srli add xor srli xor
module nettle_sha256_k60 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000011 & 32'd31)) + (rs1 << (32'h0000000f & 32'd31))) ^ rs2) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: slli srli add srli add xor srli xor
module nettle_sha256_k61 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000011 & 32'd31)) + rs2) ^ ((rs1 >> (32'h00000013 & 32'd31)) + (rs1 << (32'h0000000d & 32'd31)))) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: srli slli add srli add xor
module nettle_sha256_k62 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ ((rs1 >> (32'h00000012 & 32'd31)) + rs2);
endmodule

// ersetzt: srli slli add xor srli xor
module nettle_sha256_k63 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000007 & 32'd31)) + (rs1 << (32'h00000019 & 32'd31))) ^ rs2) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: srli slli add xor srli xor
module nettle_sha256_k64 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 ^ ((rs1 >> (32'h00000012 & 32'd31)) + (rs1 << (32'h0000000e & 32'd31)))) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: srli xor   k = 3, 10
module nettle_sha256_k65 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 ^ (rs2 >> (kk & 32'd31));
endmodule
