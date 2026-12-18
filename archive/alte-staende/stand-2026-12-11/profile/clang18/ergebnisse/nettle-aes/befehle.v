`timescale 1ns/1ns

// ersetzt: srli andi add   k = 6, 14
module nettle_aes_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = (32'h000003fc & (rs1 >> (kk & 32'd31))) + rs2;
endmodule

// ersetzt: slli add   k = 2, 4
module nettle_aes_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 << (kk & 32'd31));
endmodule

// ersetzt: andi add
module nettle_aes_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = (rs2 & 32'h000003fc) + rs1;
endmodule

// ersetzt: zext.b slli add
module nettle_aes_k4 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs1 & 32'h000000ff) << (32'h00000002 & 32'd31)) + rs2;
endmodule

// ersetzt: srli slli add
module nettle_aes_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 >> (32'h00000018 & 32'd31)) << (32'h00000002 & 32'd31)) + rs1;
endmodule

// ersetzt: srli andi   k = 6, 14
module nettle_aes_k6 (
  input  [31:0] rs1,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = 32'h000003fc & (rs1 >> (kk & 32'd31));
endmodule

// ersetzt: zext.b slli
module nettle_aes_k7 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 & 32'h000000ff) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: srli slli
module nettle_aes_k8 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 >> (32'h00000018 & 32'd31)) << (32'h00000002 & 32'd31);
endmodule

// ersetzt: slli or   k = 8, 16, 24
module nettle_aes_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 | (rs2 << (kk & 32'd31));
endmodule

// ersetzt: slli srli add   k = 8, 16
module nettle_aes_k10 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + ((rs2 << (kk & 32'd31)) >> (32'h00000018 & 32'd31));
endmodule
