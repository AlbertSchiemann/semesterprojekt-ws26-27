`timescale 1ns/1ns

// ersetzt: mul srli
module picojpeg_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 * rs2) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: addi sh1add
module picojpeg_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << 1) + (rs2 + 32'hfffffe64);
endmodule

// ersetzt: srli sub
module picojpeg_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 - (rs2 >> (32'h00000008 & 32'd31));
endmodule

// ersetzt: sext.h mul addi srli
module picojpeg_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_sexth; input [31:0] a; f_sexth = {{16{a[15]}}, a[15:0]}; endfunction
  assign rd = ((f_sexth(rs2) * rs1) + 32'h00000080) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: addi addi
module picojpeg_k5 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'hfffffe64) + 32'h00000080;
endmodule

// ersetzt: srli add
module picojpeg_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + (rs2 >> (32'h00000008 & 32'd31));
endmodule

// ersetzt: srli add addi
module picojpeg_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + (rs2 >> (32'h00000008 & 32'd31))) + 32'hffffff4d;
endmodule

// ersetzt: srli add addi
module picojpeg_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + (rs2 >> (32'h00000008 & 32'd31))) + 32'hffffff1d;
endmodule

// ersetzt: srli sub addi
module picojpeg_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 - (rs2 >> (32'h00000008 & 32'd31))) + 32'h0000002c;
endmodule
