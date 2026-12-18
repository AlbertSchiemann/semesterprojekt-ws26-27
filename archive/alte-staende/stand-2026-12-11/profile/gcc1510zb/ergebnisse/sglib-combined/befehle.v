`timescale 1ns/1ns

// ersetzt: mulh srai srai sub sh2add sh2add sh2add
module sglib_combined_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_mulh; input [31:0] a, b; reg signed [63:0] p; begin p = $signed(a) * $signed(b); f_mulh = p[63:32]; end endfunction
  assign rd = (((((($unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs1) >>> (32'h0000001f & 32'd31))) << 2) + ($unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs1) >>> (32'h0000001f & 32'd31)))) << 2) + ((($unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs1) >>> (32'h0000001f & 32'd31))) << 2) + ($unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs1) >>> (32'h0000001f & 32'd31))))) << 2) + ($unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs1) >>> (32'h0000001f & 32'd31)));
endmodule

// ersetzt: srai srai sub sh2add sh2add sh2add
module sglib_combined_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((((($unsigned($signed(rs1) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31))) << 2) + ($unsigned($signed(rs1) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31)))) << 2) + ((($unsigned($signed(rs1) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31))) << 2) + ($unsigned($signed(rs1) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31))))) << 2) + ($unsigned($signed(rs1) >>> (32'h00000004 & 32'd31)) - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31)));
endmodule

// ersetzt: srai sub sh2add sh2add sh2add
module sglib_combined_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((((($unsigned($signed(rs2) >>> (32'h00000004 & 32'd31)) - rs1) << 2) + ($unsigned($signed(rs2) >>> (32'h00000004 & 32'd31)) - rs1)) << 2) + ((($unsigned($signed(rs2) >>> (32'h00000004 & 32'd31)) - rs1) << 2) + ($unsigned($signed(rs2) >>> (32'h00000004 & 32'd31)) - rs1))) << 2) + ($unsigned($signed(rs2) >>> (32'h00000004 & 32'd31)) - rs1);
endmodule

// ersetzt: srai sub sh2add sh2add sh2add
module sglib_combined_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((((rs1 - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31))) << 2) + (rs1 - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31)))) << 2) + (((rs1 - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31))) << 2) + (rs1 - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31))))) << 2) + (rs1 - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31)));
endmodule

// ersetzt: mulhu srli sh2add slli sub
module sglib_combined_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_mulhu; input [31:0] a, b; reg [63:0] p; begin p = {32'd0, a} * {32'd0, b}; f_mulhu = p[63:32]; end endfunction
  assign rd = rs1 - ((((f_mulhu(rs1, rs2) >> (32'h00000004 & 32'd31)) << 2) + (f_mulhu(rs1, rs2) >> (32'h00000004 & 32'd31))) << (32'h00000002 & 32'd31));
endmodule
