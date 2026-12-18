`timescale 1ns/1ns

// ersetzt: slli srai mul
module edn_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 * $unsigned($signed((rs1 << (32'h00000010 & 32'd31))) >>> (32'h00000010 & 32'd31));
endmodule

// ersetzt: srai mul
module edn_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = rs2 * $unsigned($signed(rs1) >>> (32'h00000010 & 32'd31));
endmodule

// ersetzt: slli srai
module edn_k3 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = $unsigned($signed((rs1 << (32'h00000010 & 32'd31))) >>> (32'h00000010 & 32'd31));
endmodule

// ersetzt: slli srli
module edn_k4 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000010 & 32'd31)) >> (32'h00000010 & 32'd31);
endmodule

// ersetzt: slli add srli add
module edn_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ((rs2 + (rs2 << (32'h00000001 & 32'd31))) >> (32'h0000000f & 32'd31)) + rs1;
endmodule

// ersetzt: srai mul srli
module edn_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = ($unsigned($signed(rs1) >>> (32'h00000010 & 32'd31)) * rs2) >> (32'h00000010 & 32'd31);
endmodule
