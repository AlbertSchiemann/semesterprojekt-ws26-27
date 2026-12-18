`timescale 1ns/1ns

// ersetzt: sh1add slli add addi srli add add zext.h
module picojpeg_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31)) + (rs1 + 32'hffffff1d)) + rs2) & 32'h0000ffff;
endmodule

// ersetzt: sh1add slli add addi srli add add
module picojpeg_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31)) + (rs1 + 32'hffffff1d)) + rs2;
endmodule

// ersetzt: sh1add slli add addi srli add
module picojpeg_k3 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31)) + (rs1 + 32'hffffff1d);
endmodule

// ersetzt: sh1add sh2add slli sub srli add
module picojpeg_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((((((rs2 << 1) + rs2) << 2) + rs2) << (32'h00000003 & 32'd31)) - rs2) >> (32'h00000008 & 32'd31)) + rs1;
endmodule

// ersetzt: add zext.h
module picojpeg_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + rs2) & 32'h0000ffff;
endmodule

// ersetzt: slli add addi srli add
module picojpeg_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs2 << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31)) + (rs1 + 32'hffffff1d);
endmodule

// ersetzt: sh1add sh2add slli sub srli
module picojpeg_k7 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((((((rs1 << 1) + rs1) << 2) + rs1) << (32'h00000003 & 32'd31)) - rs1) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: sh1add slli add srli
module picojpeg_k10 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31);
endmodule

// ersetzt: slli add srli add
module picojpeg_k11 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs2 << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31)) + rs1;
endmodule

// ersetzt: sh2add sh1add srli sub
module picojpeg_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 - (((((rs2 << 2) + rs2) << 1) + rs2) >> (32'h00000005 & 32'd31));
endmodule

// ersetzt: sh1add sh2add slli sub
module picojpeg_k8 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (((((rs1 << 1) + rs1) << 2) + rs1) << (32'h00000003 & 32'd31)) - rs1;
endmodule

// ersetzt: sh2add slli sub srli
module picojpeg_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((((rs1 << 2) + rs2) << (32'h00000003 & 32'd31)) - rs2) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: addi srli add
module picojpeg_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 >> (32'h00000007 & 32'd31)) + (rs1 + 32'hffffff1d);
endmodule

// ersetzt: sh1add sh2add slli
module picojpeg_k16 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((((rs1 << 1) + rs1) << 2) + rs1) << (32'h00000003 & 32'd31);
endmodule

// ersetzt: sh2add sh1add srli
module picojpeg_k17 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((((rs1 << 2) + rs1) << 1) + rs1) >> (32'h00000005 & 32'd31);
endmodule

// ersetzt: sh2add slli sub
module picojpeg_k18 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (((rs1 << 2) + rs2) << (32'h00000003 & 32'd31)) - rs2;
endmodule

// ersetzt: sh1add slli add
module picojpeg_k19 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ((rs1 << 1) + rs1) + (((rs1 << 1) + rs1) << (32'h00000005 & 32'd31));
endmodule

// ersetzt: slli sub srli
module picojpeg_k20 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 << (32'h00000003 & 32'd31)) - rs1) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: slli add srli
module picojpeg_k21 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + (rs1 << (32'h00000005 & 32'd31))) >> (32'h00000007 & 32'd31);
endmodule

// ersetzt: srli add   k = 7, 8
module picojpeg_k14 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 >> (kk & 32'd31));
endmodule

// ersetzt: srli sub   k = 5, 8
module picojpeg_k15 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 - (rs2 >> (kk & 32'd31));
endmodule
