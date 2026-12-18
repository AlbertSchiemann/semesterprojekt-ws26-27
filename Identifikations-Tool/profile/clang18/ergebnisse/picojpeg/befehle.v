`timescale 1ns/1ns

// ersetzt: addi slli add
module picojpeg_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000001 & 32'd31)) + (rs2 + 32'hfffffe64);
endmodule

// ersetzt: mul srli
module picojpeg_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 * rs2) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: slli add
module picojpeg_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000001 & 32'd31)) + rs2;
endmodule

// ersetzt: addi add
module picojpeg_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 + (rs1 + 32'hfffffe64);
endmodule

// ersetzt: slli srai mul addi srli
module picojpeg_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (($unsigned($signed((rs2 << (32'h00000010 & 32'd31))) >>> (32'h00000010 & 32'd31)) * rs1) + 32'h00000080) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: srai mul addi srli
module picojpeg_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (($unsigned($signed(rs1) >>> (32'h00000010 & 32'd31)) * rs2) + 32'h00000080) >> (32'h00000008 & 32'd31);
endmodule

// ersetzt: srli sub
module picojpeg_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 - (rs2 >> (32'h00000008 & 32'd31));
endmodule

// ersetzt: addi addi
module picojpeg_k8 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'hfffffe64) + 32'h00000080;
endmodule

// ersetzt: srli add
module picojpeg_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + (rs2 >> (32'h00000008 & 32'd31));
endmodule

// ersetzt: srli add addi
module picojpeg_k10 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + (rs2 >> (32'h00000008 & 32'd31))) + 32'hffffff4d;
endmodule

// ersetzt: srli add addi
module picojpeg_k11 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + (rs2 >> (32'h00000008 & 32'd31))) + 32'hffffff1d;
endmodule

// ersetzt: srli sub addi
module picojpeg_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 - (rs2 >> (32'h00000008 & 32'd31))) + 32'h0000002c;
endmodule

// ersetzt: slli srai mul addi
module picojpeg_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ($unsigned($signed((rs2 << (32'h00000010 & 32'd31))) >>> (32'h00000010 & 32'd31)) * rs1) + 32'h00000080;
endmodule
