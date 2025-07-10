package com.example.easychat.Socket;

import com.example.easychat.EasyChatApplication;
import org.apache.catalina.Server;

import javax.xml.ws.Service;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.SocketHandler;

public class SocketServer {
    public static void main(String[] args) {
        ServerSocket server = null;
        Map<String, Socket> Client_map = new HashMap<>();
        try {
            server = new ServerSocket(1024);
            System.out.println("服务已启动，等待服务器连接");
            while (true) {
                Socket socket = server.accept();
                String ip = socket.getInetAddress().getHostAddress();
                System.out.println("有客户端链接ip:"+ip+",端口:"+socket.getPort());
                String clientkey = ip + socket.getPort();
                Client_map.put(clientkey, socket);
                new Thread(()-> {
                    while (true) {
                        try {
                            InputStream inputStream = socket.getInputStream();
                            InputStreamReader inputStreamReader = new InputStreamReader(inputStream); // 转换成字符流
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader); // 缓冲读取
                            String readData = bufferedReader.readLine();
                            System.out.println("收到客户端消息："+readData);

                            Client_map.forEach((k,v)->{
                                try {
                                    OutputStream outputStream = v.getOutputStream();
                                    PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(outputStream));
                                    printWriter.println(socket.getPort()+":"+readData);
                                    printWriter.flush();
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            });

                        } catch (IOException e) {
                            throw new RuntimeException(e);

                        }
                    }
                }).start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
