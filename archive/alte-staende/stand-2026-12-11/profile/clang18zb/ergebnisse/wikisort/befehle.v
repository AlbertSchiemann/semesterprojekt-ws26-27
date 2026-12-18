`timescale 1ns/1ns

// ersetzt: addi add bclri
module wikisort_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 + 32'h00000039)) & ~(32'd1 << (32'h0000001f & 32'd31));
endmodule

// ersetzt: addi mul
module wikisort_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 * (rs2 + 32'hfffffe6d);
endmodule

// ersetzt: add addi
module wikisort_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) + 32'hfffffffe;
endmodule
