`timescale 1ns/1ns

// ersetzt: slli add srai add
module edn_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed(((rs2 << (32'h00000001 & 32'd31)) + rs2)) >>> (32'h0000000f & 32'd31)) + rs1;
endmodule

// ersetzt: srai add   k = 15, 16
module edn_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + $unsigned($signed(rs2) >>> (kk & 32'd31));
endmodule

// ersetzt: add slli srai
module edn_k5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed(((rs1 + rs2) << (32'h00000010 & 32'd31))) >>> (32'h00000010 & 32'd31));
endmodule

// ersetzt: slli srai mul
module edn_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = $unsigned($signed((rs1 << (32'h00000010 & 32'd31))) >>> (32'h00000010 & 32'd31)) * rs2;
endmodule
