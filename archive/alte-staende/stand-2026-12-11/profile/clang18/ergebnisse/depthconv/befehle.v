`timescale 1ns/1ns

// ersetzt: addi mul
module depthconv_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + 32'h00000080) * rs1;
endmodule

// ersetzt: neg and
module depthconv_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (32'd0 - rs2) & rs1;
endmodule

// ersetzt: addi and
module depthconv_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 & (rs2 + 32'hffffffff);
endmodule

// ersetzt: addi addi
module depthconv_k4 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'hfffff840) + 32'h00000040;
endmodule
