`timescale 1ns/1ns

// ersetzt: sh2add slli add
module ud_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << 2) + rs1) << (32'h00000004 & 32'd31)) + rs2;
endmodule

// ersetzt: sh2add slli
module ud_k2 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 << 2) + rs1) << (32'h00000004 & 32'd31);
endmodule

// ersetzt: slli add
module ud_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000004 & 32'd31)) + rs2;
endmodule

// ersetzt: sh2add slli add sh2add
module ud_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << 2) + ((((rs1 << 2) + rs1) << (32'h00000004 & 32'd31)) + rs2);
endmodule

// ersetzt: sh2add addi
module ud_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 << 2) + rs2) + 32'h00000004;
endmodule
