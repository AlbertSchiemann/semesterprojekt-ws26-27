`timescale 1ns/1ns

// ersetzt: addi add slli srli
module tarfind_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs1 + 32'h00000039)) << (32'h00000001 & 32'd31)) >> (32'h00000001 & 32'd31);
endmodule

// ersetzt: add slli srli
module tarfind_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 + rs2) << (32'h00000001 & 32'd31)) >> (32'h00000001 & 32'd31);
endmodule

// ersetzt: addi add slli
module tarfind_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 + (rs1 + 32'h00000039)) << (32'h00000001 & 32'd31);
endmodule

// ersetzt: slli srli
module tarfind_k6 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000001 & 32'd31)) >> (32'h00000001 & 32'd31);
endmodule

// ersetzt: add slli
module tarfind_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) << (32'h00000001 & 32'd31);
endmodule

// ersetzt: sub addi
module tarfind_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 - rs2) + 32'h00000041;
endmodule

// ersetzt: srli add
module tarfind_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 >> (32'h00000003 & 32'd31)) + rs1;
endmodule

// ersetzt: addi add
module tarfind_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + (rs1 + 32'h00000039);
endmodule

// ersetzt: addi mul
module tarfind_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 * (rs2 + 32'hfffffe6d);
endmodule
