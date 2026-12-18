`timescale 1ns/1ns

// ersetzt: add slli srli
module wikisort_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + rs2) << (32'h00000001 & 32'd31)) >> (32'h00000001 & 32'd31);
endmodule

// ersetzt: addi mul
module wikisort_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 * (rs2 + 32'hfffffe6d);
endmodule
