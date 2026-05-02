package org.example.chapter11;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

/**
 * 第2.11章 NIO（New IO）
 * 
 * 本章学习目标：
 * 1. 理解NIO的核心概念（Channel、Buffer、Selector）
 * 2. 掌握Buffer的使用
 * 3. 掌握Channel的使用
 * 4. 了解Selector（选择器）的作用
 * 5. 掌握NIO.2的Path和Files API
 * 6. 理解NIO与传统IO的区别
 */

public class NIO {
    
    private static final String NIO_DIR = "/tmp/opencode/nio_test";
    private static final String SRC_FILE = NIO_DIR + "/source.txt";
    private static final String DEST_FILE = NIO_DIR + "/dest.txt";
    
    public static void main(String[] args) {
        System.out.println("========== 第2.11章 NIO（New IO） ==========");
        
        // 创建测试目录
        try {
            Files.createDirectories(Paths.get(NIO_DIR));
        } catch (IOException e) {
            System.out.println("创建目录失败：" + e.getMessage());
        }
        
        // ==================== 1. NIO概述 ====================
        System.out.println("\n【1. NIO概述】");
        System.out.println("   NIO（New IO / Non-blocking IO）：JDK 1.4引入");
        System.out.println("   NIO.2：JDK 7引入，增强文件操作");
        System.out.println("   ");
        System.out.println("   NIO三大核心组件：");
        System.out.println("   - Channel（通道）：双向传输，可读可写");
        System.out.println("   - Buffer（缓冲区）：数据的中转站");
        System.out.println("   - Selector（选择器）：多路复用，一个线程管理多个Channel");
        System.out.println("   ");
        System.out.println("   NIO vs 传统IO：");
        System.out.println("   传统IO：面向流（单向）、阻塞式");
        System.out.println("   NIO：面向缓冲区、非阻塞（可阻塞）、有选择器");
        
        // ==================== 2. Buffer（缓冲区） ====================
        System.out.println("\n【2. Buffer（缓冲区）】");
        System.out.println("   Buffer：存储数据的容器，本质是一个数组");
        System.out.println("   ");
        System.out.println("   重要属性：");
        System.out.println("   - capacity：容量，创建时指定，不可变");
        System.out.println("   - limit：限制，表示可读/可写的界限");
        System.out.println("   - position：位置，下一个读/写的位置");
        System.out.println("   - mark：标记，用于reset");
        System.out.println("   ");
        System.out.println("   常用Buffer：ByteBuffer、CharBuffer、IntBuffer等");
        
        // ByteBuffer示例
        System.out.println("\n   (1) ByteBuffer基本使用：");
        ByteBuffer buffer = ByteBuffer.allocate(1024);  // 分配1024字节的缓冲区
        
        System.out.println("   初始状态：");
        System.out.println("   capacity = " + buffer.capacity());
        System.out.println("   limit = " + buffer.limit());
        System.out.println("   position = " + buffer.position());
        
        // 写入数据
        buffer.put("Hello NIO".getBytes(StandardCharsets.UTF_8));
        System.out.println("\n   写入数据后：");
        System.out.println("   position = " + buffer.position());  // 已写入9个字节
        
        // 切换为读模式（flip）
        buffer.flip();
        System.out.println("\n   flip()后（切换为读模式）：");
        System.out.println("   limit = " + buffer.limit());  // 变为position的值
        System.out.println("   position = " + buffer.position());  // 重置为0
        
        // 读取数据
        byte[] bytes = new byte[buffer.remaining()];  // remaining() = limit - position
        buffer.get(bytes);
        System.out.println("   读取的内容：" + new String(bytes, StandardCharsets.UTF_8));
        System.out.println("   读取后position = " + buffer.position());
        
        // 清空缓冲区
        buffer.clear();
        System.out.println("\n   clear()后：");
        System.out.println("   position = " + buffer.position() + ", limit = " + buffer.limit());
        
        // ==================== 3. Channel（通道） ====================
        System.out.println("\n【3. Channel（通道）】");
        System.out.println("   Channel：数据传输的通道，双向，可读可写");
        System.out.println("   ");
        System.out.println("   常用Channel：");
        System.out.println("   - FileChannel：文件通道");
        System.out.println("   - SocketChannel：TCP客户端通道");
        System.out.println("   - ServerSocketChannel：TCP服务器通道");
        System.out.println("   - DatagramChannel：UDP通道");
        
        // FileChannel示例 - 写文件
        System.out.println("\n   (1) FileChannel写文件：");
        try (FileOutputStream fos = new FileOutputStream(SRC_FILE);
             FileChannel channel = fos.getChannel()) {
            
            String content = "这是使用NIO FileChannel写入的内容。\n第二行内容。";
            ByteBuffer writeBuffer = ByteBuffer.wrap(content.getBytes(StandardCharsets.UTF_8));
            channel.write(writeBuffer);
            System.out.println("   写入成功：" + SRC_FILE);
            
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // FileChannel示例 - 读文件
        System.out.println("\n   (2) FileChannel读文件：");
        try (FileInputStream fis = new FileInputStream(SRC_FILE);
             FileChannel channel = fis.getChannel()) {
            
            ByteBuffer readBuffer = ByteBuffer.allocate(1024);
            StringBuilder sb = new StringBuilder();
            
            while (channel.read(readBuffer) != -1) {
                readBuffer.flip();  // 切换为读模式
                sb.append(StandardCharsets.UTF_8.decode(readBuffer).toString());
                readBuffer.clear();  // 清空缓冲区，准备下一次读取
            }
            
            System.out.println("   读取内容：\n   " + sb.toString().replace("\n", "\n   "));
            
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // FileChannel示例 - 文件复制
        System.out.println("\n   (3) FileChannel复制文件（高效）：");
        try (FileChannel srcChannel = new FileInputStream(SRC_FILE).getChannel();
             FileChannel destChannel = new FileOutputStream(DEST_FILE).getChannel()) {
            
            srcChannel.transferTo(0, srcChannel.size(), destChannel);
            System.out.println("   复制成功：" + DEST_FILE);
            
        } catch (IOException e) {
            System.out.println("   复制失败：" + e.getMessage());
        }
        
        // ==================== 4. Selector（选择器） ====================
        System.out.println("\n【4. Selector（选择器）】");
        System.out.println("   Selector：多路复用器，一个线程管理多个Channel");
        System.out.println("   适用于：大量连接但数据量不大的场景（如聊天服务器）");
        System.out.println("   ");
        System.out.println("   使用步骤：");
        System.out.println("   1. 创建Selector");
        System.out.println("   2. 将Channel注册到Selector，指定监听事件");
        System.out.println("   3. 轮询Selector，获取就绪的Channel");
        System.out.println("   ");
        System.out.println("   监听事件：");
        System.out.println("   - SelectionKey.OP_ACCEPT：接收连接");
        System.out.println("   - SelectionKey.OP_CONNECT：连接就绪");
        System.out.println("   - SelectionKey.OP_READ：读就绪");
        System.out.println("   - SelectionKey.OP_WRITE：写就绪");
        
        System.out.println("\n   示例代码（伪代码）：");
        System.out.println("   Selector selector = Selector.open();");
        System.out.println("   channel.configureBlocking(false);  // 设为非阻塞");
        System.out.println("   channel.register(selector, SelectionKey.OP_READ);");
        System.out.println("   while (selector.select() > 0) {");
        System.out.println("       Set<SelectionKey> keys = selector.selectedKeys();");
        System.out.println("       // 处理就绪的Channel...");
        System.out.println("   }");
        
        // ==================== 5. NIO.2 的 Path 和 Files ====================
        System.out.println("\n【5. NIO.2 的 Path 和 Files API（Java 7+）】");
        System.out.println("   Path：路径接口，替代File类");
        System.out.println("   Files：文件操作工具类");
        
        // Path示例
        System.out.println("\n   (1) Path接口：");
        Path path = Paths.get("/home/user/test.txt");
        System.out.println("   路径：" + path);
        System.out.println("   文件名：" + path.getFileName());
        System.out.println("   父路径：" + path.getParent());
        System.out.println("   根路径：" + path.getRoot());
        System.out.println("   路径元素数：" + path.getNameCount());
        
        // Files工具类示例
        System.out.println("\n   (2) Files工具类：");
        Path testFile = Paths.get(NIO_DIR, "files_test.txt");
        
        // 写文件
        try {
            List<String> lines = List.of("第一行", "第二行", "第三行");
            Files.write(testFile, lines, StandardCharsets.UTF_8);
            System.out.println("   写入文件成功：" + testFile);
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // 读文件
        try {
            List<String> readLines = Files.readAllLines(testFile, StandardCharsets.UTF_8);
            System.out.println("   读取内容：" + readLines);
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // 检查文件是否存在
        System.out.println("\n   (3) 文件操作：");
        System.out.println("   文件是否存在：" + Files.exists(testFile));
        try {
            System.out.println("   文件大小：" + Files.size(testFile) + " bytes");
            System.out.println("   是否是文件：" + Files.isRegularFile(testFile));
            System.out.println("   是否是目录：" + Files.isDirectory(testFile));
        } catch (IOException e) {
            System.out.println("   获取信息失败：" + e.getMessage());
        }
        
        // 复制、移动、删除
        Path copyTarget = Paths.get(NIO_DIR, "copy_test.txt");
        try {
            Files.copy(testFile, copyTarget, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("   复制成功：" + copyTarget);
            
            Files.deleteIfExists(copyTarget);
            System.out.println("   删除成功：" + copyTarget.getFileName());
        } catch (IOException e) {
            System.out.println("   操作失败：" + e.getMessage());
        }
        
        // 遍历目录
        System.out.println("\n   (4) 遍历目录：");
        try {
            Files.walk(Paths.get(NIO_DIR), 1).forEach(p -> {
                System.out.println("   - " + p.getFileName());
            });
        } catch (IOException e) {
            System.out.println("   遍历失败：" + e.getMessage());
        }
        
        // ==================== 6. NIO总结 ====================
        System.out.println("\n【6. NIO总结】");
        System.out.println("   优点：");
        System.out.println("   - 面向缓冲区，效率高");
        System.out.println("   - 支持非阻塞IO");
        System.out.println("   - Selector实现单线程管理多连接");
        System.out.println("   - NIO.2的Files API更方便");
        System.out.println("   ");
        System.out.println("   适用场景：");
        System.out.println("   - 需要处理大量连接（如聊天室、游戏服务器）");
        System.out.println("   - 文件拷贝等需要高性能IO的场景");
        System.out.println("   - 不适合：简单文件读写（传统IO或Files API更简单）");
        
        System.out.println("\n========== 章节结束 ==========");
    }
}
