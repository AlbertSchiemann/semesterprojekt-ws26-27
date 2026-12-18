`timescale 1ns/1ns
module befehle_tb;
  integer fehler = 0;
  reg [31:0] depthconv_k1_rs1;
  reg [31:0] depthconv_k1_rs2;
  wire [31:0] depthconv_k1_rd;
  depthconv_k1 u_depthconv_k1 (.rs1(depthconv_k1_rs1), .rs2(depthconv_k1_rs2), .rd(depthconv_k1_rd));
  task pruefe; input [31:0] ist, soll;
    if (ist !== soll) begin fehler = fehler + 1; $display("FEHLER %h statt %h bei %0t", ist, soll, $time); end
  endtask
  initial begin
    depthconv_k1_rs1 = 32'h00000000; depthconv_k1_rs2 = 32'h00000000; #1; pruefe(depthconv_k1_rd, 32'h00000000);
    depthconv_k1_rs1 = 32'h00000000; depthconv_k1_rs2 = 32'h80000000; #1; pruefe(depthconv_k1_rd, 32'h00000000);
    depthconv_k1_rs1 = 32'h00000001; depthconv_k1_rs2 = 32'h00000002; #1; pruefe(depthconv_k1_rd, 32'h00000082);
    depthconv_k1_rs1 = 32'h00000001; depthconv_k1_rs2 = 32'hffffffff; #1; pruefe(depthconv_k1_rd, 32'h0000007f);
    depthconv_k1_rs1 = 32'h00000002; depthconv_k1_rs2 = 32'h7fffffff; #1; pruefe(depthconv_k1_rd, 32'h000000fe);
    depthconv_k1_rs1 = 32'h0000001f; depthconv_k1_rs2 = 32'h00000001; #1; pruefe(depthconv_k1_rd, 32'h00000f9f);
    depthconv_k1_rs1 = 32'h0000001f; depthconv_k1_rs2 = 32'h80000001; #1; pruefe(depthconv_k1_rd, 32'h80000f9f);
    depthconv_k1_rs1 = 32'h7fffffff; depthconv_k1_rs2 = 32'h0000001f; #1; pruefe(depthconv_k1_rd, 32'h7fffff61);
    depthconv_k1_rs1 = 32'h80000000; depthconv_k1_rs2 = 32'h00000000; #1; pruefe(depthconv_k1_rd, 32'h00000000);
    depthconv_k1_rs1 = 32'h80000000; depthconv_k1_rs2 = 32'h80000000; #1; pruefe(depthconv_k1_rd, 32'h00000000);
    depthconv_k1_rs1 = 32'h80000001; depthconv_k1_rs2 = 32'h00000002; #1; pruefe(depthconv_k1_rd, 32'h00000082);
    depthconv_k1_rs1 = 32'h80000001; depthconv_k1_rs2 = 32'hffffffff; #1; pruefe(depthconv_k1_rd, 32'h8000007f);
    depthconv_k1_rs1 = 32'hffffffff; depthconv_k1_rs2 = 32'h7fffffff; #1; pruefe(depthconv_k1_rd, 32'h7fffff81);
    depthconv_k1_rs1 = 32'hd8f16adf; depthconv_k1_rs2 = 32'hcd613e30; #1; pruefe(depthconv_k1_rd, 32'haf5a7b50);
    depthconv_k1_rs1 = 32'ha6cecc1b; depthconv_k1_rs2 = 32'h612e7696; #1; pruefe(depthconv_k1_rd, 32'h5e801752);
    depthconv_k1_rs1 = 32'h6ec9d286; depthconv_k1_rs2 = 32'h9b810e76; #1; pruefe(depthconv_k1_rd, 32'hb6f9a0c4);
    depthconv_k1_rs1 = 32'h3a902931; depthconv_k1_rs2 = 32'h9755d4c1; #1; pruefe(depthconv_k1_rd, 32'h65253a71);
    depthconv_k1_rs1 = 32'h8a9a021e; depthconv_k1_rs2 = 32'h025b413f; #1; pruefe(depthconv_k1_rd, 32'h801b3262);
    depthconv_k1_rs1 = 32'h076f3787; depthconv_k1_rs2 = 32'h8712b8bc; #1; pruefe(depthconv_k1_rd, 32'h35af92a4);
    depthconv_k1_rs1 = 32'h3b1a11df; depthconv_k1_rs2 = 32'had45f23d; #1; pruefe(depthconv_k1_rd, 32'hcb3effa3);
    depthconv_k1_rs1 = 32'hd66b829e; depthconv_k1_rs2 = 32'hea90a8f0; #1; pruefe(depthconv_k1_rd, 32'had237320);
    depthconv_k1_rs1 = 32'hdc2574bd; depthconv_k1_rs2 = 32'h4be03db0; #1; pruefe(depthconv_k1_rd, 32'hddaba970);
    depthconv_k1_rs1 = 32'hefba91fc; depthconv_k1_rs2 = 32'hf79b17ae; #1; pruefe(depthconv_k1_rd, 32'h18c9db48);
    depthconv_k1_rs1 = 32'h966baea1; depthconv_k1_rs2 = 32'hf9341c68; #1; pruefe(depthconv_k1_rd, 32'h2a63dde8);
    depthconv_k1_rs1 = 32'h08d6af57; depthconv_k1_rs2 = 32'h7af027bc; #1; pruefe(depthconv_k1_rd, 32'h7546b064);
    depthconv_k1_rs1 = 32'h8c7e134f; depthconv_k1_rs2 = 32'he1fab9d7; #1; pruefe(depthconv_k1_rd, 32'ha305f5d9);
    $display("ERGEBNIS 26 Tests, %0d Fehler", fehler);
    $finish;
  end
endmodule
