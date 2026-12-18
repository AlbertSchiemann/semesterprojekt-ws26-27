`timescale 1ns/1ns

// ersetzt: sub snez neg ori
module slre_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (32'd0 - {31'd0, (rs1 - rs2) != 32'd0}) | 32'h00000001;
endmodule

// ersetzt: addi add
module slre_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000001) + rs2;
endmodule

// ersetzt: snez neg ori
module slre_k3 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (32'd0 - {31'd0, rs1 != 32'd0}) | 32'h00000001;
endmodule

// ersetzt: sub snez neg
module slre_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = 32'd0 - {31'd0, (rs1 - rs2) != 32'd0};
endmodule

// ersetzt: not srli
module slre_k9 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (~rs1) >> (32'h0000001f & 32'd31);
endmodule

// ersetzt: sgtz and
module slre_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = {31'd0, $signed(rs1) > 32'sd0} & rs2;
endmodule
