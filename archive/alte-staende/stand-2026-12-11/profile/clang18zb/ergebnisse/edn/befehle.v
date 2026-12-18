`timescale 1ns/1ns

// ersetzt: sext.h mul
module edn_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_sexth; input [31:0] a; f_sexth = {{16{a[15]}}, a[15:0]}; endfunction
  assign rd = rs2 * f_sexth(rs1);
endmodule

// ersetzt: sh1add srli add
module edn_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs2 << 1) + rs2) >> (32'h0000000f & 32'd31)) + rs1;
endmodule

// ersetzt: srai mul srli
module edn_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ($unsigned($signed(rs1) >>> (32'h00000010 & 32'd31)) * rs2) >> (32'h00000010 & 32'd31);
endmodule

// ersetzt: mul add
module edn_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + (rs1 * rs1);
endmodule
