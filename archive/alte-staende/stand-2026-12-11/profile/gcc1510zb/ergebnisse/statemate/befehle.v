`timescale 1ns/1ns

// ersetzt: neg addi
module statemate_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (32'd0 - rs1) + 32'h00000080;
endmodule
