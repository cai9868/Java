package com.example.easychat.Socket;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class SocketClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1",1024);
            OutputStream outputStream = socket.getOutputStream();  // 获取字节输出流
            PrintWriter printWriter = new PrintWriter(outputStream); // 包装成字符流

            System.out.println("请输入内容");
            new Thread(() -> {
                while (true) {
                    Scanner scanner = new Scanner(System.in);  // 读取控制台输入
                    String input = scanner.nextLine();         // 等待用户输入一行
                    printWriter.println(input);                // 发送给服务器
                    printWriter.flush();                       // 强制刷新缓冲区
                }
            }).start();

            InputStream inputStream = socket.getInputStream();
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream); // 转换成字符流
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader); // 缓冲读取
            new Thread(() -> {
                while (true) {
                    try {
                        String readData = bufferedReader.readLine();
                        System.out.println("收到服务端消息: "+readData);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }).start();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
