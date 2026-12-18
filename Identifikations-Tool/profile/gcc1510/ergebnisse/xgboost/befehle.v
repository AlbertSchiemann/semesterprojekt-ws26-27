`timescale 1ns/1ns

// ersetzt: slli srai
module xgboost_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = $unsigned($signed((rs1 << (32'h00000018 & 32'd31))) >>> (32'h00000018 & 32'd31));
endmodule

// ersetzt: addi add
module xgboost_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000001) + rs2;
endmodule

// ersetzt: andi add
module xgboost_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 & 32'h0000007f) + rs1;
endmodule
