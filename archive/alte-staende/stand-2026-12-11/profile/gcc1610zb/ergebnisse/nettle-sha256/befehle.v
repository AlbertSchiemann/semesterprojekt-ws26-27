`timescale 1ns/1ns

// ersetzt: rori xor   k = 2, 6, 7, 11, 13, 17, 18, 19, 22, 25
module nettle_sha256_k1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = f_ror(rs1, kk) ^ rs2;
endmodule

// ersetzt: rori rori xor rori xor add
module nettle_sha256_f1 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = ((f_ror(rs1, 32'h00000006) ^ f_ror(rs1, 32'h0000000b)) ^ f_ror(rs1, 32'h00000019)) + rs2;
endmodule

// ersetzt: rori rori xor rori xor add
module nettle_sha256_f2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = rs2 + ((f_ror(rs1, 32'h00000002) ^ f_ror(rs1, 32'h0000000d)) ^ f_ror(rs1, 32'h00000016));
endmodule

// ersetzt: rori rori xor rori xor add
module nettle_sha256_k2 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = ((f_ror(rs1, 32'h00000006) ^ f_ror(rs1, 32'h0000000b)) ^ f_ror(rs1, 32'h00000019)) + rs2;
endmodule

// ersetzt: rori rori xor rori xor add
module nettle_sha256_k3 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = rs2 + ((f_ror(rs1, 32'h00000002) ^ f_ror(rs1, 32'h0000000d)) ^ f_ror(rs1, 32'h00000016));
endmodule

// ersetzt: rori rori xor rori xor
module nettle_sha256_k4 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000002) ^ f_ror(rs1, 32'h0000000d)) ^ f_ror(rs1, 32'h00000016);
endmodule

// ersetzt: rori rori xor rori xor
module nettle_sha256_k5 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000006) ^ f_ror(rs1, 32'h0000000b)) ^ f_ror(rs1, 32'h00000019);
endmodule

// ersetzt: rori rori xor srli xor add
module nettle_sha256_f5 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = rs2 + ((f_ror(rs1, 32'h00000011) ^ f_ror(rs1, 32'h00000013)) ^ (rs1 >> (32'h0000000a & 32'd31)));
endmodule

// ersetzt: rori rori xor srli xor add
module nettle_sha256_k6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = rs2 + ((f_ror(rs1, 32'h00000011) ^ f_ror(rs1, 32'h00000013)) ^ (rs1 >> (32'h0000000a & 32'd31)));
endmodule

// ersetzt: rori rori xor srli xor add
module nettle_sha256_f6 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = ((f_ror(rs1, 32'h00000007) ^ f_ror(rs1, 32'h00000012)) ^ (rs1 >> (32'h00000003 & 32'd31))) + rs2;
endmodule

// ersetzt: rori rori xor srli xor add
module nettle_sha256_k7 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = ((f_ror(rs1, 32'h00000007) ^ f_ror(rs1, 32'h00000012)) ^ (rs1 >> (32'h00000003 & 32'd31))) + rs2;
endmodule

// ersetzt: rori rori xor xor
module nettle_sha256_k10 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000006) ^ f_ror(rs1, 32'h0000000b)) ^ rs2;
endmodule

// ersetzt: rori xor rori xor
module nettle_sha256_k11 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000006) ^ rs2) ^ f_ror(rs1, 32'h00000019);
endmodule

// ersetzt: rori xor rori xor
module nettle_sha256_k12 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (rs2 ^ f_ror(rs1, 32'h0000000b)) ^ f_ror(rs1, 32'h00000019);
endmodule

// ersetzt: rori xor rori xor
module nettle_sha256_k13 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (rs2 ^ f_ror(rs1, 32'h0000000d)) ^ f_ror(rs1, 32'h00000016);
endmodule

// ersetzt: rori rori xor xor
module nettle_sha256_k8 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000002) ^ f_ror(rs1, 32'h0000000d)) ^ rs2;
endmodule

// ersetzt: rori xor rori xor
module nettle_sha256_k9 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000002) ^ rs2) ^ f_ror(rs1, 32'h00000016);
endmodule

// ersetzt: rori rori xor srli xor
module nettle_sha256_k14 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000011) ^ f_ror(rs1, 32'h00000013)) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: rori rori xor srli xor
module nettle_sha256_k15 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000007) ^ f_ror(rs1, 32'h00000012)) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: rori xor srli xor
module nettle_sha256_k16 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (rs2 ^ f_ror(rs1, 32'h00000012)) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: rori xor srli xor
module nettle_sha256_k17 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (rs2 ^ f_ror(rs1, 32'h00000013)) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: rori rori xor xor
module nettle_sha256_k18 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000011) ^ f_ror(rs1, 32'h00000013)) ^ rs2;
endmodule

// ersetzt: rori xor srli xor
module nettle_sha256_k19 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000011) ^ rs2) ^ (rs1 >> (32'h0000000a & 32'd31));
endmodule

// ersetzt: rori rori xor
module nettle_sha256_k20 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = f_ror(rs1, 32'h00000002) ^ f_ror(rs1, 32'h0000000d);
endmodule

// ersetzt: rori rori xor
module nettle_sha256_k21 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = f_ror(rs1, 32'h00000006) ^ f_ror(rs1, 32'h0000000b);
endmodule

// ersetzt: rori rori xor xor
module nettle_sha256_k22 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000007) ^ f_ror(rs1, 32'h00000012)) ^ rs2;
endmodule

// ersetzt: rori xor srli xor
module nettle_sha256_k23 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = (f_ror(rs1, 32'h00000007) ^ rs2) ^ (rs1 >> (32'h00000003 & 32'd31));
endmodule

// ersetzt: srli xor   k = 3, 10
module nettle_sha256_k24 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 ^ (rs2 >> (kk & 32'd31));
endmodule

// ersetzt: rori rori xor
module nettle_sha256_k25 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = f_ror(rs1, 32'h00000011) ^ f_ror(rs1, 32'h00000013);
endmodule

// ersetzt: rori rori xor
module nettle_sha256_k26 (
  input  [31:0] rs1,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = f_ror(rs1, 32'h00000007) ^ f_ror(rs1, 32'h00000012);
endmodule

// ersetzt: slli or   k = 8, 16, 24
module nettle_sha256_k27 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  input  [4:0]  k,
  output [31:0] rd
);
  wire [31:0] kk = {{27{1'b0}}, k};
  assign rd = rs1 | (rs2 << (kk & 32'd31));
endmodule

// ersetzt: slli or rev8
module nettle_sha256_k28 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_rev8; input [31:0] a; f_rev8 = {a[7:0], a[15:8], a[23:16], a[31:24]}; endfunction
  assign rd = f_rev8(((rs2 << (32'h00000018 & 32'd31)) | rs1));
endmodule

// ersetzt: rori rori xor srli rori xor rori xor srli xor add
module nettle_sha256_k29 (
  input  [31:0] rs1,
  input  [31:0] rs2,
  output [31:0] rd
);
  function [31:0] f_ror; input [31:0] a, b; f_ror = (a >> b[4:0]) | (a << (6'd32 - {1'b0, b[4:0]})); endfunction
  assign rd = ((f_ror(rs1, 32'h00000007) ^ f_ror(rs1, 32'h00000012)) ^ (rs1 >> (32'h00000003 & 32'd31))) + ((f_ror(rs2, 32'h00000011) ^ f_ror(rs2, 32'h00000013)) ^ (rs2 >> (32'h0000000a & 32'd31)));
endmodule
