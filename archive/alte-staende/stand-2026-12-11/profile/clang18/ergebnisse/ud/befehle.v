`timescale 1ns/1ns

// ersetzt: slli add
module ud_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + (rs1 << (32'h00000002 & 32'd31));
endmodule

// ersetzt: add addi
module ud_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) + 32'h00000054;
endmodule
