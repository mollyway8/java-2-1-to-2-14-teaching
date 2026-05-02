package org.example.chapter3;

import java.util.Arrays;

/**
 * 第2.3章 数组与字符串
 * 
 * 本章学习目标：
 * 1. 掌握数组的声明、创建、初始化和使用
 * 2. 理解多维数组
 * 3. 掌握字符串的创建和常用操作
 * 4. 理解字符串的不可变性
 * 5. 掌握String、StringBuilder、StringBuffer的区别
 */

public class ArrayAndString {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.3章 数组与字符串 ==========");
        
        // ==================== 第一部分：数组 ====================
        System.out.println("\n【第一部分：数组】");
        
        // 1. 数组声明和创建
        System.out.println("\n1. 数组的声明和创建");
        
        // 方式1：先声明，再创建
        int[] arr1;
        arr1 = new int[5];  // 创建长度为5的整型数组，默认值为0
        
        // 方式2：声明的同时创建
        int[] arr2 = new int[3];
        
        // 方式3：声明并初始化
        int[] arr3 = {1, 2, 3, 4, 5};
        
        System.out.println("   arr1长度：" + arr1.length);
        System.out.println("   arr3内容：" + Arrays.toString(arr3));
        
        // 2. 数组访问和修改
        System.out.println("\n2. 数组元素的访问和修改");
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        System.out.println("   arr1[0] = " + arr1[0]);
        System.out.println("   arr1前三个元素：" + arr1[0] + ", " + arr1[1] + ", " + arr1[2]);
        
        // 3. 数组遍历
        System.out.println("\n3. 数组遍历方法");
        
        // 方法1：for循环
        System.out.println("   (1) for循环遍历arr3：");
        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + " ");
        }
        System.out.println();
        
        // 方法2：增强for循环（for-each）
        System.out.println("   (2) for-each遍历arr3：");
        for (int num : arr3) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // 方法3：使用Arrays.toString()
        System.out.println("   (3) Arrays.toString()：" + Arrays.toString(arr3));
        
        // 4. 多维数组
        System.out.println("\n4. 多维数组（以二维数组为例）");
        
        // 创建2行3列的二维数组
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };
        
        System.out.println("   二维数组matrix：");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        
        // 5. 数组常用操作
        System.out.println("\n5. 数组常用操作（使用Arrays类）");
        
        int[] numbers = {5, 2, 8, 1, 9, 3};
        System.out.println("   原数组：" + Arrays.toString(numbers));
        
        // 排序
        Arrays.sort(numbers);
        System.out.println("   排序后：" + Arrays.toString(numbers));
        
        // 查找
        int index = Arrays.binarySearch(numbers, 8);  // 二分查找，需要先排序
        System.out.println("   元素8的索引（二分查找）：" + index);
        
        // 填充
        int[] filled = new int[5];
        Arrays.fill(filled, 100);
        System.out.println("   填充数组：" + Arrays.toString(filled));
        
        // 复制
        int[] copied = Arrays.copyOf(numbers, numbers.length);
        System.out.println("   复制数组：" + Arrays.toString(copied));
        
        // 6. 数组常见错误
        System.out.println("\n6. 数组常见错误示例");
        System.out.println("   (1) 数组下标越界：会抛出ArrayIndexOutOfBoundsException");
        System.out.println("   (2) 空指针异常：数组未初始化就使用");
        
        // ==================== 第二部分：字符串 ====================
        System.out.println("\n【第二部分：字符串】");
        
        // 1. 字符串的创建
        System.out.println("\n1. 字符串的创建方式");
        
        // 方式1：字面量（推荐，使用字符串常量池）
        String str1 = "Hello";
        String str2 = "Hello";  // 指向常量池中的同一个对象
        
        // 方式2：使用new关键字（在堆中创建新对象）
        String str3 = new String("Hello");
        String str4 = new String("Hello");
        
        System.out.println("   str1 == str2: " + (str1 == str2));  // true，同一对象
        System.out.println("   str1 == str3: " + (str1 == str3));  // false，不同对象
        System.out.println("   str3 == str4: " + (str3 == str4));  // false，不同对象
        System.out.println("   str1.equals(str3): " + str1.equals(str3));  // true，内容相同
        
        // 2. 字符串的不可变性
        System.out.println("\n2. 字符串的不可变性（重要！）");
        String s = "Hello";
        System.out.println("   原字符串：" + s + "，对象地址：" + System.identityHashCode(s));
        s = s + " World";  // 实际上是创建了新的字符串对象
        System.out.println("   修改后的字符串：" + s + "，对象地址：" + System.identityHashCode(s));
        System.out.println("   说明：字符串不可变，修改是创建新对象");
        
        // 3. 字符串常用方法
        System.out.println("\n3. String类常用方法");
        
        String text = "  Java Programming  ";
        System.out.println("   原字符串：\"" + text + "\"");
        System.out.println("   长度：" + text.length());
        System.out.println("   去除空格：\"" + text.trim() + "\"");
        System.out.println("   转大写：" + text.trim().toUpperCase());
        System.out.println("   转小写：" + text.trim().toLowerCase());
        System.out.println("   判断是否包含\"Java\"：" + text.contains("Java"));
        System.out.println("   判断是否以\"Java\"开头：" + text.trim().startsWith("Java"));
        System.out.println("   获取\"Prog\"的索引：" + text.indexOf("Prog"));
        System.out.println("   截取子串(5,16)：" + text.trim().substring(5, 16));
        System.out.println("   替换\"Programming\"为\"Code\"：" + text.trim().replace("Programming", "Code"));
        System.out.println("   分割字符串（按空格）：" + Arrays.toString(text.trim().split(" ")));
        System.out.println("   获取字符（索引4）：" + text.trim().charAt(4));
        
        // 4. 字符串比较
        System.out.println("\n4. 字符串比较（== vs equals）");
        String s1 = "abc";
        String s2 = "abc";
        String s3 = new String("abc");
        
        System.out.println("   s1 == s2: " + (s1 == s2) + " （比较引用，相同）");
        System.out.println("   s1 == s3: " + (s1 == s3) + " （比较引用，不同）");
        System.out.println("   s1.equals(s3): " + s1.equals(s3) + " （比较内容，相同）");
        System.out.println("   注意：字符串比较内容永远用equals方法！");
        
        // 5. StringBuilder和StringBuffer
        System.out.println("\n5. StringBuilder和StringBuffer（可变字符串）");
        
        // StringBuilder（线程不安全，效率高）
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("   原StringBuilder：" + sb);
        sb.append(" World");  // 在原对象上修改
        sb.insert(5, ",");   // 插入字符
        sb.replace(0, 5, "Hi");  // 替换
        System.out.println("   修改后的StringBuilder：" + sb);
        System.out.println("   反转：" + sb.reverse());
        
        // StringBuffer（线程安全，效率低）
        StringBuffer sbf = new StringBuffer("Thread");
        sbf.append(" Safe");
        System.out.println("   StringBuffer：" + sbf);
        
        System.out.println("\n   对比总结：");
        System.out.println("   - String：不可变，线程安全，适合字符串不经常修改的场景");
        System.out.println("   - StringBuilder：可变，线程不安全，效率高，适合单线程");
        System.out.println("   - StringBuffer：可变，线程安全，效率低，适合多线程");
        
        // 6. 字符串拼接性能对比
        System.out.println("\n6. 字符串拼接性能对比");
        
        // 使用String拼接（低效）
        long startTime = System.currentTimeMillis();
        String str = "";
        for (int i = 0; i < 10000; i++) {
            str += i;  // 每次都创建新对象，效率低
        }
        long endTime = System.currentTimeMillis();
        System.out.println("   String拼接10000次耗时：" + (endTime - startTime) + "ms");
        
        // 使用StringBuilder拼接（高效）
        startTime = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb2.append(i);  // 在原对象上修改，效率高
        }
        endTime = System.currentTimeMillis();
        System.out.println("   StringBuilder拼接10000次耗时：" + (endTime - startTime) + "ms");
        
        System.out.println("\n========== 章节结束 ==========");
    }
}
