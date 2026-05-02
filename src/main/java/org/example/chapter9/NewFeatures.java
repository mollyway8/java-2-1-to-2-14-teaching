package org.example.chapter9;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 第2.9章 Java新特性
 * 
 * 本章学习目标：
 * 1. 掌握Java 8的Lambda表达式
 * 2. 掌握函数式接口
 * 3. 掌握Stream API的使用
 * 4. 了解方法引用
 * 5. 了解Java 9-17的新特性
 */

public class NewFeatures {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.9章 Java新特性 ==========");
        
        // ==================== 1. Lambda表达式（Java 8） ====================
        System.out.println("\n【1. Lambda表达式（Java 8引入）】");
        System.out.println("   Lambda表达式：简化匿名内部类的写法");
        System.out.println("   语法：(参数) -> { 方法体 }");
        System.out.println("   前提：接口必须是函数式接口（只有一个抽象方法）");
        
        // 1.1 传统写法 vs Lambda写法
        System.out.println("\n   (1) 传统匿名内部类写法：");
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("   传统方式：Hello World");
            }
        };
        new Thread(r1).start();
        
        System.out.println("\n   (2) Lambda写法：");
        Runnable r2 = () -> System.out.println("   Lambda方式：Hello World");
        new Thread(r2).start();
        
        // 1.2 Lambda简化写法
        System.out.println("\n   (3) Lambda的各种简化形式：");
        
        // 无参数
        Runnable r3 = () -> System.out.println("   无参数Lambda");
        
        // 一个参数（括号可省略）
        Consumer<String> c1 = s -> System.out.println("   消费：" + s);
        c1.accept("Hello");
        
        // 多个参数
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("   Lambda加法：3 + 5 = " + add.apply(3, 5));
        
        // 多行代码需要花括号
        BiFunction<Integer, Integer, Integer> max = (a, b) -> {
            System.out.println("   比较 " + a + " 和 " + b);
            return a > b ? a : b;
        };
        System.out.println("   Lambda求最大值：" + max.apply(10, 20));
        
        // ==================== 2. 函数式接口 ====================
        System.out.println("\n【2. 函数式接口】");
        System.out.println("   函数式接口：只有一个抽象方法的接口（可以有默认方法）");
        System.out.println("   @FunctionalInterface 注解用于标记函数式接口");
        System.out.println("   ");
        System.out.println("   Java常用函数式接口：");
        System.out.println("   - Predicate<T>：断言型，返回boolean");
        System.out.println("   - Function<T,R>：函数型，输入T，返回R");
        System.out.println("   - Consumer<T>：消费型，输入T，无返回");
        System.out.println("   - Supplier<T>：供给型，无输入，返回T");
        System.out.println("   - BiFunction<T,U,R>：两个输入，一个输出");
        
        // Predicate示例
        System.out.println("\n   (1) Predicate - 断言：");
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("   10是偶数吗？" + isEven.test(10));
        System.out.println("   7是偶数吗？" + isEven.test(7));
        
        // Function示例
        System.out.println("\n   (2) Function - 转换：");
        Function<String, Integer> strLen = s -> s.length();
        System.out.println("   'Hello'的长度：" + strLen.apply("Hello"));
        
        // Consumer示例
        System.out.println("\n   (3) Consumer - 消费：");
        Consumer<String> print = s -> System.out.println("   消费输出：" + s);
        print.accept("消费的数据");
        
        // Supplier示例
        System.out.println("\n   (4) Supplier - 供给：");
        Supplier<Double> randomSupplier = () -> Math.random();
        System.out.println("   生成随机数：" + randomSupplier.get());
        
        // ==================== 3. Stream API ====================
        System.out.println("\n【3. Stream API（流式处理）】");
        System.out.println("   Stream：对集合进行函数式风格的操作");
        System.out.println("   特点：不存储数据、不改变源数据、延迟执行");
        System.out.println("   ");
        System.out.println("   常用操作：");
        System.out.println("   - filter：过滤");
        System.out.println("   - map：映射/转换");
        System.out.println("   - sorted：排序");
        System.out.println("   - limit：限制数量");
        System.out.println("   - collect：收集结果");
        System.out.println("   - forEach：遍历");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("\n   原列表：" + numbers);
        
        // 过滤偶数
        System.out.println("\n   (1) 过滤偶数：");
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("   偶数：" + evens);
        
        // 映射：每个数乘以2
        System.out.println("\n   (2) 映射：每个数乘以2：");
        List<Integer> doubled = numbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());
        System.out.println("   结果：" + doubled);
        
        // 排序
        System.out.println("\n   (3) 排序：");
        List<Integer> unsorted = Arrays.asList(5, 2, 8, 1, 9);
        List<Integer> sorted = unsorted.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("   升序：" + sorted);
        
        // 降序
        List<Integer> descSorted = unsorted.stream()
                .sorted((a, b) -> b - a)
                .collect(Collectors.toList());
        System.out.println("   降序：" + descSorted);
        
        // 综合操作
        System.out.println("\n   (4) 综合示例：从1-10中筛选偶数，乘以2，取前3个：");
        List<Integer> result = numbers.stream()
                .filter(n -> n % 2 == 0)  // 过滤偶数
                .map(n -> n * 2)          // 乘以2
                .limit(3)                 // 取前3个
                .collect(Collectors.toList());
        System.out.println("   结果：" + result);
        
        // 统计
        System.out.println("\n   (5) 统计操作：");
        IntSummaryStatistics stats = numbers.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();
        System.out.println("   最大值：" + stats.getMax());
        System.out.println("   最小值：" + stats.getMin());
        System.out.println("   平均值：" + stats.getAverage());
        System.out.println("   总和：" + stats.getSum());
        
        // ==================== 4. 方法引用 ====================
        System.out.println("\n【4. 方法引用（::）】");
        System.out.println("   方法引用：进一步简化Lambda表达式");
        System.out.println("   语法：类名::方法名 或 对象::方法名");
        System.out.println("   ");
        System.out.println("   四种形式：");
        System.out.println("   - 静态方法引用：ClassName::staticMethod");
        System.out.println("   - 实例方法引用：instance::method");
        System.out.println("   - 类方法引用：ClassName::method");
        System.out.println("   - 构造器引用：ClassName::new");
        
        // 静态方法引用
        System.out.println("\n   (1) 静态方法引用：");
        Function<String, Integer> parseInt = Integer::parseInt;
        System.out.println("   '123'转整数：" + parseInt.apply("123"));
        
        // 实例方法引用
        System.out.println("\n   (2) 实例方法引用：");
        String str = "Hello";
        Supplier<Integer> lengthSupplier = str::length;
        System.out.println("   'Hello'的长度：" + lengthSupplier.get());
        
        // 类方法引用
        System.out.println("\n   (3) 类方法引用：");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.forEach(System.out::println);
        
        // 构造器引用
        System.out.println("\n   (4) 构造器引用：");
        Supplier<ArrayList> listSupplier = ArrayList::new;
        List<String> newList = listSupplier.get();
        newList.add("测试");
        System.out.println("   新列表：" + newList);
        
        // ==================== 5. 接口默认方法和静态方法（Java 8） ====================
        System.out.println("\n【5. 接口默认方法和静态方法（Java 8）】");
        System.out.println("   默认方法：用default修饰，有方法体，实现类可重写");
        System.out.println("   静态方法：用static修饰，接口直接调用");
        
        MyInterface obj = new MyInterfaceImpl();
        obj.normalMethod();
        obj.defaultMethod();
        MyInterface.staticMethod();
        
        // ==================== 6. Optional类（Java 8） ====================
        System.out.println("\n【6. Optional类 - 避免空指针】");
        System.out.println("   Optional：容器对象，可能包含null或非null值");
        
        // 创建Optional
        Optional<String> opt1 = Optional.of("Hello");
        Optional<String> opt2 = Optional.ofNullable(null);  // 允许null
        Optional<String> opt3 = Optional.empty();
        
        System.out.println("\n   (1) 判断是否有值：");
        System.out.println("   opt1有值吗？" + opt1.isPresent());
        System.out.println("   opt2有值吗？" + opt2.isPresent());
        
        System.out.println("\n   (2) 获取值：");
        System.out.println("   opt1.get()：" + opt1.get());
        System.out.println("   opt2.orElse('默认值')：" + opt2.orElse("默认值"));
        
        System.out.println("\n   (3) 如果有值则执行：");
        opt1.ifPresent(s -> System.out.println("   值为：" + s));
        
        // ==================== 7. 新日期时间API（Java 8） ====================
        System.out.println("\n【7. 新日期时间API（已在第2.8章介绍）】");
        System.out.println("   LocalDate、LocalTime、LocalDateTime");
        System.out.println("   DateTimeFormatter、Duration、Period");
        
        // ==================== 8. Java 9-17 重要新特性概述 ====================
        System.out.println("\n【8. Java 9-17 重要新特性】");
        System.out.println("   Java 9：");
        System.out.println("   - 模块化系统（Jigsaw）");
        System.out.println("   - 接口私有方法");
        System.out.println("   - Stream API增强（takeWhile, dropWhile）");
        System.out.println("   ");
        System.out.println("   Java 10：");
        System.out.println("   - var关键字（局部变量类型推断）");
        System.out.println("   ");
        System.out.println("   Java 11：");
        System.out.println("   - 新的HTTP客户端（标准版）");
        System.out.println("   - String、Optional等API增强");
        System.out.println("   ");
        System.out.println("   Java 14：");
        System.out.println("   - instanceof模式匹配（预览）");
        System.out.println("   ");
        System.out.println("   Java 16：");
        System.out.println("   - instanceof模式匹配（正式）");
        System.out.println("   ");
        System.out.println("   Java 17（LTS）：");
        System.out.println("   - 密封类（Sealed Classes）");
        System.out.println("   - 增强的伪随机数生成器");
        
        // var示例（Java 10+）
        System.out.println("\n   var关键字示例：");
        var message = "Hello Java";  // 编译器推断类型为String
        var number = 123;            // 推断为int
        var list = new ArrayList<String>();  // 推断为ArrayList<String>
        System.out.println("   var message = " + message + "（类型：String）");
        System.out.println("   var number = " + number + "（类型：int）");
        System.out.println("   var list类型：" + list.getClass().getSimpleName());
        
        // ==================== 9. 文本块（Java 13+） ====================
        System.out.println("\n【9. 文本块（Java 13+ 预览，Java 15+ 正式）】");
        System.out.println("   用于编写多行字符串，类似Python的三引号");
        
        // 传统方式
        String jsonOld = "{\n" +
                         "  \"name\": \"张三\",\n" +
                         "  \"age\": 25\n" +
                         "}";
        
        // 文本块方式（Java 15+）
        /*
        String jsonNew = """
                         {
                           "name": "张三",
                           "age": 25
                         }
                         """;
        System.out.println("   文本块JSON：" + jsonNew);
        */
        System.out.println("   传统JSON字符串：" + jsonOld.replace("\n", "\\n"));
        
        System.out.println("\n========== 章节结束 ==========");
    }
}

// ==================== 辅助接口和类 ====================

/**
 * 测试用的函数式接口
 */
@FunctionalInterface
interface MyInterface {
    void normalMethod();  // 抽象方法
    
    default void defaultMethod() {  // 默认方法
        System.out.println("   这是默认方法");
    }
    
    static void staticMethod() {  // 静态方法
        System.out.println("   这是静态方法");
    }
}

class MyInterfaceImpl implements MyInterface {
    @Override
    public void normalMethod() {
        System.out.println("   这是实现的方法");
    }
}
