package org.example.chapter6;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/**
 * 第2.6章 Java IO（输入输出）
 * 
 * 本章学习目标：
 * 1. 理解Java IO流的概念和分类
 * 2. 掌握字节流和字符流的使用
 * 3. 掌握文件读写操作
 * 4. 理解缓冲流的作用
 * 5. 掌握对象序列化和反序列化
 * 6. 了解NIO.2的文件操作
 */

public class JavaIO {
    
    private static final String TEST_DIR = "/tmp/opencode/io_test";
    private static final String TEST_FILE = TEST_DIR + "/test.txt";
    private static final String COPY_SOURCE = TEST_DIR + "/source.txt";
    private static final String COPY_TARGET = TEST_DIR + "/target.txt";
    private static final String SERIAL_FILE = TEST_DIR + "/object.dat";
    
    public static void main(String[] args) {
        System.out.println("========== 第2.6章 Java IO（输入输出） ==========");
        
        // 创建测试目录
        new File(TEST_DIR).mkdirs();
        
        // ==================== 1. IO流概述 ====================
        System.out.println("\n【1. IO流概述】");
        System.out.println("   Java IO流：用于设备间数据传输（文件、网络、内存等）");
        System.out.println("   ");
        System.out.println("   按流向分：");
        System.out.println("   - 输入流（Input/Reader）：读数据");
        System.out.println("   - 输出流（Output/Writer）：写数据");
        System.out.println("   ");
        System.out.println("   按数据类型分：");
        System.out.println("   - 字节流（InputStream/OutputStream）：处理所有类型数据");
        System.out.println("   - 字符流（Reader/Writer）：专门处理文本数据");
        System.out.println("   ");
        System.out.println("   四大家族：");
        System.out.println("   - InputStream  字节输入流");
        System.out.println("   - OutputStream 字节输出流");
        System.out.println("   - Reader       字符输入流");
        System.out.println("   - Writer       字符输出流");
        
        // ==================== 2. 字节流 ====================
        System.out.println("\n【2. 字节流 - 处理二进制数据】");
        
        // 2.1 文件字节流 FileInputStream/FileOutputStream
        System.out.println("\n   (1) FileInputStream/FileOutputStream - 文件字节流");
        
        // 写文件
        try (FileOutputStream fos = new FileOutputStream(TEST_FILE)) {
            String content = "Hello Java IO!\n这是字节流测试。";
            fos.write(content.getBytes(StandardCharsets.UTF_8));
            System.out.println("   写入文件成功：" + TEST_FILE);
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // 读文件
        try (FileInputStream fis = new FileInputStream(TEST_FILE)) {
            byte[] buffer = new byte[1024];
            int len;
            StringBuilder sb = new StringBuilder();
            while ((len = fis.read(buffer)) != -1) {
                sb.append(new String(buffer, 0, len, StandardCharsets.UTF_8));
            }
            System.out.println("   读取内容：\n   " + sb.toString().replace("\n", "\n   "));
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // 2.2 字节缓冲流 BufferedInputStream/BufferedOutputStream
        System.out.println("\n   (2) 字节缓冲流 - 提高读写效率");
        
        // 创建源文件和目标文件
        try (FileOutputStream fos = new FileOutputStream(COPY_SOURCE)) {
            fos.write("这是源文件内容，用于测试文件复制。".getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("   创建源文件失败：" + e.getMessage());
        }
        
        // 使用缓冲流复制文件
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(COPY_SOURCE));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(COPY_TARGET))) {
            
            byte[] buffer = new byte[1024];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            System.out.println("   文件复制成功（使用缓冲流）");
            System.out.println("   源文件：" + COPY_SOURCE);
            System.out.println("   目标文件：" + COPY_TARGET);
        } catch (IOException e) {
            System.out.println("   复制失败：" + e.getMessage());
        }
        
        // ==================== 3. 字符流 ====================
        System.out.println("\n【3. 字符流 - 处理文本数据】");
        
        // 3.1 文件字符流 FileReader/FileWriter
        System.out.println("\n   (1) FileReader/FileWriter - 文件字符流");
        
        String charFile = TEST_DIR + "/char_test.txt";
        // 写文件
        try (FileWriter fw = new FileWriter(charFile)) {
            fw.write("第一行文本\n");
            fw.write("第二行文本\n");
            fw.write("第三行文本\n");
            System.out.println("   字符流写入成功");
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // 读文件
        try (FileReader fr = new FileReader(charFile, StandardCharsets.UTF_8)) {
            char[] buffer = new char[1024];
            int len;
            StringBuilder sb = new StringBuilder();
            while ((len = fr.read(buffer)) != -1) {
                sb.append(buffer, 0, len);
            }
            System.out.println("   字符流读取内容：\n   " + sb.toString().replace("\n", "\n   "));
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // 3.2 字符缓冲流 BufferedReader/BufferedWriter
        System.out.println("\n   (2) 字符缓冲流 - 按行读写");
        
        String bufferFile = TEST_DIR + "/buffer_test.txt";
        // 写文件
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bufferFile))) {
            bw.write("第一行");
            bw.newLine();  // 换行
            bw.write("第二行");
            bw.newLine();
            bw.write("第三行");
            System.out.println("   缓冲字符流写入成功");
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // 读文件（按行读取）
        try (BufferedReader br = new BufferedReader(new FileReader(bufferFile, StandardCharsets.UTF_8))) {
            String line;
            System.out.println("   按行读取：");
            int lineNum = 1;
            while ((line = br.readLine()) != null) {
                System.out.println("   第" + lineNum + "行：" + line);
                lineNum++;
            }
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // ==================== 4. 对象序列化 ====================
        System.out.println("\n【4. 对象序列化（Serialization）】");
        System.out.println("   序列化：将对象转换为字节序列，用于持久化或网络传输");
        System.out.println("   反序列化：将字节序列恢复为对象");
        System.out.println("   要求：对象必须实现Serializable接口");
        
        // 创建对象并序列化
        Person person = new Person("张三", 25, "男");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SERIAL_FILE))) {
            oos.writeObject(person);
            System.out.println("   对象序列化成功：" + person);
        } catch (IOException e) {
            System.out.println("   序列化失败：" + e.getMessage());
        }
        
        // 反序列化
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SERIAL_FILE))) {
            Person restoredPerson = (Person) ois.readObject();
            System.out.println("   对象反序列化成功：" + restoredPerson);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("   反序列化失败：" + e.getMessage());
        }
        
        // ==================== 5. 转换流 ====================
        System.out.println("\n【5. 转换流 - 字节流与字符流的桥梁】");
        System.out.println("   InputStreamReader：字节输入流 → 字符输入流");
        System.out.println("   OutputStreamWriter：字符输出流 → 字节输出流");
        System.out.println("   作用：指定字符编码");
        
        String convertFile = TEST_DIR + "/convert_test.txt";
        // 使用转换流指定UTF-8编码写文件
        try (OutputStreamWriter osw = new OutputStreamWriter(
                new FileOutputStream(convertFile), StandardCharsets.UTF_8)) {
            osw.write("使用转换流指定编码写入的中文文本");
            System.out.println("   转换流写入成功（UTF-8编码）");
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // ==================== 6. NIO.2 文件操作（Java 7+） ====================
        System.out.println("\n【6. NIO.2 文件操作（Files类）】");
        System.out.println("   Java 7引入的Files类，简化文件操作");
        
        String nioFile = TEST_DIR + "/nio_test.txt";
        
        // 写文件
        try {
            List<String> lines = Arrays.asList("NIO.2第一行", "NIO.2第二行", "NIO.2第三行");
            Files.write(Paths.get(nioFile), lines, StandardCharsets.UTF_8);
            System.out.println("   Files.write()写入成功");
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // 读文件
        try {
            List<String> readLines = Files.readAllLines(Paths.get(nioFile), StandardCharsets.UTF_8);
            System.out.println("   Files.readAllLines()读取：");
            for (String line : readLines) {
                System.out.println("   " + line);
            }
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // 检查文件是否存在
        boolean exists = Files.exists(Paths.get(nioFile));
        System.out.println("   文件是否存在：" + exists);
        
        // 获取文件信息
        try {
            System.out.println("   文件大小：" + Files.size(Paths.get(nioFile)) + " bytes");
        } catch (IOException e) {
            System.out.println("   获取失败：" + e.getMessage());
        }
        
        // ==================== 7. IO流总结 ====================
        System.out.println("\n【7. IO流使用总结】");
        System.out.println("   1. 文本文件优先使用字符流（Reader/Writer）");
        System.out.println("   2. 二进制文件（图片、视频等）使用字节流（InputStream/OutputStream）");
        System.out.println("   3. 使用缓冲流提高性能（BufferedXXX）");
        System.out.println("   4. 记得关闭流（使用try-with-resources自动关闭）");
        System.out.println("   5. 指定字符编码（UTF-8）避免乱码");
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // 可序列化的Person类
    static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String name;
        private int age;
        private String gender;
        
        public Person(String name, int age, String gender) {
            this.name = name;
            this.age = age;
            this.gender = gender;
        }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + ", gender='" + gender + "'}";
        }
    }
}
