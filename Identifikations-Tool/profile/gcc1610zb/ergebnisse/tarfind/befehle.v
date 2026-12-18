`timescale 1ns/1ns

// ersetzt: mulh srai srai sub
module tarfind_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_mulh; input [31:0] a, b; reg signed [63:0] p; begin p = $signed(a) * $signed(b); f_mulh = p[63:32]; end endfunction
  assign rd = $unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000003 & 32'd31)) - $unsigned($signed(rs1) >>> (32'h0000001f & 32'd31));
endmodule

// ersetzt: srai srai sub
module tarfind_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed(rs1) >>> (32'h00000003 & 32'd31)) - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31));
endmodule

// ersetzt: sh2add slli
module tarfind_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 << 2) + rs2) << (32'h00000001 & 32'd31);
endmodule

// ersetzt: add bclri
module tarfind_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) & ~(32'd1 << (32'h0000001f & 32'd31));
endmodule

// ersetzt: sub addi
module tarfind_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 - rs2) + 32'h00000041;
endmodule

// ersetzt: srai sub
module tarfind_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed(rs2) >>> (32'h00000003 & 32'd31)) - rs1;
endmodule

// ersetzt: srai sub
module tarfind_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 - $unsigned($signed(rs2) >>> (32'h0000001f & 32'd31));
endmodule

// ersetzt: mulh srai
module tarfind_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_mulh; input [31:0] a, b; reg signed [63:0] p; begin p = $signed(a) * $signed(b); f_mulh = p[63:32]; end endfunction
  assign rd = $unsigned($signed(f_mulh(rs1, rs2)) >>> (32'h00000003 & 32'd31));
endmodule

// ersetzt: addi mul
module tarfind_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 * (rs2 + 32'hfffffe6d);
endmodule
