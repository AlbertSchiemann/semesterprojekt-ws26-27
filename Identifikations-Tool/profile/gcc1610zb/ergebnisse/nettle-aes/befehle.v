`timescale 1ns/1ns

// ersetzt: srli zext.b addi sh2add
module nettle_aes_f1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs2 >> (32'h00000010 & 32'd31)) & 32'h000000ff) + 32'h00000240) << 2) + rs1;
endmodule

// ersetzt: srli zext.b addi sh2add
module nettle_aes_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs2 >> (32'h00000010 & 32'd31)) & 32'h000000ff) + 32'h00000240) << 2) + rs1;
endmodule

// ersetzt: srli zext.b   k = 8, 16
module nettle_aes_k2 (
  input  [31:0] rs1,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = (rs1 >> (kk & 32'd31)) & 32'h000000ff;
endmodule

// ersetzt: srli zext.b sh2add
module nettle_aes_f2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 >> (32'h00000008 & 32'd31)) & 32'h000000ff) << 2) + rs1;
endmodule

// ersetzt: zext.b sh2add
module nettle_aes_f3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 & 32'h000000ff) << 2) + rs2;
endmodule

// ersetzt: zext.b sh2add
module nettle_aes_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 & 32'h000000ff) << 2) + rs2;
endmodule

// ersetzt: zext.b addi sh2add
module nettle_aes_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 & 32'h000000ff) + 32'h00000240) << 2) + rs2;
endmodule

// ersetzt: srli zext.b sh2add
module nettle_aes_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 >> (32'h00000008 & 32'd31)) & 32'h000000ff) << 2) + rs1;
endmodule

// ersetzt: srli addi sh2add
module nettle_aes_f5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 >> (32'h00000018 & 32'd31)) + 32'h00000340) << 2) + rs1;
endmodule

// ersetzt: srli addi sh2add
module nettle_aes_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 >> (32'h00000018 & 32'd31)) + 32'h00000340) << 2) + rs1;
endmodule

// ersetzt: srli zext.b addi
module nettle_aes_k7 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000010 & 32'd31)) & 32'h000000ff) + 32'h00000240;
endmodule

// ersetzt: zext.b addi
module nettle_aes_k10 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 & 32'h000000ff) + 32'h00000240;
endmodule

// ersetzt: addi sh2add
module nettle_aes_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + 32'h00000240) << 2) + rs2;
endmodule

// ersetzt: addi sh2add
module nettle_aes_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + 32'h00000340) << 2) + rs2;
endmodule

// ersetzt: srli addi
module nettle_aes_k11 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 >> (32'h00000018 & 32'd31)) + 32'h00000340;
endmodule

// ersetzt: srli zext.b add   k = 8, 16
module nettle_aes_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + ((rs2 >> (kk & 32'd31)) & 32'h000000ff);
endmodule

// ersetzt: slli or   k = 8, 16, 24
module nettle_aes_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 | (rs2 << (kk & 32'd31));
endmodule

// ersetzt: zext.b add
module nettle_aes_k14 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 & 32'h000000ff) + rs1;
endmodule
