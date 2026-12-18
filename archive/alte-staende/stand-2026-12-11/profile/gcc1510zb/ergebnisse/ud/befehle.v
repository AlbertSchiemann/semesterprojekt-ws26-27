`timescale 1ns/1ns

// ersetzt: neg slli
module ud_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (32'd0 - rs1) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: sh2add slli add
module ud_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << 2) + rs1) << (32'h00000004 & 32'd31)) + rs2;
endmodule

// ersetzt: sh2add sh2add
module ud_k3 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 << 2) + rs1) << 2) + rs1;
endmodule

// ersetzt: addi sh2add
module ud_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 << 2) + (rs1 + 32'hfffffffc);
endmodule
