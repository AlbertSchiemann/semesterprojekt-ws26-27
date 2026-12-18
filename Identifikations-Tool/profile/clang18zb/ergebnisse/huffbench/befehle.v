`timescale 1ns/1ns

// ersetzt: and snez
module huffbench_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  assign rd = {31'd0, (rs1 & rs2) != 32'd0};
endmodule
