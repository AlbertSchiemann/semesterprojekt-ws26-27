`timescale 1ns/1ns
module befehle_tb;
  integer fehler = 0;
  reg [31:0] huffbench_k1_rs1;
  wire [31:0] huffbench_k1_rd;
  huffbench_k1 u_huffbench_k1 (.rs1(huffbench_k1_rs1), .rd(huffbench_k1_rd));
  reg [31:0] huffbench_k2_rs1;
  wire [31:0] huffbench_k2_rd;
  huffbench_k2 u_huffbench_k2 (.rs1(huffbench_k2_rs1), .rd(huffbench_k2_rd));
  task pruefe; input [31:0] ist, soll;
    if (ist !== soll) begin fehler = fehler + 1; $display("FEHLER %h statt %h bei %0t", ist, soll, $time); end
  endtask
  initial begin
    huffbench_k1_rs1 = 32'h00000000; #1; pruefe(huffbench_k1_rd, 32'h00000002);
    huffbench_k1_rs1 = 32'h00000000; #1; pruefe(huffbench_k1_rd, 32'h00000002);
    huffbench_k1_rs1 = 32'h00000001; #1; pruefe(huffbench_k1_rd, 32'h00000004);
    huffbench_k1_rs1 = 32'h00000001; #1; pruefe(huffbench_k1_rd, 32'h00000004);
    huffbench_k1_rs1 = 32'h00000002; #1; pruefe(huffbench_k1_rd, 32'h00000006);
    huffbench_k1_rs1 = 32'h0000001f; #1; pruefe(huffbench_k1_rd, 32'h00000040);
    huffbench_k1_rs1 = 32'h0000001f; #1; pruefe(huffbench_k1_rd, 32'h00000040);
    huffbench_k1_rs1 = 32'h7fffffff; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'h80000000; #1; pruefe(huffbench_k1_rd, 32'h00000002);
    huffbench_k1_rs1 = 32'h80000000; #1; pruefe(huffbench_k1_rd, 32'h00000002);
    huffbench_k1_rs1 = 32'h80000001; #1; pruefe(huffbench_k1_rd, 32'h00000004);
    huffbench_k1_rs1 = 32'h80000001; #1; pruefe(huffbench_k1_rd, 32'h00000004);
    huffbench_k1_rs1 = 32'hffffffff; #1; pruefe(huffbench_k1_rd, 32'h00000000);
    huffbench_k1_rs1 = 32'hd8f16adf; #1; pruefe(huffbench_k1_rd, 32'hb1e2d5c0);
    huffbench_k1_rs1 = 32'ha6cecc1b; #1; pruefe(huffbench_k1_rd, 32'h4d9d9838);
    huffbench_k1_rs1 = 32'h6ec9d286; #1; pruefe(huffbench_k1_rd, 32'hdd93a50e);
    huffbench_k1_rs1 = 32'h3a902931; #1; pruefe(huffbench_k1_rd, 32'h75205264);
    huffbench_k1_rs1 = 32'h8a9a021e; #1; pruefe(huffbench_k1_rd, 32'h1534043e);
    huffbench_k1_rs1 = 32'h076f3787; #1; pruefe(huffbench_k1_rd, 32'h0ede6f10);
    huffbench_k1_rs1 = 32'h3b1a11df; #1; pruefe(huffbench_k1_rd, 32'h763423c0);
    huffbench_k1_rs1 = 32'hd66b829e; #1; pruefe(huffbench_k1_rd, 32'hacd7053e);
    huffbench_k1_rs1 = 32'hdc2574bd; #1; pruefe(huffbench_k1_rd, 32'hb84ae97c);
    huffbench_k1_rs1 = 32'hefba91fc; #1; pruefe(huffbench_k1_rd, 32'hdf7523fa);
    huffbench_k1_rs1 = 32'h966baea1; #1; pruefe(huffbench_k1_rd, 32'h2cd75d44);
    huffbench_k1_rs1 = 32'h08d6af57; #1; pruefe(huffbench_k1_rd, 32'h11ad5eb0);
    huffbench_k1_rs1 = 32'h8c7e134f; #1; pruefe(huffbench_k1_rd, 32'h18fc26a0);
    huffbench_k2_rs1 = 32'h00000000; #1; pruefe(huffbench_k2_rd, 32'h00000001);
    huffbench_k2_rs1 = 32'h00000000; #1; pruefe(huffbench_k2_rd, 32'h00000001);
    huffbench_k2_rs1 = 32'h00000001; #1; pruefe(huffbench_k2_rd, 32'h00000003);
    huffbench_k2_rs1 = 32'h00000001; #1; pruefe(huffbench_k2_rd, 32'h00000003);
    huffbench_k2_rs1 = 32'h00000002; #1; pruefe(huffbench_k2_rd, 32'h00000005);
    huffbench_k2_rs1 = 32'h0000001f; #1; pruefe(huffbench_k2_rd, 32'h0000003f);
    huffbench_k2_rs1 = 32'h0000001f; #1; pruefe(huffbench_k2_rd, 32'h0000003f);
    huffbench_k2_rs1 = 32'h7fffffff; #1; pruefe(huffbench_k2_rd, 32'hffffffff);
    huffbench_k2_rs1 = 32'h80000000; #1; pruefe(huffbench_k2_rd, 32'h00000001);
    huffbench_k2_rs1 = 32'h80000000; #1; pruefe(huffbench_k2_rd, 32'h00000001);
    huffbench_k2_rs1 = 32'h80000001; #1; pruefe(huffbench_k2_rd, 32'h00000003);
    huffbench_k2_rs1 = 32'h80000001; #1; pruefe(huffbench_k2_rd, 32'h00000003);
    huffbench_k2_rs1 = 32'hffffffff; #1; pruefe(huffbench_k2_rd, 32'hffffffff);
    huffbench_k2_rs1 = 32'hd8f16adf; #1; pruefe(huffbench_k2_rd, 32'hb1e2d5bf);
    huffbench_k2_rs1 = 32'ha6cecc1b; #1; pruefe(huffbench_k2_rd, 32'h4d9d9837);
    huffbench_k2_rs1 = 32'h6ec9d286; #1; pruefe(huffbench_k2_rd, 32'hdd93a50d);
    huffbench_k2_rs1 = 32'h3a902931; #1; pruefe(huffbench_k2_rd, 32'h75205263);
    huffbench_k2_rs1 = 32'h8a9a021e; #1; pruefe(huffbench_k2_rd, 32'h1534043d);
    huffbench_k2_rs1 = 32'h076f3787; #1; pruefe(huffbench_k2_rd, 32'h0ede6f0f);
    huffbench_k2_rs1 = 32'h3b1a11df; #1; pruefe(huffbench_k2_rd, 32'h763423bf);
    huffbench_k2_rs1 = 32'hd66b829e; #1; pruefe(huffbench_k2_rd, 32'hacd7053d);
    huffbench_k2_rs1 = 32'hdc2574bd; #1; pruefe(huffbench_k2_rd, 32'hb84ae97b);
    huffbench_k2_rs1 = 32'hefba91fc; #1; pruefe(huffbench_k2_rd, 32'hdf7523f9);
    huffbench_k2_rs1 = 32'h966baea1; #1; pruefe(huffbench_k2_rd, 32'h2cd75d43);
    huffbench_k2_rs1 = 32'h08d6af57; #1; pruefe(huffbench_k2_rd, 32'h11ad5eaf);
    huffbench_k2_rs1 = 32'h8c7e134f; #1; pruefe(huffbench_k2_rd, 32'h18fc269f);
    $display("ERGEBNIS 52 Tests, %0d Fehler", fehler);
    $finish;
  end
endmodule
