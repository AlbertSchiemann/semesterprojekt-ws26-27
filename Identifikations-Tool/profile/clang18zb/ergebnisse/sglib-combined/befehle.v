`timescale 1ns/1ns

// ersetzt: andi seqz li sub addi and
module sglib_combined_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ({31'd0, (rs1 & 32'h00000003) == 32'd0} + 32'hffffffff) & (32'h00000004 - (rs1 & 32'h00000003));
endmodule

// ersetzt: seqz li sub addi and
module sglib_combined_k2 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ({31'd0, rs1 == 32'd0} + 32'hffffffff) & (32'h00000004 - rs1);
endmodule

// ersetzt: andi seqz sub addi and
module sglib_combined_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ({31'd0, (rs1 & 32'h00000003) == 32'd0} + 32'hffffffff) & (rs2 - (rs1 & 32'h00000003));
endmodule

// ersetzt: li sub addi and
module sglib_combined_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + 32'hffffffff) & (32'h00000004 - rs1);
endmodule

// ersetzt: seqz sub addi and
module sglib_combined_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ({31'd0, rs1 == 32'd0} + 32'hffffffff) & (rs2 - rs1);
endmodule

// ersetzt: addi mulh srli srai add li mul sub
module sglib_combined_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_mulh; input [31:0] a, b; reg signed [63:0] p; begin p = $signed(a) * $signed(b); f_mulh = p[63:32]; end endfunction
  assign rd = (rs1 + 32'h00000001) - (($unsigned($signed(f_mulh((rs1 + 32'h00000001), rs2)) >>> (32'h00000004 & 32'd31)) + (f_mulh((rs1 + 32'h00000001), rs2) >> (32'h0000001f & 32'd31))) * 32'h00000065);
endmodule

// ersetzt: mulhu srli sh2add slli sub
module sglib_combined_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_mulhu; input [31:0] a, b; reg [63:0] p; begin p = {32'd0, a} * {32'd0, b}; f_mulhu = p[63:32]; end endfunction
  assign rd = rs1 - ((((f_mulhu(rs1, rs2) >> (32'h00000004 & 32'd31)) << 2) + (f_mulhu(rs1, rs2) >> (32'h00000004 & 32'd31))) << (32'h00000002 & 32'd31));
endmodule

// ersetzt: zext.h addi
module sglib_combined_k22 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 & 32'h0000ffff) + 32'hffffffff;
endmodule
