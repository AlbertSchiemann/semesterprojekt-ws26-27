`timescale 1ns/1ns
module befehle_tb;
  integer fehler = 0;
  reg [31:0] huffbench_k1_rs1;
  reg [31:0] huffbench_k1_rs2;
  wire [31:0] huffbench_k1_rd;
  huffbench_k1 u_huffbench_k1 (.rs1(huffbench_k1_rs1), .rs2(huffbench_k1_rs2), .rd(huffbench_k1_rd));
  task pruefe; input [31:0] ist, soll;
    if (ist !== soll) begin fehler = fehler + 1; $display("FEHLER %h statt %h bei %0t", ist, soll, $time); end
  endtask
  initial begin
    huffbench_k1_rs1 = 32'h00000000; huffbench_k1_rs2 = 32'h00000000; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'h00000000; huffbench_k1_rs2 = 32'h80000000; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'h00000001; huffbench_k1_rs2 = 32'h00000002; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'h00000001; huffbench_k1_rs2 = 32'hffffffff; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h00000002; huffbench_k1_rs2 = 32'h7fffffff; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h0000001f; huffbench_k1_rs2 = 32'h00000001; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h0000001f; huffbench_k1_rs2 = 32'h80000001; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h7fffffff; huffbench_k1_rs2 = 32'h0000001f; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h80000000; huffbench_k1_rs2 = 32'h00000000; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'h80000000; huffbench_k1_rs2 = 32'h80000000; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h80000001; huffbench_k1_rs2 = 32'h00000002; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'h80000001; huffbench_k1_rs2 = 32'hffffffff; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'hffffffff; huffbench_k1_rs2 = 32'h7fffffff; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'hd8f16adf; huffbench_k1_rs2 = 32'hcd613e30; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'ha6cecc1b; huffbench_k1_rs2 = 32'h612e7696; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h6ec9d286; huffbench_k1_rs2 = 32'h9b810e76; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h3a902931; huffbench_k1_rs2 = 32'h9755d4c1; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h8a9a021e; huffbench_k1_rs2 = 32'h025b413f; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h076f3787; huffbench_k1_rs2 = 32'h8712b8bc; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h3b1a11df; huffbench_k1_rs2 = 32'had45f23d; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'hd66b829e; huffbench_k1_rs2 = 32'hea90a8f0; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'hdc2574bd; huffbench_k1_rs2 = 32'h4be03db0; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'hefba91fc; huffbench_k1_rs2 = 32'hf79b17ae; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h966baea1; huffbench_k1_rs2 = 32'hf9341c68; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h08d6af57; huffbench_k1_rs2 = 32'h7af027bc; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    huffbench_k1_rs1 = 32'h8c7e134f; huffbench_k1_rs2 = 32'he1fab9d7; #1; pruefe(huffbench_k1_rd, 32'h00000001);
    $display("ERGEBNIS 26 Tests, %0d Fehler", fehler);
    $finish;
  end
endmodule
