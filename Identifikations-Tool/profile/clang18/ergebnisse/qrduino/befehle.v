`timescale 1ns/1ns

// ersetzt: not andi srl andi
module qrduino_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 >> (((~rs2) & 32'h00000007) & 32'd31)) & 32'h00000001;
endmodule

// ersetzt: not andi sll
module qrduino_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 << (((~rs2) & 32'h00000007) & 32'd31);
endmodule

// ersetzt: srli add   k = 1, 3, 27
module qrduino_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 >> (kk & 32'd31));
endmodule

// ersetzt: not andi
module qrduino_k4 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (~rs1) & 32'h00000007;
endmodule

// ersetzt: andi srl andi
module qrduino_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 >> ((rs2 & 32'h00000007) & 32'd31)) & 32'h00000001;
endmodule

// ersetzt: not andi srl
module qrduino_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 >> (((~rs2) & 32'h00000007) & 32'd31);
endmodule

// ersetzt: srl andi
module qrduino_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs1 >> (rs2 & 32'd31)) & 32'h00000001;
endmodule

// ersetzt: zext.b add
module qrduino_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + (rs2 & 32'h000000ff);
endmodule

// ersetzt: slli srli add
module qrduino_k10 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 + ((rs2 << (32'h00000018 & 32'd31)) >> (32'h0000001b & 32'd31));
endmodule

// ersetzt: snez addi ori
module qrduino_k9 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = ({31'd0, rs1 != 32'd0} + 32'hffffffff) | 32'h00000001;
endmodule

// ersetzt: andi sll
module qrduino_k11 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 << ((rs2 & 32'h00000007) & 32'd31);
endmodule

// ersetzt: addi and   k = -2, -1
module qrduino_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [1:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{30{k[1]}}, k};
  assign rd = (kk + rs1) & rs2;
endmodule

// ersetzt: andi srl
module qrduino_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs1 >> ((rs2 & 32'h00000007) & 32'd31);
endmodule
