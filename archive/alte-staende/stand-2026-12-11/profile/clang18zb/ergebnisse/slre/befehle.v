`timescale 1ns/1ns

// ersetzt: slti addi and add
module slre_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + (({31'd0, $signed(rs2) < $signed(32'h00000001)} + 32'hffffffff) & rs2);
endmodule

// ersetzt: addi addi
module slre_k3 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h000007ff) + 32'h00000169;
endmodule

// ersetzt: addi add
module slre_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000001) + rs2;
endmodule
