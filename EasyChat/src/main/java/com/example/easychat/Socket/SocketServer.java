package com.example.easychat.Socket;

import com.example.easychat.EasyChatApplication;
import org.apache.catalina.Server;

import javax.xml.ws.Service;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.SocketHandler;

public class SocketServer {
    public static void main(String[] args) {
        ServerSocket server = null;
        try {
            server = new ServerSocket(1024);
            System.out.println("服务已启动，等待服务器连接");
            Socket socket = server.accept();
            String ip = socket.getInetAddress().getHostAddress();
            System.out.println("有客户端链接ip:"+ip+",端口:"+socket.getPort());
            new Thread(()-> {
                    while (true) {
                        InputStream inputStream = null; // 获取字节输入流
                        try {
                            inputStream = socket.getInputStream();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        InputStreamReader inputStreamReader = new InputStreamReader(inputStream); // 转换成字符流
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader); // 缓冲读取
                        String readData = null; // 读取一行数据
                        try {
                            readData = bufferedReader.readLine();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println("收到客户端消息："+readData);
                    }
            }).start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
