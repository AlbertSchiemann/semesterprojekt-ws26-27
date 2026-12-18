`timescale 1ns/1ns

// ersetzt: slli add
module md5sum_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: not or
module md5sum_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (~rs2) | rs1;
endmodule
