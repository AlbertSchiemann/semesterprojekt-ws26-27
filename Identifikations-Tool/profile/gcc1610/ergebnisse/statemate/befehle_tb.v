`timescale 1ns/1ns
module befehle_tb;
  integer fehler = 0;
  reg [31:0] statemate_k1_rs1;
  wire [31:0] statemate_k1_rd;
  statemate_k1 u_statemate_k1 (.rs1(statemate_k1_rs1), .rd(statemate_k1_rd));
  task pruefe; input [31:0] ist, soll;
    if (ist !== soll) begin fehler = fehler + 1; $display("FEHLER %h statt %h bei %0t", ist, soll, $time); end
  endtask
  initial begin
    statemate_k1_rs1 = 32'h00000000; #1; pruefe(statemate_k1_rd, 32'h00000080);
    statemate_k1_rs1 = 32'h00000000; #1; pruefe(statemate_k1_rd, 32'h00000080);
    statemate_k1_rs1 = 32'h00000001; #1; pruefe(statemate_k1_rd, 32'h0000007f);
    statemate_k1_rs1 = 32'h00000001; #1; pruefe(statemate_k1_rd, 32'h0000007f);
    statemate_k1_rs1 = 32'h00000002; #1; pruefe(statemate_k1_rd, 32'h0000007e);
    statemate_k1_rs1 = 32'h0000001f; #1; pruefe(statemate_k1_rd, 32'h00000061);
    statemate_k1_rs1 = 32'h0000001f; #1; pruefe(statemate_k1_rd, 32'h00000061);
    statemate_k1_rs1 = 32'h7fffffff; #1; pruefe(statemate_k1_rd, 32'h80000081);
    statemate_k1_rs1 = 32'h80000000; #1; pruefe(statemate_k1_rd, 32'h80000080);
    statemate_k1_rs1 = 32'h80000000; #1; pruefe(statemate_k1_rd, 32'h80000080);
    statemate_k1_rs1 = 32'h80000001; #1; pruefe(statemate_k1_rd, 32'h8000007f);
    statemate_k1_rs1 = 32'h80000001; #1; pruefe(statemate_k1_rd, 32'h8000007f);
    statemate_k1_rs1 = 32'hffffffff; #1; pruefe(statemate_k1_rd, 32'h00000081);
    statemate_k1_rs1 = 32'hd8f16adf; #1; pruefe(statemate_k1_rd, 32'h270e95a1);
    statemate_k1_rs1 = 32'ha6cecc1b; #1; pruefe(statemate_k1_rd, 32'h59313465);
    statemate_k1_rs1 = 32'h6ec9d286; #1; pruefe(statemate_k1_rd, 32'h91362dfa);
    statemate_k1_rs1 = 32'h3a902931; #1; pruefe(statemate_k1_rd, 32'hc56fd74f);
    statemate_k1_rs1 = 32'h8a9a021e; #1; pruefe(statemate_k1_rd, 32'h7565fe62);
    statemate_k1_rs1 = 32'h076f3787; #1; pruefe(statemate_k1_rd, 32'hf890c8f9);
    statemate_k1_rs1 = 32'h3b1a11df; #1; pruefe(statemate_k1_rd, 32'hc4e5eea1);
    statemate_k1_rs1 = 32'hd66b829e; #1; pruefe(statemate_k1_rd, 32'h29947de2);
    statemate_k1_rs1 = 32'hdc2574bd; #1; pruefe(statemate_k1_rd, 32'h23da8bc3);
    statemate_k1_rs1 = 32'hefba91fc; #1; pruefe(statemate_k1_rd, 32'h10456e84);
    statemate_k1_rs1 = 32'h966baea1; #1; pruefe(statemate_k1_rd, 32'h699451df);
    statemate_k1_rs1 = 32'h08d6af57; #1; pruefe(statemate_k1_rd, 32'hf7295129);
    statemate_k1_rs1 = 32'h8c7e134f; #1; pruefe(statemate_k1_rd, 32'h7381ed31);
    $display("ERGEBNIS 26 Tests, %0d Fehler", fehler);
    $finish;
  end
endmodule
