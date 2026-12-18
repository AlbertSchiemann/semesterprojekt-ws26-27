`timescale 1ns/1ns

// ersetzt: slli add   k = 2, 3
module huffbench_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 + (rs2 << (kk & 32'd31));
endmodule

// ersetzt: addi slli
module huffbench_k2 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000001) << (32'h00000001 & 32'd31);
endmodule

// ersetzt: slli addi
module huffbench_k3 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000001 & 32'd31)) + 32'h00000001;
endmodule
