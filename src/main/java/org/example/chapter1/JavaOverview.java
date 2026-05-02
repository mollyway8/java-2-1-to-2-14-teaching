package org.example.chapter1;

/**
 * 第2.1章 Java概述及环境配置
 * 
 * 本章学习目标：
 * 1. 了解Java语言的历史和发展
 * 2. 理解Java的工作原理（JVM、JRE、JDK）
 * 3. 掌握Java开发环境的配置
 * 4. 编写并运行第一个Java程序
 * 5. 理解Java的特点和应用领域
 */

public class JavaOverview {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.1章 Java概述及环境配置 ==========");
        
        // 1. Java语言简介
        System.out.println("\n1. Java语言简介");
        System.out.println("   - Java是由Sun Microsystems公司于1995年推出的高级编程语言");
        System.out.println("   - 创始人：James Gosling（被称为Java之父）");
        System.out.println("   - 最初名为Oak，后改名为Java");
        System.out.println("   - 2009年Oracle收购Sun Microsystems，Java归Oracle所有");
        
        // 2. Java的特点
        System.out.println("\n2. Java的核心特点");
        System.out.println("   ✓ 简单性：语法类似C++，但去掉了指针、多继承等复杂特性");
        System.out.println("   ✓ 面向对象：纯面向对象语言，一切皆对象");
        System.out.println("   ✓ 平台无关性：一次编写，到处运行（Write Once, Run Anywhere）");
        System.out.println("   ✓ 健壮性：强类型检查、异常处理、垃圾回收机制");
        System.out.println("   ✓ 安全性：沙箱安全模型、字节码验证");
        System.out.println("   ✓ 多线程：内置多线程支持");
        System.out.println("   ✓ 分布式：支持网络编程和分布式计算");
        
        // 3. Java平台体系
        System.out.println("\n3. Java平台体系");
        System.out.println("   - Java SE (Standard Edition)：标准版，用于桌面和简单服务器应用");
        System.out.println("   - Java EE (Enterprise Edition)：企业版，用于大型企业级应用");
        System.out.println("   - Java ME (Micro Edition)：微型版，用于嵌入式和移动设备");
        System.out.println("   - JavaFX：用于富客户端应用开发");
        
        // 4. Java工作原理
        System.out.println("\n4. Java工作原理：编译+解释");
        System.out.println("   源代码(.java) → 编译器(javac) → 字节码(.class) → JVM解释执行");
        System.out.println("   JVM (Java虚拟机)：负责加载、验证、执行字节码");
        System.out.println("   JRE (Java运行时环境)：包含JVM和核心类库");
        System.out.println("   JDK (Java开发工具包)：包含JRE和开发工具(javac, java, javadoc等)");
        
        // 5. 第一个Java程序
        System.out.println("\n5. 第一个Java程序示例");
        System.out.println("   public class HelloWorld {");
        System.out.println("       public static void main(String[] args) {");
        System.out.println("           System.out.println(\"Hello, World!\");");
        System.out.println("       }");
        System.out.println("   }");
        
        // 实际运行示例
        System.out.println("\n   实际输出：");
        System.out.println("   Hello, World!");
        
        // 6. 环境配置要点
        System.out.println("\n6. 环境配置步骤（重要！）");
        System.out.println("   (1) 下载安装JDK：访问Oracle官网或OpenJDK");
        System.out.println("   (2) 配置JAVA_HOME环境变量：指向JDK安装目录");
        System.out.println("   (3) 配置PATH环境变量：添加%JAVA_HOME%\\bin");
        System.out.println("   (4) 验证安装：命令行执行 java -version 和 javac -version");
        
        // 7. 验证当前环境
        System.out.println("\n7. 当前Java环境信息");
        System.out.println("   Java版本：" + System.getProperty("java.version"));
        System.out.println("   Java厂商：" + System.getProperty("java.vendor"));
        System.out.println("   JVM名称：" + System.getProperty("java.vm.name"));
        System.out.println("   操作系统：" + System.getProperty("os.name"));
        
        // 8. Java应用场景
        System.out.println("\n8. Java的主要应用领域");
        System.out.println("   • 企业级应用：银行系统、电商后台、ERP系统");
        System.out.println("   • Android应用：Android移动应用开发");
        System.out.println("   • Web应用：Spring Boot、Servlet等框架");
        System.out.println("   • 大数据：Hadoop、Spark等大数据框架");
        System.out.println("   • 中间件：Tomcat、Spring Cloud等");
        System.out.println("   • 游戏开发：Minecraft等游戏");
        
        // 9. 学习建议
        System.out.println("\n9. Java学习路线建议");
        System.out.println("   第一阶段：Java语法基础 → 面向对象 → 常用类");
        System.out.println("   第二阶段：集合框架 → IO流 → 多线程");
        System.out.println("   第三阶段：网络编程 → JDBC → 反射注解");
        System.out.println("   第四阶段：Spring框架 → Spring Boot → 微服务");
        
        System.out.println("\n========== 章节结束 ==========");
    }
}
