`timescale 1ns/1ns

// ersetzt: slli add   k = 2, 8, 24
module nettle_aes_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 << (kk & 32'd31));
endmodule

// ersetzt: zext.b slli add
module nettle_aes_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 & 32'h000000ff) << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: srli addi slli add
module nettle_aes_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 >> (32'h00000018 & 32'd31)) + 32'h00000340) << (32'h00000002 & 32'd31)) + rs1;
endmodule

// ersetzt: srli zext.b addi slli add
module nettle_aes_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs2 >> (32'h00000010 & 32'd31)) & 32'h000000ff) + 32'h00000240) << (32'h00000002 & 32'd31)) + rs1;
endmodule

// ersetzt: srli zext.b   k = 8, 16
module nettle_aes_k5 (
  input  [31:0] rs1,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = (rs1 >> (kk & 32'd31)) & 32'h000000ff;
endmodule

// ersetzt: addi slli add
module nettle_aes_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + 32'h00000240) << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: zext.b addi slli add
module nettle_aes_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 & 32'h000000ff) + 32'h00000240) << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: srli zext.b addi slli
module nettle_aes_k8 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 >> (32'h00000010 & 32'd31)) & 32'h000000ff) + 32'h00000240) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: srli zext.b slli add
module nettle_aes_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 >> (32'h00000008 & 32'd31)) & 32'h000000ff) << (32'h00000002 & 32'd31)) + rs1;
endmodule

// ersetzt: zext.b slli
module nettle_aes_k10 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 & 32'h000000ff) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: addi slli add
module nettle_aes_k11 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + 32'h00000340) << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: srli addi slli
module nettle_aes_k12 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000018 & 32'd31)) + 32'h00000340) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: srli zext.b slli
module nettle_aes_k15 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000008 & 32'd31)) & 32'h000000ff) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: zext.b addi slli
module nettle_aes_k13 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 & 32'h000000ff) + 32'h00000240) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: srli zext.b addi
module nettle_aes_k14 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 >> (32'h00000010 & 32'd31)) & 32'h000000ff) + 32'h00000240;
endmodule

// ersetzt: addi slli
module nettle_aes_k16 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000240) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: srli addi
module nettle_aes_k17 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 >> (32'h00000018 & 32'd31)) + 32'h00000340;
endmodule

// ersetzt: addi slli
module nettle_aes_k18 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000340) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: zext.b addi
module nettle_aes_k19 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 & 32'h000000ff) + 32'h00000240;
endmodule

// ersetzt: srli zext.b add   k = 8, 16
module nettle_aes_k20 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + ((rs2 >> (kk & 32'd31)) & 32'h000000ff);
endmodule

// ersetzt: slli or   k = 8, 16, 24
module nettle_aes_k21 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 | (rs2 << (kk & 32'd31));
endmodule

// ersetzt: zext.b add
module nettle_aes_k22 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 & 32'h000000ff) + rs1;
endmodule
