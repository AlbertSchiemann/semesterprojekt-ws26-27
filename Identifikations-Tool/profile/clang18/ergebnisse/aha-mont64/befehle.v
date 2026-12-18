`timescale 1ns/1ns

// ersetzt: srli slli or   k = 1, 31
module aha_mont64_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = (rs1 << (kk & 32'd31)) | (rs2 >> ((32'd32 - kk) & 32'd31));
endmodule

// ersetzt: slli or   k = 1, 31
module aha_mont64_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 | (rs2 << (kk & 32'd31));
endmodule

// ersetzt: srli or   k = 1, 31
module aha_mont64_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 | (rs2 >> (kk & 32'd31));
endmodule

// ersetzt: sltiu seqz and
module aha_mont64_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = {31'd0, rs2 == 32'd0} & {31'd0, rs1 < 32'h00000040};
endmodule

// ersetzt: seqz and
module aha_mont64_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = {31'd0, rs2 == 32'd0} & rs1;
endmodule

// ersetzt: sltiu and
module aha_mont64_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 & {31'd0, rs2 < 32'h00000040};
endmodule

// ersetzt: seqz add
module aha_mont64_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + {31'd0, rs2 == 32'd0};
endmodule
