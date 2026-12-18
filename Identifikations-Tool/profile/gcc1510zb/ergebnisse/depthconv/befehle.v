`timescale 1ns/1ns

// ersetzt: addi mul
module depthconv_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + 32'h00000080) * rs1;
endmodule

// ersetzt: bset add
module depthconv_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + (32'h00000000 | (32'd1 << (rs1 & 32'd31)));
endmodule
