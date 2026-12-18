`timescale 1ns/1ns

// ersetzt: slli add
module wikisort_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000003 & 32'd31)) + rs2;
endmodule

// ersetzt: addi add slli srli
module wikisort_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 + 32'h00000039)) << (32'h00000001 & 32'd31)) >> (32'h00000001 & 32'd31);
endmodule

// ersetzt: add slli srli
module wikisort_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + rs2) << (32'h00000001 & 32'd31)) >> (32'h00000001 & 32'd31);
endmodule

// ersetzt: addi add slli
module wikisort_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 + 32'h00000039)) << (32'h00000001 & 32'd31);
endmodule

// ersetzt: addi mul
module wikisort_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 * (rs2 + 32'hfffffe6d);
endmodule

// ersetzt: add addi
module wikisort_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) + 32'hfffffffe;
endmodule
