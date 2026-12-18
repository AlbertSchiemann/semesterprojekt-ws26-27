`timescale 1ns/1ns

// ersetzt: addi add bclri
module crc32_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 + 32'h00000039)) & ~(32'd1 << (32'h0000001f & 32'd31));
endmodule

// ersetzt: xor zext.b
module crc32_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 ^ rs2) & 32'h000000ff;
endmodule

// ersetzt: srli xor
module crc32_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 >> (32'h00000008 & 32'd31)) ^ rs1;
endmodule

// ersetzt: zext.b sh2add
module crc32_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 & 32'h000000ff) << 2) + rs2;
endmodule

// ersetzt: add bclri
module crc32_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) & ~(32'd1 << (32'h0000001f & 32'd31));
endmodule

// ersetzt: addi add
module crc32_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + (rs1 + 32'h00000039);
endmodule

// ersetzt: addi mul
module crc32_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 * (rs2 + 32'hfffffe6d);
endmodule
