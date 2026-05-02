package org.example.chapter2;

/**
 * 第2.2章 Java语法基础
 * 
 * 本章学习目标：
 * 1. 掌握Java的基本语法结构
 * 2. 理解数据类型和变量
 * 3. 掌握运算符的使用
 * 4. 理解流程控制语句
 * 5. 掌握方法和变量的作用域
 */

public class JavaSyntaxBasics {
    
    // 类变量（静态变量）
    static int classVariable = 100;
    
    // 实例变量
    int instanceVariable = 200;
    
    public static void main(String[] args) {
        System.out.println("========== 第2.2章 Java语法基础 ==========");
        
        // 1. 标识符和关键字
        System.out.println("\n1. 标识符和关键字");
        System.out.println("   标识符规则：字母、数字、_、$组成，不能以数字开头");
        System.out.println("   关键字：Java保留的特殊含义的单词，如class、public、static等");
        
        // 合法的标识符示例
        int _validIdentifier = 10;
        int $anotherValid = 20;
        int valid123 = 30;
        System.out.println("   合法标识符示例：_validIdentifier=" + _validIdentifier + 
                          ", $anotherValid=" + $anotherValid + ", valid123=" + valid123);
        
        // 2. 数据类型
        System.out.println("\n2. Java数据类型（两大类）");
        
        // 2.1 基本数据类型（8种）
        System.out.println("   (1) 基本数据类型（Primitive Types）");
        
        // 整数类型
        byte b = 127;              // 1字节 -128~127
        short s = 32767;           // 2字节 -32768~32767
        int i = 2147483647;        // 4字节 -21亿~21亿
        long l = 9223372036854775807L; // 8字节，需要加L后缀
        
        // 浮点类型
        float f = 3.14f;           // 4字节，需要加f后缀
        double d = 3.141592653589793; // 8字节
        
        // 字符类型
        char c = 'A';              // 2字节，Unicode编码
        char c2 = '\u0041';        // Unicode表示，也是'A'
        
        // 布尔类型
        boolean bool = true;       // 只有true和false
        
        System.out.println("   整数类型：byte=" + b + ", short=" + s + ", int=" + i + ", long=" + l);
        System.out.println("   浮点类型：float=" + f + ", double=" + d);
        System.out.println("   字符类型：char=" + c + ", Unicode char=" + c2);
        System.out.println("   布尔类型：boolean=" + bool);
        
        // 2.2 引用数据类型
        System.out.println("\n   (2) 引用数据类型（Reference Types）");
        String str = "Hello Java";  // 字符串是引用类型
        int[] arr = {1, 2, 3};     // 数组是引用类型
        System.out.println("   字符串：" + str);
        System.out.println("   数组引用：" + arr + "（这是数组对象的地址）");
        
        // 3. 变量和常量
        System.out.println("\n3. 变量和常量");
        
        // 变量声明和初始化
        int age = 25;              // 声明并初始化
        String name;               // 先声明
        name = "张三";             // 后赋值
        System.out.println("   变量：name=" + name + ", age=" + age);
        
        // 常量（final修饰）
        final double PI = 3.14159; // 常量，不可修改
        final int MAX_SIZE = 100;
        System.out.println("   常量：PI=" + PI + ", MAX_SIZE=" + MAX_SIZE);
        
        // 4. 运算符
        System.out.println("\n4. 运算符详解");
        
        // 4.1 算术运算符
        System.out.println("   (1) 算术运算符：+ - * / % ++ --");
        int a = 10, b_val = 3;
        System.out.println("   a=" + a + ", b=" + b_val);
        System.out.println("   a + b = " + (a + b_val));
        System.out.println("   a - b = " + (a - b_val));
        System.out.println("   a * b = " + (a * b_val));
        System.out.println("   a / b = " + (a / b_val));  // 整数除法，舍去小数
        System.out.println("   a % b = " + (a % b_val));  // 取余
        
        // 自增自减
        int x = 5;
        System.out.println("   x=" + x + ", x++后x=" + (x++) + "，现在x=" + x);
        x = 5;
        System.out.println("   x=" + x + ", ++x后x=" + (++x) + "，现在x=" + x);
        
        // 4.2 关系运算符
        System.out.println("\n   (2) 关系运算符：> < >= <= == !=");
        System.out.println("   a > b: " + (a > b_val));
        System.out.println("   a == b: " + (a == b_val));
        System.out.println("   a != b: " + (a != b_val));
        
        // 4.3 逻辑运算符
        System.out.println("\n   (3) 逻辑运算符：&& || !");
        boolean p = true, q = false;
        System.out.println("   p=" + p + ", q=" + q);
        System.out.println("   p && q: " + (p && q));  // 短路与
        System.out.println("   p || q: " + (p || q));  // 短路或
        System.out.println("   !p: " + (!p));
        
        // 4.4 赋值运算符
        System.out.println("\n   (4) 赋值运算符：= += -= *= /= %=");
        int num = 10;
        num += 5;  // 等价于 num = num + 5
        System.out.println("   num += 5后: " + num);
        num *= 2;  // 等价于 num = num * 2
        System.out.println("   num *= 2后: " + num);
        
        // 4.5 三元运算符
        System.out.println("\n   (5) 三元运算符：条件 ? 值1 : 值2");
        int score = 85;
        String grade = score >= 60 ? "及格" : "不及格";
        System.out.println("   分数：" + score + "，等级：" + grade);
        
        // 5. 流程控制
        System.out.println("\n5. 流程控制语句");
        
        // 5.1 条件语句 if-else
        System.out.println("\n   (1) if-else条件语句");
        int temperature = 28;
        if (temperature > 35) {
            System.out.println("   天气很热，注意防暑！");
        } else if (temperature > 25) {
            System.out.println("   天气温暖，适合外出");
        } else if (temperature > 15) {
            System.out.println("   天气凉爽，多穿衣服");
        } else {
            System.out.println("   天气寒冷，注意保暖！");
        }
        
        // 5.2 switch语句
        System.out.println("\n   (2) switch多分支语句");
        int dayOfWeek = 3;
        switch (dayOfWeek) {
            case 1:
                System.out.println("   星期一：开始工作");
                break;
            case 2:
                System.out.println("   星期二：继续工作");
                break;
            case 3:
                System.out.println("   星期三：中期了");
                break;
            case 4:
                System.out.println("   星期四：快周末了");
                break;
            case 5:
                System.out.println("   星期五：最后一天");
                break;
            default:
                System.out.println("   周末：休息日");
        }
        
        // 5.3 循环语句
        System.out.println("\n   (3) 循环语句");
        
        // for循环
        System.out.println("   for循环示例（1到5求和）：");
        int sum = 0;
        for (int j = 1; j <= 5; j++) {
            sum += j;
            System.out.println("   当前j=" + j + ", sum=" + sum);
        }
        System.out.println("   总和：" + sum);
        
        // while循环
        System.out.println("\n   while循环示例（计算2的幂）：");
        int power = 1;
        int count = 0;
        while (count < 5) {
            System.out.println("   2^" + count + " = " + power);
            power *= 2;
            count++;
        }
        
        // do-while循环
        System.out.println("\n   do-while循环示例（至少执行一次）：");
        int num2 = 0;
        do {
            System.out.println("   执行一次，num2=" + num2);
            num2++;
        } while (num2 < 3);
        
        // 5.4 跳转语句
        System.out.println("\n   (4) 跳转语句：break, continue, return");
        System.out.println("   break示例（找到第一个能被7整除的数）：");
        for (int k = 1; k <= 20; k++) {
            if (k % 7 == 0) {
                System.out.println("   找到：" + k);
                break;  // 跳出循环
            }
        }
        
        System.out.println("   continue示例（打印奇数）：");
        for (int k = 1; k <= 10; k++) {
            if (k % 2 == 0) {
                continue;  // 跳过本次循环
            }
            System.out.println("   奇数：" + k);
        }
        
        // 6. 方法（函数）
        System.out.println("\n6. 方法（函数）定义和调用");
        
        // 调用方法
        int result = add(5, 3);
        System.out.println("   add(5, 3) = " + result);
        
        int max = max(10, 20);
        System.out.println("   max(10, 20) = " + max);
        
        // 调用重载方法
        double result2 = add(5.5, 3.3);
        System.out.println("   add(5.5, 3.3) = " + result2);
        
        // 7. 变量作用域
        System.out.println("\n7. 变量作用域");
        System.out.println("   类变量（static）：属于类，所有对象共享，classVariable=" + classVariable);
        
        JavaSyntaxBasics obj = new JavaSyntaxBasics();
        System.out.println("   实例变量：属于对象，instanceVariable=" + obj.instanceVariable);
        
        // 局部变量
        int localVar = 300;
        System.out.println("   局部变量：在方法内定义，localVar=" + localVar);
        
        // 8. 代码块和作用域
        System.out.println("\n8. 代码块示例");
        {
            int blockVar = 400;
            System.out.println("   代码块内变量：blockVar=" + blockVar);
        }
        // System.out.println(blockVar);  // 错误：blockVar超出作用域
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // 方法定义：计算两个整数的和
    public static int add(int a, int b) {
        return a + b;
    }
    
    // 方法重载：同名方法，参数类型不同
    public static double add(double a, double b) {
        return a + b;
    }
    
    // 方法定义：返回两个数中的较大值
    public static int max(int a, int b) {
        return a > b ? a : b;
    }
}
