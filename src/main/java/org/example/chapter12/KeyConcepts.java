package org.example.chapter12;

import java.lang.annotation.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * 第2.12章 Java重要知识点
 * 
 * 本章学习目标：
 * 1. 掌握反射机制
 * 2. 理解注解（Annotation）
 * 3. 掌握内部类（匿名内部类、Lambda）
 * 4. 理解equals和hashCode契约
 * 5. 掌握克隆（Cloneable）
 * 6. 理解transient、volatile等关键字
 * 7. 掌握Java的内存模型和垃圾回收
 */

public class KeyConcepts {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.12章 Java重要知识点 ==========");
        
        // ==================== 1. 反射（Reflection） ====================
        System.out.println("\n【1. 反射（Reflection）】");
        System.out.println("   反射：在运行时动态获取类信息、调用方法、访问字段");
        System.out.println("   核心类：Class、Constructor、Method、Field");
        System.out.println("   ");
        System.out.println("   应用场景：框架设计（Spring、MyBatis等）、动态代理");
        System.out.println("   缺点：性能开销、破坏封装");
        
        // 获取Class对象的三种方式
        System.out.println("\n   (1) 获取Class对象：");
        // 方式1：类名.class
        Class<String> cls1 = String.class;
        System.out.println("   String.class = " + cls1.getName());
        
        // 方式2：对象.getClass()
        String str = "Hello";
        Class<? extends String> cls2 = str.getClass();
        System.out.println("   \"Hello\".getClass() = " + cls2.getName());
        
        // 方式3：Class.forName()
        try {
            Class<?> cls3 = Class.forName("java.lang.String");
            System.out.println("   Class.forName(\"java.lang.String\") = " + cls3.getName());
        } catch (ClassNotFoundException e) {
            System.out.println("   类未找到：" + e.getMessage());
        }
        
        // 使用反射创建对象、调用方法
        System.out.println("\n   (2) 使用反射操作：");
        try {
            // 获取Person类的Class对象
            Class<?> personClass = Person.class;
            
            // 获取构造方法
            Constructor<?> constructor = personClass.getConstructor(String.class, int.class);
            Object person = constructor.newInstance("张三", 25);
            System.out.println("   反射创建对象：" + person);
            
            // 获取方法并调用
            Method setNameMethod = personClass.getMethod("setName", String.class);
            setNameMethod.invoke(person, "李四");
            
            Method getNameMethod = personClass.getMethod("getName");
            Object name = getNameMethod.invoke(person);
            System.out.println("   反射调用方法后getName：" + name);
            
            // 访问字段（需要设置为可访问）
            Field ageField = personClass.getDeclaredField("age");
            ageField.setAccessible(true);  // 私有字段需要设置可访问
            ageField.set(person, 30);
            System.out.println("   反射修改字段后age：" + ageField.get(person));
            
        } catch (Exception e) {
            System.out.println("   反射操作失败：" + e.getMessage());
        }
        
        // ==================== 2. 注解（Annotation） ====================
        System.out.println("\n【2. 注解（Annotation）】");
        System.out.println("   注解：为代码添加元数据（描述数据的数据）");
        System.out.println("   内置注解：@Override、@Deprecated、@SuppressWarnings");
        System.out.println("   元注解：@Retention、@Target、@Documented、@Inherited");
        System.out.println("   ");
        System.out.println("   自定义注解步骤：");
        System.out.println("   1. 使用@interface定义");
        System.out.println("   2. 使用元注解配置");
        System.out.println("   3. 通过反射读取注解");
        
        // 演示内置注解
        System.out.println("\n   (1) 内置注解示例：");
        MyClass myObj = new MyClass();
        myObj.oldMethod();  // 调用过时方法
        myObj.newMethod();
        
        // 演示自定义注解
        System.out.println("\n   (2) 自定义注解：");
        try {
            Class<?> cls = MyClass.class;
            if (cls.isAnnotationPresent(MyAnnotation.class)) {
                MyAnnotation annotation = cls.getAnnotation(MyAnnotation.class);
                System.out.println("   类注解value：" + annotation.value());
                System.out.println("   类注解count：" + annotation.count());
            }
        } catch (Exception e) {
            System.out.println("   读取注解失败：" + e.getMessage());
        }
        
        // ==================== 3. 内部类 ====================
        System.out.println("\n【3. 内部类】");
        System.out.println("   内部类：定义在类内部的类");
        System.out.println("   - 成员内部类：作为外部类的成员");
        System.out.println("   - 静态内部类：用static修饰");
        System.out.println("   - 局部内部类：定义在方法内");
        System.out.println("   - 匿名内部类：没有名字的内部类");
        
        // 匿名内部类示例
        System.out.println("\n   (1) 匿名内部类：");
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("   匿名内部类实现的run方法");
            }
        };
        new Thread(r).start();
        
        // Lambda表达式（匿名内部类的简化）
        System.out.println("\n   (2) Lambda表达式（替代匿名内部类）：");
        Runnable r2 = () -> System.out.println("   Lambda实现的run方法");
        new Thread(r2).start();
        
        // ==================== 4. equals和hashCode契约 ====================
        System.out.println("\n【4. equals和hashCode契约】");
        System.out.println("   重要规则：");
        System.out.println("   - 如果两个对象equals相等，hashCode必须相等");
        System.out.println("   - 如果两个对象hashCode相等，equals不一定相等");
        System.out.println("   - 重写equals必须重写hashCode");
        System.out.println("   ");
        System.out.println("   为什么？：HashMap、HashSet等集合依赖hashCode");
        
        // 演示
        System.out.println("\n   示例：");
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        System.out.println("   list包含'A'吗？" + list.contains("A"));
        System.out.println("   'A'的hashCode：" + "A".hashCode());
        System.out.println("   new String('A')的hashCode：" + new String("A").hashCode());
        System.out.println("   两者equals吗？" + "A".equals(new String("A")));
        
        // ==================== 5. 克隆（Cloneable） ====================
        System.out.println("\n【5. 克隆（Cloneable接口）】");
        System.out.println("   Cloneable：标记接口，表示对象可以被克隆");
        System.out.println("   clone()：创建并返回对象的一个副本");
        System.out.println("   ");
        System.out.println("   浅克隆：只复制基本类型和引用，不复制引用指向的对象");
        System.out.println("   深克隆：复制所有，包括引用指向的对象");
        
        System.out.println("\n   示例（浅克隆）：");
        CloneDemo original = new CloneDemo("原始对象", 100);
        try {
            CloneDemo cloned = (CloneDemo) original.clone();
            System.out.println("   原对象：" + original);
            System.out.println("   克隆对象：" + cloned);
            System.out.println("   是同一个对象吗？" + (original == cloned));
        } catch (CloneNotSupportedException e) {
            System.out.println("   克隆失败：" + e.getMessage());
        }
        
        // ==================== 6. transient关键字 ====================
        System.out.println("\n【6. transient关键字】");
        System.out.println("   transient：修饰字段，序列化时忽略该字段");
        System.out.println("   用途：敏感信息（密码等）不序列化");
        System.out.println("   ");
        System.out.println("   private transient String password;  // 序列化时跳过");
        
        // ==================== 7. volatile关键字 ====================
        System.out.println("\n【7. volatile关键字】");
        System.out.println("   volatile：保证变量的可见性，禁止指令重排");
        System.out.println("   用途：多线程中共享变量的同步");
        System.out.println("   注意：不保证原子性（i++不是原子操作）");
        System.out.println("   ");
        System.out.println("   private volatile boolean flag = false;");
        
        // ==================== 8. 值传递 vs 引用传递 ====================
        System.out.println("\n【8. Java只有值传递！】");
        System.out.println("   重要结论：Java只有值传递，没有引用传递");
        System.out.println("   - 基本类型：传递值的拷贝");
        System.out.println("   - 引用类型：传递引用的拷贝（地址值的拷贝）");
        
        System.out.println("\n   示例：");
        int num = 10;
        modifyPrimitive(num);
        System.out.println("   基本类型修改后：" + num);  // 还是10
        
        Person p = new Person("张三", 25);
        modifyReference(p);
        System.out.println("   引用类型修改后name：" + p.name);  // 变成李四
        
        // ==================== 9. 字符串常量池 ====================
        System.out.println("\n【9. 字符串常量池（String Pool）】");
        System.out.println("   JVM内存区域：字符串常量池（方法区/元空间）");
        System.out.println("   ");
        System.out.println("   String s1 = \"abc\";  // 去常量池找，没有就创建");
        System.out.println("   String s2 = \"abc\";  // 常量池已有，直接引用");
        System.out.println("   String s3 = new String(\"abc\");  // 在堆中创建新对象");
        System.out.println("   ");
        System.out.println("   s1 == s2 → true（同一对象）");
        System.out.println("   s1 == s3 → false（不同对象）");
        
        String s1 = "abc";
        String s2 = "abc";
        String s3 = new String("abc");
        System.out.println("\n   验证：");
        System.out.println("   s1 == s2: " + (s1 == s2));
        System.out.println("   s1 == s3: " + (s1 == s3));
        System.out.println("   s1.equals(s3): " + s1.equals(s3));
        
        // ==================== 10. 垃圾回收（GC）简述 ====================
        System.out.println("\n【10. 垃圾回收（GC）简述】");
        System.out.println("   GC：自动管理内存，回收不再使用的对象");
        System.out.println("   ");
        System.out.println("   判断对象可回收的算法：");
        System.out.println("   - 引用计数法（Python用，Java不用）");
        System.out.println("   - 可达性分析（Java用）：从GC Roots开始搜索");
        System.out.println("   ");
        System.out.println("   GC Roots包括：");
        System.out.println("   - 虚拟机栈中引用的对象");
        System.out.println("   - 方法区中静态属性引用的对象");
        System.out.println("   - 方法区中常量引用的对象");
        System.out.println("   - 本地方法栈中JNI引用的对象");
        System.out.println("   ");
        System.out.println("   常见垃圾回收算法：");
        System.out.println("   - 标记-清除：标记然后清除（有碎片）");
        System.out.println("   - 标记-整理：标记后整理（无碎片，慢）");
        System.out.println("   - 复制算法：两块内存复制（快，浪费空间）");
        System.out.println("   - 分代收集：新生代（复制）、老年代（标记-整理）");
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // 修改基本类型（不会改变原值）
    public static void modifyPrimitive(int value) {
        value = 20;  // 修改的是拷贝
    }
    
    // 修改引用类型（会修改对象内容）
    public static void modifyReference(Person p) {
        p.name = "李四";  // 修改的是同一个对象
    }
    
    // ==================== 辅助类 ====================
    static class Person {
        String name;
        int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }
    
    // 实现Cloneable接口的类
    static class CloneDemo implements Cloneable {
        private String name;
        private int value;
        
        public CloneDemo(String name, int value) {
            this.name = name;
            this.value = value;
        }
        
        @Override
        protected Object clone() throws CloneNotSupportedException {
            return super.clone();  // 浅克隆
        }
        
        @Override
        public String toString() {
            return "CloneDemo{name='" + name + "', value=" + value + "}";
        }
    }
}

// ==================== 自定义注解 ====================
@Retention(RetentionPolicy.RUNTIME)  // 运行时保留
@Target(ElementType.TYPE)            // 只能用于类
@interface MyAnnotation {
    String value() default "默认值";
    int count() default 1;
}

// 使用自定义注解
@MyAnnotation(value = "测试类", count = 5)
class MyClass {
    
    @Deprecated
    public void oldMethod() {
        System.out.println("   这是过时的方法（@Deprecated）");
    }
    
    public void newMethod() {
        System.out.println("   这是新的方法");
    }
}
