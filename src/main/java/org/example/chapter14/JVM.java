package org.example.chapter14;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;

/**
 * 第2.14章 JVM（Java虚拟机）
 * 
 * 本章学习目标：
 * 1. 理解JVM的整体架构
 * 2. 掌握JVM内存结构（运行时数据区）
 * 3. 理解类加载机制和双亲委派模型
 * 4. 掌握垃圾回收（GC）原理
 * 5. 了解常见垃圾回收器
 * 6. 掌握JVM常用调优参数
 * 7. 了解JMM（Java内存模型）
 */

public class JVM {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.14章 JVM（Java虚拟机） ==========");
        
        // ==================== 1. JVM概述 ====================
        System.out.println("\n【1. JVM概述】");
        System.out.println("   JVM：Java Virtual Machine，Java虚拟机");
        System.out.println("   作用：屏蔽底层操作系统差异，实现跨平台");
        System.out.println("   ");
        System.out.println("   Java跨平台原理：");
        System.out.println("   源代码(.java) → 编译器 → 字节码(.class) → JVM解释/编译 → 机器码");
        System.out.println("   ");
        System.out.println("   不同平台有不同的JVM实现（Windows、Linux、Mac等）");
        System.out.println("   但字节码是一样的，所以能跨平台");
        
        // 查看当前JVM信息
        System.out.println("\n   当前JVM信息：");
        System.out.println("   JVM名称：" + System.getProperty("java.vm.name"));
        System.out.println("   JVM版本：" + System.getProperty("java.vm.version"));
        System.out.println("   JVM厂商：" + System.getProperty("java.vm.vendor"));
        
        // ==================== 2. JVM内存结构 ====================
        System.out.println("\n【2. JVM内存结构（运行时数据区）】");
        System.out.println("   JVM内存分为以下几个区域：");
        System.out.println("   ");
        System.out.println("   线程私有：");
        System.out.println("   ├── 程序计数器（PC Register）：记录当前线程执行的字节码位置");
        System.out.println("   ├── Java虚拟机栈（VM Stack）：存储栈帧（局部变量表、操作数栈等）");
        System.out.println("   └── 本地方法栈（Native Method Stack）：Native方法调用");
        System.out.println("   ");
        System.out.println("   线程共享：");
        System.out.println("   ├── 堆（Heap）：对象实例、数组（GC主要区域）");
        System.out.println("   └── 方法区（Method Area）：类信息、常量、静态变量、JIT缓存");
        System.out.println("       JDK 8前：永久代（PermGen）");
        System.out.println("       JDK 8+：元空间（Metaspace，使用本地内存）");
        System.out.println("   ");
        System.out.println("   其他：");
        System.out.println("   └── 运行时常量池（Runtime Constant Pool）：方法区的一部分");
        
        // 查看当前内存使用情况
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();
        MemoryUsage heapUsage = memBean.getHeapMemoryUsage();
        MemoryUsage nonHeapUsage = memBean.getNonHeapMemoryUsage();
        
        System.out.println("\n   当前内存使用情况：");
        System.out.println("   堆内存：已用=" + formatMB(heapUsage.getUsed()) + 
                          "，最大=" + formatMB(heapUsage.getMax()));
        System.out.println("   非堆内存：已用=" + formatMB(nonHeapUsage.getUsed()) + 
                          "，最大=" + formatMB(nonHeapUsage.getMax()));
        
        // ==================== 3. Java虚拟机栈详解 ====================
        System.out.println("\n【3. Java虚拟机栈详解】");
        System.out.println("   栈帧（Stack Frame）：每个方法调用对应一个栈帧");
        System.out.println("   ");
        System.out.println("   栈帧包含：");
        System.out.println("   - 局部变量表：存放方法参数和局部变量");
        System.out.println("   - 操作数栈：用于计算");
        System.out.println("   - 动态链接：指向方法区的方法引用");
        System.out.println("   - 方法返回地址：方法结束后的返回位置");
        System.out.println("   ");
        System.out.println("   栈溢出：StackOverflowError（递归过深）");
        System.out.println("   内存不足：OutOfMemoryError");
        
        // 演示栈溢出（注释掉，避免程序崩溃）
        System.out.println("\n   递归可能导致栈溢出：");
        System.out.println("   public static void infiniteRecursion() {");
        System.out.println("       infiniteRecursion();  // 无限递归，会StackOverflowError");
        System.out.println("   }");
        
        // ==================== 4. 堆内存结构 ====================
        System.out.println("\n【4. 堆内存结构（分代收集）】");
        System.out.println("   Java堆用于存放对象实例，是GC的主要区域");
        System.out.println("   ");
        System.out.println("   JDK 8+ 堆内存划分：");
        System.out.println("   ├── 新生代（Young Generation）");
        System.out.println("   │   ├── Eden区（伊甸园，新对象先放这里）");
        System.out.println("   │   ├── Survivor From区（S0）");
        System.out.println("   │   └── Survivor To区（S1）");
        System.out.println("   └── 老年代（Old Generation）");
        System.out.println("       （存活时间长的对象进入老年代）");
        System.out.println("   ");
        System.out.println("   对象分配流程：");
        System.out.println("   1. 新对象先分配到Eden区");
        System.out.println("   2. Eden满时，触发Minor GC，存活对象进入Survivor");
        System.out.println("   3. 对象在Survivor间复制，年龄达到阈值（默认15）进入老年代");
        System.out.println("   4. 老年代满时，触发Full GC（停止所有线程，STW）");
        
        // ==================== 5. 类加载机制 ====================
        System.out.println("\n【5. 类加载机制】");
        System.out.println("   类加载：将.class文件加载到JVM内存的过程");
        System.out.println("   ");
        System.out.println("   类加载过程（5个阶段）：");
        System.out.println("   1. 加载（Loading）：读取.class文件到内存");
        System.out.println("   2. 验证（Verification）：检查字节码合法性");
        System.out.println("   3. 准备（Preparation）：为静态变量分配内存并初始化默认值");
        System.out.println("   4. 解析（Resolution）：将符号引用转为直接引用");
        System.out.println("   5. 初始化（Initialization）：执行<clinit>()方法，初始化静态变量");
        System.out.println("   ");
        System.out.println("   类加载时机（首次主动使用）：");
        System.out.println("   - new对象、访问静态变量/方法（非final）、反射调用等");
        
        // 演示类加载
        System.out.println("\n   类加载示例：");
        System.out.println("   加载ClassA...");
        ClassA classA = new ClassA();  // 触发类加载
        System.out.println("   ClassA loaded, staticVar=" + ClassA.staticVar);
        
        // ==================== 6. 双亲委派模型 ====================
        System.out.println("\n【6. 双亲委派模型（Parents Delegation Model）】");
        System.out.println("   类加载器层次结构：");
        System.out.println("   ├── Bootstrap ClassLoader（启动类加载器）");
        System.out.println("   │   加载JAVA_HOME/jre/lib（C++实现）");
        System.out.println("   ├── Extension ClassLoader（扩展类加载器）");
        System.out.println("   │   加载JAVA_HOME/jre/lib/ext");
        System.out.println("   └── Application ClassLoader（应用程序类加载器）");
        System.out.println("       加载classpath（用户类路径）");
        System.out.println("   ");
        System.out.println("   双亲委派流程：");
        System.out.println("   1. 收到类加载请求，先委托父加载器加载");
        System.out.println("   2. 父加载器无法加载时，子加载器才尝试加载");
        System.out.println("   ");
        System.out.println("   好处：");
        System.out.println("   - 避免重复加载（父加载了，子就不用加载）");
        System.out.println("   - 安全（防止核心API被篡改，如自定义java.lang.String）");
        
        // 查看类加载器
        System.out.println("\n   查看类加载器：");
        System.out.println("   String的类加载器：" + String.class.getClassLoader());  // null（Bootstrap）
        System.out.println("   ClassA的类加载器：" + ClassA.class.getClassLoader());
        System.out.println("   自定义加载器：" + JVM.class.getClassLoader());
        
        // ==================== 7. 垃圾回收（GC） ====================
        System.out.println("\n【7. 垃圾回收（Garbage Collection）】");
        System.out.println("   GC：自动回收不再使用的对象，释放内存");
        System.out.println("   ");
        System.out.println("   判断对象是否可回收：");
        System.out.println("   - 引用计数法（Python用，Java不用）：循环引用问题");
        System.out.println("   - 可达性分析（Java用）：从GC Roots开始搜索");
        System.out.println("   ");
        System.out.println("   GC Roots包括：");
        System.out.println("   1. 虚拟机栈中引用的对象");
        System.out.println("   2. 方法区中静态属性引用的对象");
        System.out.println("   3. 方法区中常量引用的对象");
        System.out.println("   4. 本地方法栈中JNI引用的对象");
        System.out.println("   ");
        System.out.println("   引用类型（强度递减）：");
        System.out.println("   - 强引用：Object obj = new Object()（不回收）");
        System.out.println("   - 软引用（SoftReference）：内存不足时回收");
        System.out.println("   - 弱引用（WeakReference）：下次GC就回收");
        System.out.println("   - 虚引用（PhantomReference）：随时可能被回收");
        
        // ==================== 8. 垃圾回收算法 ====================
        System.out.println("\n【8. 垃圾回收算法】");
        System.out.println("   1. 标记-清除（Mark-Sweep）：");
        System.out.println("      - 标记存活对象，清除未标记对象");
        System.out.println("      - 优点：简单");
        System.out.println("      - 缺点：产生内存碎片");
        System.out.println("   ");
        System.out.println("   2. 标记-整理（Mark-Compact）：");
        System.out.println("      - 标记后，将存活对象向一端移动，清理边界外内存");
        System.out.println("      - 优点：无碎片");
        System.out.println("      - 缺点：速度慢");
        System.out.println("   ");
        System.out.println("   3. 复制算法（Copying）：");
        System.out.println("      - 将内存分为两块，存活对象复制到另一块，清理原块");
        System.out.println("      - 优点：无碎片，快");
        System.out.println("      - 缺点：浪费50%空间");
        System.out.println("      - 应用：新生代（Eden:Survivor = 8:1:1）");
        System.out.println("   ");
        System.out.println("   4. 分代收集（Generational Collection）：");
        System.out.println("      - 新生代：复制算法（对象朝生夕死）");
        System.out.println("      - 老年代：标记-整理或标记-清除");
        
        // ==================== 9. 常见垃圾回收器 ====================
        System.out.println("\n【9. 常见垃圾回收器】");
        System.out.println("   按区域划分：");
        System.out.println("   - 新生代收集器：Serial、ParNew、Parallel Scavenge");
        System.out.println("   - 老年代收集器：Serial Old、Parallel Old、CMS");
        System.out.println("   - 整堆收集器：G1（JDK 9+默认）");
        System.out.println("   ");
        System.out.println("   常用组合：");
        System.out.println("   - Serial + Serial Old：单线程，client模式");
        System.out.println("   - Parallel Scavenge + Parallel Old：并行，吞吐量优先");
        System.out.println("   - ParNew + CMS：并发，低延迟");
        System.out.println("   - G1（Garbage First）：JDK 9+默认，兼顾吞吐和延迟");
        System.out.println("   ");
        System.out.println("   JDK 11+：ZGC（超低延迟，STW < 10ms）");
        System.out.println("   JDK 17+：Shenandoah（类似ZGC）");
        
        // 查看当前GC器
        System.out.println("\n   查看当前GC器：");
        System.out.println("   使用命令：java -XX:+PrintCommandLineFlags -version");
        System.out.println("   或：jinfo -flags <pid>");
        
        // ==================== 10. JVM常用调优参数 ====================
        System.out.println("\n【10. JVM常用调优参数】");
        System.out.println("   堆内存设置：");
        System.out.println("   -Xms<size>  初始堆大小（如 -Xms512m）");
        System.out.println("   -Xmx<size>  最大堆大小（如 -Xmx1024m）");
        System.out.println("   -Xmn<size>  新生代大小");
        System.out.println("   ");
        System.out.println("   元空间设置（JDK 8+）：");
        System.out.println("   -XX:MetaspaceSize=<size>  初始大小");
        System.out.println("   -XX:MaxMetaspaceSize=<size>  最大大小");
        System.out.println("   ");
        System.out.println("   垃圾回收器选择：");
        System.out.println("   -XX:+UseSerialGC     Serial收集器");
        System.out.println("   -XX:+UseParallelGC  Parallel收集器");
        System.out.println("   -XX:+UseConcMarkSweepGC  CMS收集器");
        System.out.println("   -XX:+UseG1GC        G1收集器");
        System.out.println("   ");
        System.out.println("   调试参数：");
        System.out.println("   -XX:+PrintGC         打印GC信息");
        System.out.println("   -XX:+PrintGCDetails  打印详细GC信息");
        System.out.println("   -XX:+HeapDumpOnOutOfMemoryError  OOM时生成堆转储");
        System.out.println("   ");
        System.out.println("   建议：-Xms和-Xmx设置相同，避免堆扩容开销");
        
        // ==================== 11. Java内存模型（JMM） ====================
        System.out.println("\n【11. Java内存模型（JMM）】");
        System.out.println("   JMM：Java Memory Model，定义多线程访问内存的规范");
        System.out.println("   ");
        System.out.println("   核心概念：");
        System.out.println("   - 主内存（Main Memory）：所有线程共享");
        System.out.println("   - 工作内存（Working Memory）：每个线程私有，存储变量副本");
        System.out.println("   ");
        System.out.println("   JMM保证：");
        System.out.println("   - 原子性：基本数据类型读写（long/double特殊）");
        System.out.println("   - 可见性：volatile、synchronized、final");
        System.out.println("   - 有序性：volatile、synchronized（禁止指令重排）");
        System.out.println("   ");
        System.out.println("   happens-before原则：");
        System.out.println("   - 程序顺序规则：前面的操作happens-before后面的");
        System.out.println("   - volatile规则：写happens-before读");
        System.out.println("   - synchronized规则：unlock happens-before lock");
        System.out.println("   - 线程启动/终止规则等");
        
        // ==================== 12. JVM工具 ====================
        System.out.println("\n【12. 常用JVM工具】");
        System.out.println("   JDK自带工具：");
        System.out.println("   - jps：查看Java进程");
        System.out.println("   - jstat：查看JVM统计信息（GC、类加载等）");
        System.out.println("   - jinfo：查看/修改JVM参数");
        System.out.println("   - jmap：生成堆转储快照");
        System.out.println("   - jhat：分析堆转储文件");
        System.out.println("   - jstack：查看线程堆栈");
        System.out.println("   - jconsole：可视化监控工具");
        System.out.println("   - jvisualvm：更强大的可视化工具");
        System.out.println("   ");
        System.out.println("   第三方工具：");
        System.out.println("   - MAT（Memory Analyzer Tool）：分析内存泄漏");
        System.out.println("   - Arthas：阿里开源的Java诊断工具");
        
        // ==================== 13. 常见JVM问题 ====================
        System.out.println("\n【13. 常见JVM问题及排查】");
        System.out.println("   1. OOM（OutOfMemoryError）：");
        System.out.println("      - Java heap space：堆内存不足，可能内存泄漏");
        System.out.println("      - Metaspace：元空间不足，加载太多类");
        System.out.println("      - Unable to create new native thread：线程太多");
        System.out.println("   ");
        System.out.println("   2. CPU飙高：");
        System.out.println("      - 死循环、频繁GC、大量计算");
        System.out.println("      - 排查：top → jstack → 分析线程栈");
        System.out.println("   ");
        System.out.println("   3. 内存泄漏：");
        System.out.println("      - 对象无法被回收（如被static集合引用）");
        System.out.println("      - 排查：jmap + MAT分析");
        
        System.out.println("\n========== 章节结束 ==========");
        System.out.println("\n【恭喜！您已完成Java全套教程学习！】");
        System.out.println("   建议继续学习：Spring框架、Spring Boot、MyBatis等主流框架");
    }
    
    // 辅助方法：格式化字节为MB
    private static String formatMB(long bytes) {
        return String.format("%.2f MB", bytes / 1024.0 / 1024.0);
    }
}

// ==================== 辅助类：用于演示类加载 ====================
class ClassA {
    public static int staticVar;
    
    static {
        System.out.println("   ClassA静态代码块执行，类被加载！");
        staticVar = 100;
    }
    
    public ClassA() {
        System.out.println("   ClassA构造方法执行");
    }
}
