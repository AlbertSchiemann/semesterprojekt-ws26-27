`timescale 1ns/1ns

// ersetzt: sll neg srl or
module md5sum_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 >> ((32'd0 - rs2) & 32'd31)) | (rs1 << (rs2 & 32'd31));
endmodule

// ersetzt: slli add
module md5sum_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: neg srl
module md5sum_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 >> ((32'd0 - rs2) & 32'd31);
endmodule

// ersetzt: not and
module md5sum_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 & (~rs2);
endmodule

// ersetzt: not or
module md5sum_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 | (~rs2);
endmodule
