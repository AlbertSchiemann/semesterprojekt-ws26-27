`timescale 1ns/1ns

// ersetzt: add addi
module matmult_int_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) + 32'h00000050;
endmodule

// ersetzt: li mul
module matmult_int_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = rs1 * 32'h00000050;
endmodule
