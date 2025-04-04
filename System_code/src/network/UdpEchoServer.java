package network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;

public class UdpEchoServer {
    //创建一个DatagramSocket 对象，方便操作网卡的基础
    //DatagramSocket：绑定本机端口 → 发送/接收数据报
    private DatagramSocket socket = null;

    public UdpEchoServer(int port) throws SocketException {
        //这么写就是手动指定端口
        socket = new DatagramSocket(port);
        //这么写就是系统自动分配端口
        //socket = new DatagramSocket();
    }
    //通过这个方法启动服务器
    public void start() throws IOException {
        System.out.println("服务器启动！！！");
        //要保证服务器一直在运行
        while (true){
            //1.读取数据并解析
            // DatagramPacket：传输的数据报容器
            DatagramPacket requestPacket = new DatagramPacket(new byte[4096],4096);
            socket.receive(requestPacket);
            //完成receive之后，数据以二进制的形式存储到requestPacket
            //想要把数据显示出来，需要把二进制转换成字符串
            String request = new String(requestPacket.getData(),0, requestPacket.getLength());
            //2.根据请求计算响应
            //由于此处是回显服务器，请求是什么，响应就是什么
            String response  = process(request);
            //3.把响应写回客户端
            //写一个响应对象
            //向对象中构造刚才的数据，再通过send返回
            DatagramPacket responsePacket = new DatagramPacket(response.getBytes(),response.getBytes().length,
                    requestPacket.getSocketAddress());
            socket.send(responsePacket);
            //4.打印一个日志，把这次数据交互的详情打印出来
            System.out.printf("[%s:%d] req = %s,resp=%s\n", requestPacket.getAddress().toString(),
                    requestPacket.getPort(),request,response);
        }
    }
    private String process(String requset) {
        return requset;
    }

    public static void main(String[] args) throws IOException {
        UdpEchoServer server = new UdpEchoServer( 9090);
        server.start();

    }
}
