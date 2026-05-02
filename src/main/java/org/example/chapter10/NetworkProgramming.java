package org.example.chapter10;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * 第2.10章 网络编程
 * 
 * 本章学习目标：
 * 1. 理解网络编程的基本概念
 * 2. 掌握InetAddress类的使用
 * 3. 掌握Socket编程（TCP）
 * 4. 掌握UDP编程
 * 5. 了解URL和URLConnection
 * 6. 掌握简单的客户端-服务器通信
 */

public class NetworkProgramming {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.10章 网络编程 ==========");
        
        // ==================== 1. 网络编程基础 ====================
        System.out.println("\n【1. 网络编程基础】");
        System.out.println("   网络编程：实现不同设备间的数据通信");
        System.out.println("   ");
        System.out.println("   重要概念：");
        System.out.println("   - IP地址：标识网络中的设备");
        System.out.println("   - 端口号：标识设备上的应用程序（0-65535）");
        System.out.println("   - 协议：通信规则（TCP、UDP等）");
        System.out.println("   ");
        System.out.println("   TCP vs UDP：");
        System.out.println("   TCP：面向连接、可靠、速度慢、大数据量");
        System.out.println("   UDP：无连接、不可靠、速度快、小数据量");
        
        // ==================== 2. InetAddress类 ====================
        System.out.println("\n【2. InetAddress类 - IP地址封装】");
        
        try {
            // 获取本机InetAddress
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("   本机名：" + localHost.getHostName());
            System.out.println("   本机IP：" + localHost.getHostAddress());
            
            // 根据域名获取IP
            InetAddress baidu = InetAddress.getByName("www.baidu.com");
            System.out.println("\n   百度域名：" + baidu.getHostName());
            System.out.println("   百度IP：" + baidu.getHostAddress());
            
            // 获取所有IP地址
            InetAddress[] allAddresses = InetAddress.getAllByName("www.google.com");
            System.out.println("\n   Google所有IP：");
            for (InetAddress addr : allAddresses) {
                System.out.println("   - " + addr.getHostAddress());
            }
            
        } catch (UnknownHostException e) {
            System.out.println("   无法解析主机：" + e.getMessage());
        }
        
        // ==================== 3. TCP编程 ====================
        System.out.println("\n【3. TCP编程（Socket）】");
        System.out.println("   TCP特点：三次握手建立连接，可靠传输");
        System.out.println("   ");
        System.out.println("   Socket：客户端套接字");
        System.out.println("   ServerSocket：服务器端套接字");
        System.out.println("   ");
        System.out.println("   通信步骤：");
        System.out.println("   服务器端：创建ServerSocket → 监听accept → 获取输入输出流 → 通信 → 关闭");
        System.out.println("   客户端：创建Socket → 指定服务器IP和端口 → 获取输入输出流 → 通信 → 关闭");
        
        // 演示TCP服务器（简化版，实际应在新线程中运行）
        System.out.println("\n   (1) TCP服务器示例（伪代码）：");
        System.out.println("   ServerSocket server = new ServerSocket(8888);");
        System.out.println("   Socket socket = server.accept();  // 阻塞等待客户端连接");
        System.out.println("   InputStream in = socket.getInputStream();");
        System.out.println("   OutputStream out = socket.getOutputStream();");
        System.out.println("   // 通信...");
        System.out.println("   socket.close();");
        System.out.println("   server.close();");
        
        System.out.println("\n   (2) TCP客户端示例（伪代码）：");
        System.out.println("   Socket socket = new Socket(\"localhost\", 8888);");
        System.out.println("   InputStream in = socket.getInputStream();");
        System.out.println("   OutputStream out = socket.getOutputStream();");
        System.out.println("   // 通信...");
        System.out.println("   socket.close();");
        
        // 实际运行一个简单服务器和客户端
        startSimpleTCPServer();
        
        // 等待服务器启动
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        startSimpleTCPClient();
        
        // 等待客户端完成
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ==================== 4. UDP编程 ====================
        System.out.println("\n【4. UDP编程（DatagramSocket）】");
        System.out.println("   UDP特点：无连接、不可靠、速度快");
        System.out.println("   ");
        System.out.println("   DatagramSocket：UDP套接字");
        System.out.println("   DatagramPacket：UDP数据包");
        
        System.out.println("\n   (1) UDP发送端示例（伪代码）：");
        System.out.println("   DatagramSocket socket = new DatagramSocket();");
        System.out.println("   byte[] data = \"Hello UDP\".getBytes();");
        System.out.println("   DatagramPacket packet = new DatagramPacket(");
        System.out.println("       data, data.length, InetAddress.getByName(\"localhost\"), 9999);");
        System.out.println("   socket.send(packet);");
        System.out.println("   socket.close();");
        
        System.out.println("\n   (2) UDP接收端示例（伪代码）：");
        System.out.println("   DatagramSocket socket = new DatagramSocket(9999);");
        System.out.println("   byte[] buffer = new byte[1024];");
        System.out.println("   DatagramPacket packet = new DatagramPacket(buffer, buffer.length);");
        System.out.println("   socket.receive(packet);  // 阻塞等待接收");
        System.out.println("   String msg = new String(packet.getData(), 0, packet.getLength());");
        System.out.println("   socket.close();");
        
        // 实际运行UDP示例
        startUDPServer();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        startUDPClient();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ==================== 5. URL和URLConnection ====================
        System.out.println("\n【5. URL和URLConnection】");
        System.out.println("   URL：统一资源定位符，指向网络资源");
        System.out.println("   URLConnection：与URL建立的连接");
        
        try {
            URL url = new URL("https://www.example.com");
            System.out.println("\n   URL示例：https://www.example.com");
            System.out.println("   协议：" + url.getProtocol());
            System.out.println("   主机：" + url.getHost());
            System.out.println("   端口：" + (url.getPort() == -1 ? "默认(443)" : url.getPort()));
            System.out.println("   路径：" + url.getPath());
            
            // 打开连接（实际可能会超时，这里只演示）
            System.out.println("\n   URLConnection可以读取网页内容：");
            System.out.println("   URLConnection conn = url.openConnection();");
            System.out.println("   InputStream in = conn.getInputStream();");
            System.out.println("   // 读取内容...");
            
        } catch (MalformedURLException e) {
            System.out.println("   URL格式错误：" + e.getMessage());
        }
        
        // ==================== 6. 网络编程注意事项 ====================
        System.out.println("\n【6. 网络编程注意事项】");
        System.out.println("   1. 资源释放：务必关闭Socket、ServerSocket等");
        System.out.println("   2. 异常处理：网络操作可能抛出IOException");
        System.out.println("   3. 多线程：服务器通常需要为多个客户端服务");
        System.out.println("   4. 编码问题：网络传输使用字节流，注意字符编码");
        System.out.println("   5. 端口占用：确保端口未被其他程序占用");
        System.out.println("   6. 防火墙：确保防火墙允许程序访问网络");
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // 简单的TCP服务器
    public static void startSimpleTCPServer() {
        new Thread(() -> {
            try (ServerSocket server = new ServerSocket(8888)) {
                System.out.println("\n   [TCP服务器] 启动，监听端口8888...");
                Socket socket = server.accept();
                System.out.println("   [TCP服务器] 客户端连接：" + socket.getInetAddress());
                
                // 读取客户端消息
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                String msg = in.readLine();
                System.out.println("   [TCP服务器] 收到消息：" + msg);
                
                // 发送响应
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                out.println("服务器收到：" + msg);
                
                socket.close();
                System.out.println("   [TCP服务器] 连接关闭");
            } catch (IOException e) {
                System.out.println("   [TCP服务器] 错误：" + e.getMessage());
            }
        }).start();
    }
    
    // 简单的TCP客户端
    public static void startSimpleTCPClient() {
        new Thread(() -> {
            try (Socket socket = new Socket("localhost", 8888)) {
                System.out.println("\n   [TCP客户端] 连接到服务器");
                
                // 发送消息
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                out.println("Hello from Client!");
                
                // 接收响应
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                String response = in.readLine();
                System.out.println("   [TCP客户端] 服务器响应：" + response);
                
            } catch (IOException e) {
                System.out.println("   [TCP客户端] 错误：" + e.getMessage());
            }
        }).start();
    }
    
    // UDP服务器
    public static void startUDPServer() {
        new Thread(() -> {
            try (DatagramSocket socket = new DatagramSocket(9999)) {
                System.out.println("\n   [UDP服务器] 启动，监听端口9999...");
                
                byte[] buffer = new byte[1024];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);  // 阻塞等待
                
                String msg = new String(packet.getData(), 0, packet.getLength());
                System.out.println("   [UDP服务器] 收到消息：" + msg);
                
                // 发送响应
                byte[] response = "UDP服务器收到消息".getBytes();
                DatagramPacket responsePacket = new DatagramPacket(
                        response, response.length, packet.getAddress(), packet.getPort());
                socket.send(responsePacket);
                
                System.out.println("   [UDP服务器] 已发送响应");
            } catch (IOException e) {
                System.out.println("   [UDP服务器] 错误：" + e.getMessage());
            }
        }).start();
    }
    
    // UDP客户端
    public static void startUDPClient() {
        new Thread(() -> {
            try (DatagramSocket socket = new DatagramSocket()) {
                System.out.println("\n   [UDP客户端] 发送消息...");
                
                // 发送消息
                byte[] data = "Hello UDP Server".getBytes();
                DatagramPacket packet = new DatagramPacket(
                        data, data.length, InetAddress.getByName("localhost"), 9999);
                socket.send(packet);
                
                // 接收响应
                byte[] buffer = new byte[1024];
                DatagramPacket responsePacket = new DatagramPacket(buffer, buffer.length);
                socket.setSoTimeout(3000);  // 设置超时
                socket.receive(responsePacket);
                
                String response = new String(responsePacket.getData(), 0, responsePacket.getLength());
                System.out.println("   [UDP客户端] 服务器响应：" + response);
                
            } catch (IOException e) {
                System.out.println("   [UDP客户端] 错误：" + e.getMessage());
            }
        }).start();
    }
}
