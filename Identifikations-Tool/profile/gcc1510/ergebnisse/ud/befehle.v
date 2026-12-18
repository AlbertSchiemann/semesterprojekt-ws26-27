`timescale 1ns/1ns

// ersetzt: neg slli
module ud_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (32'd0 - rs1) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: addi add
module ud_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + 32'hfffffffc) + rs2;
endmodule

// ersetzt: addi add
module ud_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + 32'hffffffb0) + rs2;
endmodule

// ersetzt: li mul
module ud_k2 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = rs1 * 32'h00000054;
endmodule
