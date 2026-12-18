`timescale 1ns/1ns

// ersetzt: sh1add srai add
module edn_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed(((rs2 << 1) + rs2)) >>> (32'h0000000f & 32'd31)) + rs1;
endmodule

// ersetzt: srai add   k = 15, 16
module edn_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + $unsigned($signed(rs2) >>> (kk & 32'd31));
endmodule

// ersetzt: add sext.h
module edn_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_sexth; input [31:0] a; f_sexth = {{16{a[15]}}, a[15:0]}; endfunction
  assign rd = f_sexth((rs1 + rs2));
endmodule

// ersetzt: add srai
module edn_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed((rs1 + rs2)) >>> (32'h0000000f & 32'd31));
endmodule
