package org.example.chapter7;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 第2.7章 异常处理
 * 
 * 本章学习目标：
 * 1. 理解异常的概念和分类
 * 2. 掌握try-catch-finally的使用
 * 3. 掌握throw和throws的使用
 * 4. 理解自定义异常
 * 5. 掌握异常处理的实践经验
 */

public class ExceptionHandling {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.7章 异常处理 ==========");
        
        // ==================== 1. 异常概述 ====================
        System.out.println("\n【1. 异常概述】");
        System.out.println("   异常：程序运行时的错误，会中断正常执行流程");
        System.out.println("   ");
        System.out.println("   Throwable（所有错误或异常的父类）");
        System.out.println("   ├── Error（错误）：严重问题，程序无法处理（如OutOfMemoryError）");
        System.out.println("   └── Exception（异常）：程序可以处理的问题");
        System.out.println("       ├── RuntimeException（运行时异常，不强制捕获）");
        System.out.println("       │   ├── NullPointerException");
        System.out.println("       │   ├── ArrayIndexOutOfBoundsException");
        System.out.println("       │   ├── ClassCastException");
        System.out.println("       │   └── ArithmeticException");
        System.out.println("       └── 非RuntimeException（编译时异常，必须处理）");
        System.out.println("           ├── IOException");
        System.out.println("           ├── SQLException");
        System.out.println("           └── ParseException");
        
        // ==================== 2. 常见异常示例 ====================
        System.out.println("\n【2. 常见异常示例】");
        
        // 2.1 算术异常
        System.out.println("\n   (1) ArithmeticException - 算术异常");
        try {
            int result = 10 / 0;  // 除零错误
        } catch (ArithmeticException e) {
            System.out.println("   捕获到算术异常：" + e.getMessage());
        }
        
        // 2.2 空指针异常
        System.out.println("\n   (2) NullPointerException - 空指针异常");
        try {
            String str = null;
            System.out.println(str.length());  // 调用null对象的方法
        } catch (NullPointerException e) {
            System.out.println("   捕获到空指针异常：" + e.getMessage());
        }
        
        // 2.3 数组下标越界
        System.out.println("\n   (3) ArrayIndexOutOfBoundsException - 数组下标越界");
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);  // 访问不存在的索引
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   捕获到数组下标越界：" + e.getMessage());
        }
        
        // 2.4 输入不匹配异常
        System.out.println("\n   (4) InputMismatchException - 输入不匹配");
        try {
            Scanner sc = new Scanner("abc");
            int num = sc.nextInt();  // 尝试将非数字字符串转为整数
        } catch (InputMismatchException e) {
            System.out.println("   捕获到输入不匹配异常：" + e.getMessage());
        }
        
        // ==================== 3. try-catch-finally ====================
        System.out.println("\n【3. try-catch-finally 基本用法】");
        
        System.out.println("\n   (1) 基本try-catch结构：");
        try {
            System.out.println("   进入try块");
            int result = 10 / 2;
            System.out.println("   计算结果：" + result);
        } catch (Exception e) {
            System.out.println("   捕获到异常：" + e.getMessage());
        } finally {
            System.out.println("   finally块总是执行（用于清理资源）");
        }
        
        System.out.println("\n   (2) 多个catch块（先子类后父类）：");
        try {
            String str = "2024-13-45";  // 非法日期
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.parse(str);  // 可能抛出ParseException
        } catch (ParseException e) {
            System.out.println("   解析异常：" + e.getMessage());
        } catch (Exception e) {
            System.out.println("   其他异常：" + e.getMessage());
        } finally {
            System.out.println("   finally块执行完毕");
        }
        
        System.out.println("\n   (3) try-finally（不捕获异常，只清理资源）：");
        try {
            System.out.println("   try块执行");
            // 模拟资源
        } finally {
            System.out.println("   finally清理资源");
        }
        
        // ==================== 4. throw和throws ====================
        System.out.println("\n【4. throw和throws】");
        System.out.println("   throw：在方法体内抛出异常对象");
        System.out.println("   throws：在方法声明上声明可能抛出的异常");
        
        System.out.println("\n   (1) 使用throws声明异常：");
        try {
            readFile("/nonexistent/file.txt");
        } catch (IOException e) {
            System.out.println("   捕获到IO异常：" + e.getMessage());
        }
        
        System.out.println("\n   (2) 使用throw抛出异常：");
        try {
            checkAge(15);  // 年龄太小
        } catch (AgeException e) {
            System.out.println("   捕获到自定义异常：" + e.getMessage());
        }
        
        // ==================== 5. 自定义异常 ====================
        System.out.println("\n【5. 自定义异常】");
        System.out.println("   步骤：1. 继承Exception或RuntimeException");
        System.out.println("         2. 提供构造方法");
        
        // 已在下面定义了AgeException类，并在checkAge方法中使用
        
        // ==================== 6. 异常链和异常包装 ====================
        System.out.println("\n【6. 异常链（Exception Chaining）】");
        try {
            methodA();
        } catch (Exception e) {
            System.out.println("   捕获到异常：" + e.getMessage());
            System.out.println("   原始原因：" + e.getCause().getMessage());
        }
        
        // ==================== 7. try-with-resources ====================
        System.out.println("\n【7. try-with-resources（Java 7+）】");
        System.out.println("   自动关闭实现了AutoCloseable接口的资源");
        
        String content = "这是写入文件的内容";
        String filePath = "/tmp/opencode/test_try_with_resources.txt";
        
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(content);
            System.out.println("   写入文件成功（自动关闭writer）");
        } catch (IOException e) {
            System.out.println("   写入失败：" + e.getMessage());
        }
        
        // 读取刚才写入的文件
        try (FileReader reader = new FileReader(filePath)) {
            char[] buffer = new char[1024];
            int len = reader.read(buffer);
            System.out.println("   读取内容：" + new String(buffer, 0, len));
        } catch (IOException e) {
            System.out.println("   读取失败：" + e.getMessage());
        }
        
        // ==================== 8. 异常最佳实践 ====================
        System.out.println("\n【8. 异常处理最佳实践】");
        System.out.println("   1. 捕获具体的异常，而不是Exception");
        System.out.println("   2. 早抛出，晚捕获（throw early, catch late）");
        System.out.println("   3. 清理资源放在finally或try-with-resources");
        System.out.println("   4. 不要吞掉异常（空的catch块）");
        System.out.println("   5. 异常信息要详细，便于调试");
        System.out.println("   6. 区分检查异常和运行时异常的使用场景");
        System.out.println("   7. 考虑使用自定义异常表达业务错误");
        
        // ==================== 9. 常见错误对比 ====================
        System.out.println("\n【9. Error vs Exception】");
        System.out.println("   Error：严重错误，程序无法恢复（如OutOfMemoryError）");
        System.out.println("   Exception：异常，程序可以处理");
        System.out.println("   ");
        System.out.println("   运行时异常（RuntimeException）：编译时不检查，运行可能出错");
        System.out.println("   检查异常（Checked Exception）：编译时检查，必须处理");
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // 使用throws声明可能抛出的异常
    public static void readFile(String filePath) throws IOException {
        FileReader reader = null;
        try {
            reader = new FileReader(filePath);
            char[] buffer = new char[1024];
            reader.read(buffer);
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
    
    // 使用throw抛出异常
    public static void checkAge(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("年龄" + age + "太小，必须年满18岁");
        } else {
            System.out.println("   年龄检查通过：" + age);
        }
    }
    
    // 异常链示例
    public static void methodA() throws Exception {
        try {
            methodB();
        } catch (IOException e) {
            // 包装原始异常，抛出新的异常
            throw new Exception("方法A执行失败", e);
        }
    }
    
    public static void methodB() throws IOException {
        throw new IOException("IO错误发生");
    }
}

// ==================== 自定义异常类 ====================

/**
 * 自定义异常 - 继承Exception（检查异常）
 */
class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

/**
 * 自定义运行时异常 - 继承RuntimeException
 */
class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
