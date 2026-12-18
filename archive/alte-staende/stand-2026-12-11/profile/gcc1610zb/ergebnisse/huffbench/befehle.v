`timescale 1ns/1ns

// ersetzt: addi slli
module huffbench_k1 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 + 32'h00000001) << (32'h00000001 & 32'd31);
endmodule

// ersetzt: slli addi
module huffbench_k2 (
  input  [31:0] rs1,
  output [31:0] rd
);
  assign rd = (rs1 << (32'h00000001 & 32'd31)) + 32'h00000001;
endmodule
