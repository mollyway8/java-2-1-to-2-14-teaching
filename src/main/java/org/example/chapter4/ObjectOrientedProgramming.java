package org.example.chapter4;

import java.util.Objects;

/**
 * 第2.4章 面向对象编程（OOP）
 * 
 * 本章学习目标：
 * 1. 理解面向对象编程的核心思想
 * 2. 掌握类和对象的概念及使用
 * 3. 理解封装、继承、多态三大特性
 * 4. 掌握抽象类、接口的使用
 * 5. 理解方法重写和方法重载
 * 6. 掌握构造方法、static、final等关键字
 */

public class ObjectOrientedProgramming {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.4章 面向对象编程 ==========");
        
        // ==================== 1. 类和对象 ====================
        System.out.println("\n【1. 类和对象】");
        System.out.println("   类（Class）：对象的模板/蓝图，定义属性和行为");
        System.out.println("   对象（Object）：类的实例，具体的实体");
        
        // 创建对象（实例化）
        System.out.println("\n   创建Person类的对象：");
        Person person1 = new Person("张三", 25);
        person1.introduce();
        person1.celebrateBirthday();
        person1.introduce();
        
        Person person2 = new Person("李四", 30);
        person2.introduce();
        
        System.out.println("\n   person1和person2是不同的对象，内存地址不同");
        System.out.println("   person1: " + System.identityHashCode(person1));
        System.out.println("   person2: " + System.identityHashCode(person2));
        
        // ==================== 2. 封装 ====================
        System.out.println("\n【2. 封装（Encapsulation）】");
        System.out.println("   封装：隐藏内部实现细节，对外提供公共访问方式");
        System.out.println("   实现：private属性 + public方法（getter/setter）");
        
        Student student = new Student();
        // student.name = "王五";  // 错误：name是private的，不能直接访问
        student.setName("王五");  // 通过setter方法设置
        student.setAge(20);
        student.setScore(95.5);
        
        System.out.println("\n   通过getter方法获取：");
        System.out.println("   姓名：" + student.getName());
        System.out.println("   年龄：" + student.getAge());
        System.out.println("   成绩：" + student.getScore());
        
        // 封装的验证
        student.setAge(-5);  // 非法年龄，会被setter方法拦截
        System.out.println("   尝试设置非法年龄-5后，实际年龄：" + student.getAge());
        
        // ==================== 3. 继承 ====================
        System.out.println("\n【3. 继承（Inheritance）】");
        System.out.println("   继承：子类继承父类的属性和方法，实现代码复用");
        System.out.println("   关键字：extends");
        System.out.println("   Java只支持单继承（一个类只能有一个直接父类）");
        
        System.out.println("\n   创建Dog对象（继承自Animal）：");
        Dog dog = new Dog("旺财", 3, "金毛");
        dog.introduce();  // 继承自父类
        dog.bark();       // 子类特有方法
        dog.eat();        // 重写父类方法
        
        System.out.println("\n   创建Cat对象（继承自Animal）：");
        Cat cat = new Cat("咪咪", 2);
        cat.introduce();
        cat.meow();
        cat.eat();
        
        // ==================== 4. 多态 ====================
        System.out.println("\n【4. 多态（Polymorphism）】");
        System.out.println("   多态：同一行为具有多个不同表现形式");
        System.out.println("   前提：继承 + 方法重写 + 父类引用指向子类对象");
        
        // 父类引用指向子类对象
        Animal animal1 = new Dog("阿黄", 4, "土狗");
        Animal animal2 = new Cat("小花", 1);
        
        System.out.println("\n   使用父类引用调用方法：");
        animal1.eat();  // 实际调用的是Dog类的eat方法
        animal2.eat();  // 实际调用的是Cat类的eat方法
        
        System.out.println("\n   多态的优势：统一处理不同类型的对象");
        Animal[] animals = {dog, cat, animal1, animal2};
        System.out.println("   遍历动物数组，调用各自的方法：");
        for (Animal animal : animals) {
            animal.eat();  // 每个动物有自己的实现
        }
        
        // ==================== 5. 方法重载和方法重写 ====================
        System.out.println("\n【5. 方法重载（Overload）vs 方法重写（Override）】");
        
        System.out.println("\n   (1) 方法重载（同一类中，方法名相同，参数不同）：");
        Calculator calc = new Calculator();
        System.out.println("   calc.add(1, 2) = " + calc.add(1, 2));
        System.out.println("   calc.add(1.5, 2.5) = " + calc.add(1.5, 2.5));
        System.out.println("   calc.add(1, 2, 3) = " + calc.add(1, 2, 3));
        
        System.out.println("\n   (2) 方法重写（子类重写父类方法，方法签名相同）：");
        System.out.println("   见Dog和Cat类重写Animal的eat方法示例");
        
        // ==================== 6. 构造方法 ====================
        System.out.println("\n【6. 构造方法（Constructor）】");
        System.out.println("   特点：方法名与类名相同，无返回值，用于初始化对象");
        System.out.println("   如果没有定义构造方法，编译器会提供默认无参构造");
        
        System.out.println("\n   使用不同构造方法创建对象：");
        Person p1 = new Person();  // 无参构造
        p1.introduce();
        
        Person p2 = new Person("赵六", 28);  // 有参构造
        p2.introduce();
        
        // ==================== 7. static关键字 ====================
        System.out.println("\n【7. static关键字】");
        System.out.println("   static修饰的属于类，不属于对象");
        System.out.println("   - static变量：类变量，所有对象共享");
        System.out.println("   - static方法：类方法，可直接通过类名调用");
        System.out.println("   - static代码块：类加载时执行，只执行一次");
        
        System.out.println("\n   使用static示例：");
        System.out.println("   Person类的实例计数：" + Person.getCount());
        Person p3 = new Person("孙七", 35);
        System.out.println("   创建p3后，实例计数：" + Person.getCount());
        
        // 调用static方法
        System.out.println("   调用static方法：" + Person.getSpecies());
        
        // ==================== 8. final关键字 ====================
        System.out.println("\n【8. final关键字】");
        System.out.println("   final修饰的不可改变：");
        System.out.println("   - final变量：常量，只能赋值一次");
        System.out.println("   - final方法：不能被重写");
        System.out.println("   - final类：不能被继承");
        
        FinalDemo finalDemo = new FinalDemo(100);
        System.out.println("   final变量NUMBER：" + FinalDemo.NUMBER);
        finalDemo.showValue();
        // finalDemo.NUMBER = 200;  // 错误：final变量不能修改
        
        // ==================== 9. 抽象类和接口 ====================
        System.out.println("\n【9. 抽象类（Abstract Class）和接口（Interface）】");
        System.out.println("   抽象类：用abstract修饰，不能实例化，可以包含抽象方法和具体方法");
        System.out.println("   接口：用interface定义，全是抽象方法（Java 8后可有默认方法）");
        System.out.println("   一个类可以实现多个接口，但只能继承一个抽象类");
        
        System.out.println("\n   使用接口示例：");
        Flyable bird = new Bird("小鸟");
        bird.fly();
        
        Flyable airplane = new Airplane("飞机");
        airplane.fly();
        
        // 接口的多重实现
        System.out.println("\n   多重接口实现示例：");
        SmartPhone phone = new SmartPhone();
        phone.call();
        phone.browse();
        phone.takePhoto();
        
        // ==================== 10. 包和访问修饰符 ====================
        System.out.println("\n【10. 访问修饰符】");
        System.out.println("   private：仅本类可访问");
        System.out.println("   default（默认）：同包可访问");
        System.out.println("   protected：同包或子类可访问");
        System.out.println("   public：任何地方可访问");
        
        System.out.println("\n========== 章节结束 ==========");
    }
}

// ==================== 辅助类定义 ====================

/**
 * Person类 - 演示类和对象、构造方法、static等
 */
class Person {
    // 实例变量
    private String name;
    private int age;
    
    // 类变量（static）
    private static int count = 0;
    private static final String SPECIES = "人类";
    
    // 静态代码块
    static {
        System.out.println("   Person类被加载了！（静态代码块执行）");
    }
    
    // 无参构造方法
    public Person() {
        this("未知", 0);
    }
    
    // 有参构造方法
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        count++;  // 每创建一个对象，计数加1
    }
    
    // 实例方法
    public void introduce() {
        System.out.println("   我是" + name + "，今年" + age + "岁");
    }
    
    public void celebrateBirthday() {
        age++;
        System.out.println("   " + name + "过生日了，现在" + age + "岁");
    }
    
    // getter和setter方法（封装）
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // 静态方法
    public static int getCount() {
        return count;
    }
    
    public static String getSpecies() {
        return SPECIES;
    }
}

/**
 * Student类 - 演示封装
 */
class Student {
    private String name;
    private int age;
    private double score;
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age >= 0 && age <= 150) {  // 验证年龄合法性
            this.age = age;
        } else {
            System.out.println("   警告：年龄不合法，保持原值");
        }
    }
    
    public double getScore() {
        return score;
    }
    
    public void setScore(double score) {
        if (score >= 0 && score <= 100) {
            this.score = score;
        } else {
            System.out.println("   警告：成绩不合法");
        }
    }
}

/**
 * Animal类 - 父类，演示继承和多态
 */
class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void introduce() {
        System.out.println("   我是" + name + "，今年" + age + "岁");
    }
    
    public void eat() {
        System.out.println("   " + name + "在吃东西");
    }
}

/**
 * Dog类 - 子类，继承自Animal
 */
class Dog extends Animal {
    private String breed;  // 品种
    
    public Dog(String name, int age, String breed) {
        super(name, age);  // 调用父类构造方法
        this.breed = breed;
    }
    
    // 重写父类方法
    @Override
    public void eat() {
        System.out.println("   " + name + "（" + breed + "）在吃狗粮");
    }
    
    // 子类特有方法
    public void bark() {
        System.out.println("   " + name + "在汪汪叫");
    }
}

/**
 * Cat类 - 子类，继承自Animal
 */
class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }
    
    @Override
    public void eat() {
        System.out.println("   " + name + "在吃鱼");
    }
    
    public void meow() {
        System.out.println("   " + name + "在喵喵叫");
    }
}

/**
 * Calculator类 - 演示方法重载
 */
class Calculator {
    // 方法重载：两个整数相加
    public int add(int a, int b) {
        return a + b;
    }
    
    // 方法重载：两个浮点数相加
    public double add(double a, double b) {
        return a + b;
    }
    
    // 方法重载：三个整数相加
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

/**
 * FinalDemo类 - 演示final关键字
 */
class FinalDemo {
    public static final int NUMBER = 100;  // final常量
    private int value;
    
    public FinalDemo(int value) {
        this.value = value;
    }
    
    public void showValue() {
        System.out.println("   value = " + value);
    }
}

/**
 * Flyable接口 - 演示接口
 */
interface Flyable {
    void fly();  // 抽象方法，默认public abstract
}

/**
 * Bird类 - 实现Flyable接口
 */
class Bird implements Flyable {
    private String name;
    
    public Bird(String name) {
        this.name = name;
    }
    
    @Override
    public void fly() {
        System.out.println("   " + name + "在拍翅膀飞");
    }
}

/**
 * Airplane类 - 实现Flyable接口
 */
class Airplane implements Flyable {
    private String name;
    
    public Airplane(String name) {
        this.name = name;
    }
    
    @Override
    public void fly() {
        System.out.println("   " + name + "靠引擎飞");
    }
}

/**
 * 接口1：Callable
 */
interface Callable {
    void call();
}

/**
 * 接口2：Browsable
 */
interface Browsable {
    void browse();
}

/**
 * 接口3：Photographable
 */
interface Photographable {
    void takePhoto();
}

/**
 * SmartPhone类 - 实现多个接口
 */
class SmartPhone implements Callable, Browsable, Photographable {
    @Override
    public void call() {
        System.out.println("   手机在打电话");
    }
    
    @Override
    public void browse() {
        System.out.println("   手机在上网");
    }
    
    @Override
    public void takePhoto() {
        System.out.println("   手机在拍照");
    }
}
