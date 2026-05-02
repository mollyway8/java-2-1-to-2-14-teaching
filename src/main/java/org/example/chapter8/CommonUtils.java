package org.example.chapter8;

import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.regex.Pattern;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * 第2.8章 常用工具类
 * 
 * 本章学习目标：
 * 1. 掌握Object类的方法
 * 2. 掌握String、StringBuffer、StringBuilder的使用
 * 3. 掌握包装类（Wrapper Class）的使用
 * 4. 掌握日期时间API（Date、Calendar、LocalDateTime）
 * 5. 掌握Math、Random、BigDecimal等工具类
 * 6. 了解正则表达式
 */

public class CommonUtils {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.8章 常用工具类 ==========");
        
        // ==================== 1. Object类 ====================
        System.out.println("\n【1. Object类 - 所有类的父类】");
        System.out.println("   Object是所有类的根类，所有类都直接或间接继承Object");
        System.out.println("   ");
        System.out.println("   常用方法：");
        System.out.println("   - toString()：返回对象字符串表示");
        System.out.println("   - equals()：比较对象是否相等");
        System.out.println("   - hashCode()：返回对象哈希值");
        System.out.println("   - getClass()：获取对象的运行时类");
        System.out.println("   - clone()：克隆对象（需实现Cloneable接口）");
        System.out.println("   - finalize()：垃圾回收前调用（已废弃）");
        
        // toString()示例
        Person person = new Person("张三", 25);
        System.out.println("\n   toString()示例：");
        System.out.println("   默认toString：" + person);  // 调用toString()
        System.out.println("   getClass()：" + person.getClass().getName());
        System.out.println("   hashCode()：" + person.hashCode());
        
        // equals()和hashCode()
        Person person2 = new Person("张三", 25);
        System.out.println("\n   equals()比较：");
        System.out.println("   person == person2（引用比较）：" + (person == person2));
        System.out.println("   person.equals(person2)（内容比较）：" + person.equals(person2));
        
        // ==================== 2. 包装类 ====================
        System.out.println("\n【2. 包装类（Wrapper Class）】");
        System.out.println("   基本类型 → 包装类（装箱）");
        System.out.println("   包装类 → 基本类型（拆箱）");
        System.out.println("   ");
        System.out.println("   对应关系：");
        System.out.println("   byte → Byte    short → Short    int → Integer");
        System.out.println("   long → Long    float → Float    double → Double");
        System.out.println("   char → Character    boolean → Boolean");
        
        // 装箱和拆箱
        System.out.println("\n   (1) 自动装箱和拆箱（Java 5+）：");
        Integer intObj = 100;  // 自动装箱：int → Integer
        int intVal = intObj;   // 自动拆箱：Integer → int
        System.out.println("   自动装箱：Integer intObj = 100 → " + intObj);
        System.out.println("   自动拆箱：int intVal = intObj → " + intVal);
        
        // 包装类常用方法
        System.out.println("\n   (2) 包装类常用方法：");
        System.out.println("   Integer.parseInt(\"123\") = " + Integer.parseInt("123"));
        System.out.println("   Integer.valueOf(\"456\") = " + Integer.valueOf("456"));
        System.out.println("   Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("   Integer.MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println("   Integer.toBinaryString(10) = " + Integer.toBinaryString(10));
        System.out.println("   Integer.toHexString(255) = " + Integer.toHexString(255));
        
        // 注意事项
        System.out.println("\n   (3) 注意事项：");
        Integer a = 127;
        Integer b = 127;
        Integer c = 128;
        Integer d = 128;
        System.out.println("   Integer a=127, b=127, a==b: " + (a == b));  // true（缓存）
        System.out.println("   Integer c=128, d=128, c==d: " + (c == d));  // false（超出缓存范围）
        System.out.println("   说明：Integer缓存范围-128~127，超出会new新对象");
        
        // ==================== 3. 日期时间API ====================
        System.out.println("\n【3. 日期时间API】");
        
        // 3.1 传统日期API（Date、Calendar）
        System.out.println("\n   (1) 传统API - Date类（大部分方法已废弃）：");
        Date date = new Date();
        System.out.println("   new Date()：" + date);
        System.out.println("   getTime()：" + date.getTime() + "（毫秒时间戳）");
        
        // SimpleDateFormat格式化
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println("   格式化后：" + sdf.format(date));
        
        // 解析字符串为日期
        try {
            Date parsedDate = sdf.parse("2024-12-25 10:30:00");
            System.out.println("   解析字符串：" + parsedDate);
        } catch (Exception e) {
            System.out.println("   解析失败：" + e.getMessage());
        }
        
        // Calendar类
        System.out.println("\n   (2) Calendar类（抽象类）：");
        Calendar calendar = Calendar.getInstance();
        System.out.println("   当前时间：" + sdf.format(calendar.getTime()));
        System.out.println("   年：" + calendar.get(Calendar.YEAR));
        System.out.println("   月：" + (calendar.get(Calendar.MONTH) + 1));  // 月份从0开始
        System.out.println("   日：" + calendar.get(Calendar.DAY_OF_MONTH));
        
        // 3.2 新日期API（Java 8+）
        System.out.println("\n   (3) Java 8+ 新日期时间API（推荐）：");
        System.out.println("   LocalDate：日期（年月日）");
        System.out.println("   LocalTime：时间（时分秒）");
        System.out.println("   LocalDateTime：日期时间");
        System.out.println("   ZonedDateTime：带时区的日期时间");
        
        // LocalDate
        LocalDate today = LocalDate.now();
        System.out.println("\n   LocalDate.now()：" + today);
        System.out.println("   年：" + today.getYear() + "，月：" + today.getMonthValue() + "，日：" + today.getDayOfMonth());
        
        // LocalTime
        LocalTime now = LocalTime.now();
        System.out.println("   LocalTime.now()：" + now);
        
        // LocalDateTime
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("   LocalDateTime.now()：" + dateTime);
        
        // 格式化
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH时mm分ss秒");
        System.out.println("   格式化：" + dateTime.format(formatter));
        
        // 日期计算
        System.out.println("\n   日期计算：");
        LocalDate future = today.plusDays(7);
        System.out.println("   7天后：" + future);
        LocalDate past = today.minusMonths(1);
        System.out.println("   1个月前：" + past);
        
        // 日期比较
        System.out.println("   today是否在future之前：" + today.isBefore(future));
        System.out.println("   两个日期相差天数：" + ChronoUnit.DAYS.between(today, future));
        
        // ==================== 4. Math类 ====================
        System.out.println("\n【4. Math类 - 数学运算】");
        System.out.println("   Math类包含常用的数学运算方法，都是静态方法");
        
        System.out.println("\n   (1) 基本运算：");
        System.out.println("   Math.abs(-10) = " + Math.abs(-10));
        System.out.println("   Math.max(10, 20) = " + Math.max(10, 20));
        System.out.println("   Math.min(10, 20) = " + Math.min(10, 20));
        System.out.println("   Math.pow(2, 10) = " + Math.pow(2, 10) + "（2的10次方）");
        System.out.println("   Math.sqrt(16) = " + Math.sqrt(16) + "（平方根）");
        
        System.out.println("\n   (2) 取整运算：");
        System.out.println("   Math.ceil(3.2) = " + Math.ceil(3.2) + "（向上取整）");
        System.out.println("   Math.floor(3.8) = " + Math.floor(3.8) + "（向下取整）");
        System.out.println("   Math.round(3.5) = " + Math.round(3.5) + "（四舍五入）");
        System.out.println("   Math.round(3.4) = " + Math.round(3.4));
        
        System.out.println("\n   (3) 随机数：");
        System.out.println("   Math.random() = " + Math.random() + "（[0,1)之间的随机数）");
        System.out.println("   生成1~100的随机数：" + (int)(Math.random() * 100 + 1));
        
        System.out.println("\n   (4) 三角函数：");
        System.out.println("   Math.PI = " + Math.PI);
        System.out.println("   Math.sin(Math.PI/2) = " + Math.sin(Math.PI/2));
        
        // ==================== 5. Random类 ====================
        System.out.println("\n【5. Random类 - 生成随机数】");
        Random random = new Random();
        System.out.println("   random.nextInt()：" + random.nextInt());
        System.out.println("   random.nextInt(100)（0~99）：" + random.nextInt(100));
        System.out.println("   random.nextDouble()：" + random.nextDouble());
        System.out.println("   random.nextBoolean()：" + random.nextBoolean());
        
        // 生成指定范围的随机数
        int min = 50, max = 100;
        int num = random.nextInt(max - min + 1) + min;
        System.out.println("   生成" + min + "~" + max + "的随机数：" + num);
        
        // ==================== 6. BigDecimal ====================
        System.out.println("\n【6. BigDecimal - 精确计算】");
        System.out.println("   用于精确的浮点数计算，特别是金融计算");
        
        // 浮点数精度问题
        System.out.println("\n   (1) 浮点数精度问题：");
        System.out.println("   0.1 + 0.2 = " + (0.1 + 0.2));  // 不精确
        System.out.println("   1.0 - 0.9 = " + (1.0 - 0.9));  // 不精确
        
        // BigDecimal解决精度问题
        System.out.println("\n   (2) BigDecimal精确计算：");
        BigDecimal bd1 = new BigDecimal("0.1");
        BigDecimal bd2 = new BigDecimal("0.2");
        System.out.println("   0.1 + 0.2 = " + bd1.add(bd2));
        
        BigDecimal bd3 = new BigDecimal("1.0");
        BigDecimal bd4 = new BigDecimal("0.9");
        System.out.println("   1.0 - 0.9 = " + bd3.subtract(bd4));
        
        // BigDecimal常用方法
        System.out.println("\n   (3) BigDecimal常用方法：");
        BigDecimal price = new BigDecimal("19.99");
        BigDecimal quantity = new BigDecimal("3");
        BigDecimal total = price.multiply(quantity);
        System.out.println("   单价19.99 × 数量3 = " + total);
        
        // 设置精度和舍入模式
        BigDecimal result = new BigDecimal("10").divide(new BigDecimal("3"), 2, BigDecimal.ROUND_HALF_UP);
        System.out.println("   10 ÷ 3 保留2位小数（四舍五入）：" + result);
        
        // ==================== 7. BigInteger ====================
        System.out.println("\n【7. BigInteger - 大整数】");
        System.out.println("   可以表示任意精度的整数");
        
        BigInteger big1 = new BigInteger("12345678901234567890");
        BigInteger big2 = new BigInteger("98765432109876543210");
        System.out.println("   big1 = " + big1);
        System.out.println("   big2 = " + big2);
        System.out.println("   big1 + big2 = " + big1.add(big2));
        System.out.println("   big2 - big1 = " + big2.subtract(big1));
        System.out.println("   big1 × big2 = " + big1.multiply(big2));
        
        // ==================== 8. 正则表达式 ====================
        System.out.println("\n【8. 正则表达式（Regex）】");
        System.out.println("   用于字符串匹配、查找、替换");
        
        // 验证邮箱
        System.out.println("\n   (1) 验证邮箱格式：");
        String email = "test@example.com";
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        System.out.println("   邮箱：" + email);
        System.out.println("   是否合法：" + Pattern.matches(emailRegex, email));
        
        // 验证手机号
        System.out.println("\n   (2) 验证手机号（11位数字）：");
        String phone = "13812345678";
        String phoneRegex = "^1[3-9]\\d{9}$";
        System.out.println("   手机号：" + phone);
        System.out.println("   是否合法：" + phone.matches(phoneRegex));
        
        // String中使用正则
        System.out.println("\n   (3) String类中的正则方法：");
        String text = "Hello123World456";
        System.out.println("   原字符串：" + text);
        System.out.println("   替换所有数字：" + text.replaceAll("\\d", "*"));
        System.out.println("   按数字分割：" + Arrays.toString(text.split("\\d+")));
        
        // ==================== 9. System类 ====================
        System.out.println("\n【9. System类】");
        System.out.println("   System类包含系统相关的工具方法");
        System.out.println("   System.currentTimeMillis()：" + System.currentTimeMillis() + "（毫秒时间戳）");
        System.out.println("   System.nanoTime()：" + System.nanoTime() + "（纳秒，用于计时）");
        System.out.println("   System.getProperty('java.version')：" + System.getProperty("java.version"));
        System.out.println("   System.getenv('PATH')：" + (System.getenv("PATH") != null ? "已设置" : "未设置"));
        
        // 数组复制
        int[] src = {1, 2, 3, 4, 5};
        int[] dest = new int[5];
        System.arraycopy(src, 0, dest, 0, src.length);
        System.out.println("   System.arraycopy()复制数组：" + Arrays.toString(dest));
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // ==================== 辅助类 ====================
    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Person person = (Person) obj;
            return age == person.age && Objects.equals(name, person.name);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }
}
