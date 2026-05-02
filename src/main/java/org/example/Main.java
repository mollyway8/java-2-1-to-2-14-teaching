package org.example;

import org.example.chapter1.JavaOverview;
import org.example.chapter2.JavaSyntaxBasics;
import org.example.chapter3.ArrayAndString;
import org.example.chapter4.ObjectOrientedProgramming;
import org.example.chapter5.CollectionFramework;
import org.example.chapter6.JavaIO;
import org.example.chapter7.ExceptionHandling;
import org.example.chapter8.CommonUtils;
import org.example.chapter9.NewFeatures;
import org.example.chapter10.NetworkProgramming;
import org.example.chapter11.NIO;
import org.example.chapter12.KeyConcepts;
import org.example.chapter13.ConcurrentProgramming;
import org.example.chapter14.JVM;

/**
 * 总入口类：调用各章节教学示例
 * 运行方式：java org.example.Main [章节号]
 * 章节号对应：1-14分别对应2.1-2.14章
 */
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            printHelp();
            return;
        }

        try {
            int chapter = Integer.parseInt(args[0]);
            switch (chapter) {
                case 1 -> JavaOverview.main(args);
                case 2 -> JavaSyntaxBasics.main(args);
                case 3 -> ArrayAndString.main(args);
                case 4 -> ObjectOrientedProgramming.main(args);
                case 5 -> CollectionFramework.main(args);
                case 6 -> JavaIO.main(args);
                case 7 -> ExceptionHandling.main(args);
                case 8 -> CommonUtils.main(args);
                case 9 -> NewFeatures.main(args);
                case 10 -> NetworkProgramming.main(args);
                case 11 -> NIO.main(args);
                case 12 -> KeyConcepts.main(args);
                case 13 -> ConcurrentProgramming.main(args);
                case 14 -> JVM.main(args);
                default -> {
                    System.out.println("无效章节号，请输入1-14之间的数字");
                    printHelp();
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("请输入有效的数字章节号");
            printHelp();
        }
    }

    private static void printHelp() {
        System.out.println("========== Java教学章节列表 ==========");
        System.out.println("用法：java org.example.Main <章节号>");
        System.out.println("1  - 第2.1章 Java概述及环境配置");
        System.out.println("2  - 第2.2章 Java语法基础");
        System.out.println("3  - 第2.3章 数组&字符串");
        System.out.println("4  - 第2.4章 面向对象编程");
        System.out.println("5  - 第2.5章 集合框架");
        System.out.println("6  - 第2.6章 Java IO");
        System.out.println("7  - 第2.7章 异常处理");
        System.out.println("8  - 第2.8章 常用工具类");
        System.out.println("9  - 第2.9章 Java新特性");
        System.out.println("10 - 第2.10章 网络编程");
        System.out.println("11 - 第2.11章 NIO");
        System.out.println("12 - 第2.12章 Java重要知识点");
        System.out.println("13 - 第2.13章 并发编程");
        System.out.println("14 - 第2.14章 JVM");
        System.out.println("===================================");
    }
}
