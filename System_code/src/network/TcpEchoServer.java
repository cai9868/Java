package network;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TcpEchoServer {
    private ServerSocket serverSocket = null;

    public TcpEchoServer(int port) throws IOException {
        serverSocket = new ServerSocket(port);
    }
    public void start() throws IOException {
        System.out.println("服务器启动！！！");
        //创建线程池
        ExecutorService service = Executors.newCachedThreadPool();
        while(true){
            //通过accept方法，把内核中已经建立好的链接拿到应用程序中
            Socket ClientSocket = serverSocket.accept();
            //如果频繁启动客户端，也会崩溃
//            Thread t = new Thread(()->{
//                try {
//                    processConnection(ClientSocket);
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
//            });
//            t.start();
            //更好的方法使用线程池
            service.submit(new Runnable() {
                @Override
                public void run() {
                    try {
                        processConnection(ClientSocket);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });

        }
    }

    //通过这个方法来处理当前的连接
    private void processConnection(Socket clientSocket) throws IOException {
        //进入方法，先打印一个日志，表示当前有客户端连接上了
        System.out.printf("[%s:%d] 客户端上线！！！\n",clientSocket.getInetAddress(),clientSocket.getPort());
        try(InputStream inputStream = clientSocket.getInputStream();
                OutputStream outputStream = clientSocket.getOutputStream()){
            while(true)
            {
                Scanner scanner = new Scanner(inputStream);
                if(!scanner.hasNext()){
                    System.out.printf("[%s:%d] 客户端下线！！！\n",clientSocket.getInetAddress(),clientSocket.getPort());
                    break;
                }
                //1.读取请求并解析
                String request = scanner.next();
                //2.根据请求，计算响应
                String response = process(request);
                //3.把响应写回客户端
                //  使用PrintWriter把 OutputStream包裹一下，来写入字符串
                PrintWriter printWriter = new PrintWriter(outputStream);
                //此处的printf不是打印到控制台了，而是写入到了对应的流对象中了，也就是clientSocket里面了
                //自然这个数据也就通过网络发送出去了
                printWriter.println(response);
                //刷新缓冲区
                printWriter.flush();

                //打印一下请求交互的内容
                System.out.printf("[%s:%d] req=%s resp=%s\n",clientSocket.getInetAddress(),clientSocket.getPort(),
                        request,response);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            clientSocket.close();
        }
    }

    private String process(String request) {
        return request;
    }

    public static void main(String[] args) throws IOException {
        TcpEchoServer server = new TcpEchoServer(9090);
        server.start();
    }
}
