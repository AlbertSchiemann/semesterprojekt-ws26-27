`timescale 1ns/1ns

// ersetzt: not andi bext
module qrduino_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 >> (((~rs2) & 32'h00000007) & 32'd31)) & 32'd1;
endmodule

// ersetzt: not andi
module qrduino_k2 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (~rs1) & 32'h00000007;
endmodule

// ersetzt: zext.b srli add
module qrduino_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 & 32'h000000ff) >> (32'h00000003 & 32'd31)) + rs1;
endmodule

// ersetzt: srli add   k = 1, 3
module qrduino_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 >> (kk & 32'd31));
endmodule

// ersetzt: addi zext.b
module qrduino_k5 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000001) & 32'h000000ff;
endmodule

// ersetzt: addi ori
module qrduino_k6 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'hffffffff) | 32'h00000001;
endmodule
