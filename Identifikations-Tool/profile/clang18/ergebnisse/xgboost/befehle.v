`timescale 1ns/1ns

// ersetzt: add addi
module xgboost_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) + 32'h00000001;
endmodule

// ersetzt: andi add
module xgboost_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + (rs2 & 32'h0000007f);
endmodule
