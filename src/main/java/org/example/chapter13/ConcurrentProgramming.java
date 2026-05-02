package org.example.chapter13;

import java.util.concurrent.*;

/**
 * 第2.13章 并发编程
 * 
 * 本章学习目标：
 * 1. 理解进程和线程的概念
 * 2. 掌握线程的创建和启动
 * 3. 掌握线程同步（synchronized、Lock）
 * 4. 理解线程通信（wait、notify、Condition）
 * 5. 掌握线程池的使用
 * 6. 了解并发工具类（CountDownLatch、CyclicBarrier等）
 * 7. 理解volatile和原子类
 */

public class ConcurrentProgramming {
    
    private static int counter = 0;
    private static final Object lock = new Object();
    
    public static void main(String[] args) {
        System.out.println("========== 第2.13章 并发编程 ==========");
        
        // ==================== 1. 进程和线程 ====================
        System.out.println("\n【1. 进程和线程】");
        System.out.println("   进程（Process）：系统资源分配的基本单位，独立内存空间");
        System.out.println("   线程（Thread）：CPU调度的基本单位，共享进程内存");
        System.out.println("   ");
        System.out.println("   比喻：进程是工厂，线程是工厂里的工人");
        System.out.println("   ");
        System.out.println("   并行 vs 并发：");
        System.out.println("   - 并行：多个CPU同时执行多个任务");
        System.out.println("   - 并发：一个CPU快速切换执行多个任务（时间片）");
        
        // ==================== 2. 线程创建方式 ====================
        System.out.println("\n【2. 线程创建方式（4种）】");
        
        // 方式1：继承Thread类
        System.out.println("\n   (1) 继承Thread类：");
        Thread t1 = new Thread() {
            @Override
            public void run() {
                System.out.println("   继承Thread方式：线程名=" + Thread.currentThread().getName());
            }
        };
        t1.start();
        
        // 方式2：实现Runnable接口（推荐）
        System.out.println("\n   (2) 实现Runnable接口（推荐）：");
        Runnable runnable = () -> System.out.println("   Runnable方式：线程名=" + Thread.currentThread().getName());
        Thread t2 = new Thread(runnable);
        t2.start();
        
        // 方式3：实现Callable接口（有返回值）
        System.out.println("\n   (3) 实现Callable接口（有返回值）：");
        Callable<String> callable = () -> {
            Thread.sleep(100);
            return "Callable方式：线程名=" + Thread.currentThread().getName();
        };
        FutureTask<String> futureTask = new FutureTask<>(callable);
        Thread t3 = new Thread(futureTask);
        t3.start();
        try {
            System.out.println("   " + futureTask.get());  // 获取返回值，会阻塞
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 方式4：线程池
        System.out.println("\n   (4) 线程池（推荐生产环境使用）：");
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.submit(() -> System.out.println("   线程池方式：线程名=" + Thread.currentThread().getName()));
        executor.shutdown();
        
        // 等待前面的线程执行完
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ==================== 3. 线程生命周期 ====================
        System.out.println("\n【3. 线程生命周期（6种状态）】");
        System.out.println("   NEW：新建，未启动");
        System.out.println("   RUNNABLE：就绪/运行，等待CPU或正在运行");
        System.out.println("   BLOCKED：阻塞，等待获取锁");
        System.out.println("   WAITING：无限等待，wait()");
        System.out.println("   TIMED_WAITING：限时等待，sleep(time)");
        System.out.println("   TERMINATED：终止，执行完毕");
        
        Thread stateThread = new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        System.out.println("\n   线程状态变化：");
        System.out.println("   创建后：" + stateThread.getState());  // NEW
        stateThread.start();
        System.out.println("   启动后：" + stateThread.getState());  // RUNNABLE
        
        try {
            stateThread.join();  // 等待线程结束
            System.out.println("   结束后：" + stateThread.getState());  // TERMINATED
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ==================== 4. 线程同步（synchronized） ====================
        System.out.println("\n【4. 线程同步 - synchronized】");
        System.out.println("   问题：多个线程同时操作共享资源，可能导致数据不一致");
        System.out.println("   解决：使用锁机制，保证同一时间只有一个线程执行");
        System.out.println("   ");
        System.out.println("   synchronized三种用法：");
        System.out.println("   1. 修饰实例方法（锁当前对象）");
        System.out.println("   2. 修饰静态方法（锁Class对象）");
        System.out.println("   3. 修饰代码块（锁指定对象）");
        
        // 演示线程不安全
        System.out.println("\n   (1) 线程不安全的示例：");
        counter = 0;
        // 使用线程池创建10个线程，每个线程对counter加1000次
        ExecutorService pool = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 10; i++) {
            pool.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter++;  // 非原子操作，会有问题
                }
            });
        }
        pool.shutdown();
        try {
            pool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("   预期结果：10000，实际结果：" + counter + "（可能小于10000）");
        
        // 使用synchronized解决
        System.out.println("\n   (2) 使用synchronized解决：");
        counter = 0;
        ExecutorService pool2 = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 10; i++) {
            pool2.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    synchronized (lock) {
                        counter++;  // 加锁，保证原子性
                    }
                }
            });
        }
        pool2.shutdown();
        try {
            pool2.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("   预期结果：10000，实际结果：" + counter + "（正确）");
        
        // ==================== 5. Lock接口 ====================
        System.out.println("\n【5. Lock接口 - 更灵活的锁】");
        System.out.println("   Lock比synchronized更灵活：");
        System.out.println("   - 可以尝试获取锁（tryLock）");
        System.out.println("   - 可以中断等待（lockInterruptibly）");
        System.out.println("   - 可以公平锁（按等待顺序获取）");
        System.out.println("   ");
        System.out.println("   常用实现：ReentrantLock（可重入锁）");
        
        // ReentrantLock示例
        System.out.println("\n   ReentrantLock示例：");
        CounterWithLock counterObj = new CounterWithLock();
        ExecutorService pool3 = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 10; i++) {
            pool3.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    counterObj.increment();
                }
            });
        }
        pool3.shutdown();
        try {
            pool3.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("   最终计数：" + counterObj.getCount());
        
        // ==================== 6. 线程通信 ====================
        System.out.println("\n【6. 线程通信】");
        System.out.println("   wait()：释放锁并进入等待状态");
        System.out.println("   notify()：唤醒一个等待的线程");
        System.out.println("   notifyAll()：唤醒所有等待的线程");
        System.out.println("   ");
        System.out.println("   注意：必须在synchronized块中使用！");
        System.out.println("   生产者-消费者模型是经典应用");
        
        // 简单的生产者-消费者示例
        System.out.println("\n   生产者-消费者示例（简化版）：");
        BoundedBuffer buffer = new BoundedBuffer(5);
        
        // 生产者
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                buffer.put(i);
                System.out.println("   生产者生产：" + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });
        
        // 消费者
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                int value = buffer.take();
                System.out.println("   消费者消费：" + value);
                try { Thread.sleep(150); } catch (InterruptedException e) {}
            }
        });
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // ==================== 7. volatile关键字 ====================
        System.out.println("\n【7. volatile关键字】");
        System.out.println("   作用：");
        System.out.println("   1. 保证可见性：一个线程修改，其他线程立即可见");
        System.out.println("   2. 禁止指令重排");
        System.out.println("   ");
        System.out.println("   不保证原子性！i++不是原子操作");
        System.out.println("   ");
        System.out.println("   适用场景：状态标记（如boolean flag）");
        
        // ==================== 8. 原子类 ====================
        System.out.println("\n【8. 原子类（java.util.concurrent.atomic）】");
        System.out.println("   原子类：保证操作的原子性，无锁");
        System.out.println("   常用：AtomicInteger、AtomicLong、AtomicReference");
        
        java.util.concurrent.atomic.AtomicInteger atomicCounter = new java.util.concurrent.atomic.AtomicInteger(0);
        ExecutorService pool4 = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 10; i++) {
            pool4.submit(() -> {
                for (int j = 0; j < 1000; j++) {
                    atomicCounter.incrementAndGet();  // 原子操作
                }
            });
        }
        pool4.shutdown();
        try {
            pool4.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("   AtomicInteger结果：" + atomicCounter.get() + "（正确）");
        
        // ==================== 9. 线程池 ====================
        System.out.println("\n【9. 线程池（Executor框架）】");
        System.out.println("   为什么用线程池？");
        System.out.println("   - 降低资源消耗：重复利用线程");
        System.out.println("   - 提高响应速度：任务来了立即执行");
        System.out.println("   - 便于管理：统一管理线程");
        System.out.println("   ");
        System.out.println("   常用线程池：");
        System.out.println("   - newFixedThreadPool：固定大小");
        System.out.println("   - newCachedThreadPool：缓存线程池，自动扩容");
        System.out.println("   - newSingleThreadExecutor：单线程");
        System.out.println("   - newScheduledThreadPool：定时任务");
        
        // ThreadPoolExecutor核心参数
        System.out.println("\n   ThreadPoolExecutor核心参数：");
        System.out.println("   - corePoolSize：核心线程数");
        System.out.println("   - maximumPoolSize：最大线程数");
        System.out.println("   - keepAliveTime：空闲线程存活时间");
        System.out.println("   - workQueue：任务队列");
        System.out.println("   - threadFactory：线程工厂");
        System.out.println("   - handler：拒绝策略");
        
        // ==================== 10. 并发工具类 ====================
        System.out.println("\n【10. 常用并发工具类】");
        System.out.println("   CountDownLatch：倒计时门栓，等待N个线程完成");
        System.out.println("   CyclicBarrier：循环栅栏，等待N个线程到达");
        System.out.println("   Semaphore：信号量，控制并发数量");
        System.out.println("   Exchanger：两个线程交换数据");
        
        // CountDownLatch示例
        System.out.println("\n   CountDownLatch示例（等待3个线程完成）：");
        CountDownLatch latch = new CountDownLatch(3);
        ExecutorService pool5 = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 3; i++) {
            int taskId = i;
            pool5.submit(() -> {
                System.out.println("   任务" + taskId + "开始执行");
                try { Thread.sleep(500); } catch (InterruptedException e) {}
                System.out.println("   任务" + taskId + "执行完毕");
                latch.countDown();  // 计数减1
            });
        }
        try {
            latch.await();  // 等待计数为0
            System.out.println("   所有任务完成，继续执行主线程");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        pool5.shutdown();
        
        // ==================== 11. 死锁 ====================
        System.out.println("\n【11. 死锁（Deadlock）】");
        System.out.println("   死锁：两个或多个线程互相等待对方持有的锁");
        System.out.println("   ");
        System.out.println("   产生条件（都满足才会死锁）：");
        System.out.println("   1. 互斥：资源不能共享");
        System.out.println("   2. 占有并等待：持有资源的同时等待其他资源");
        System.out.println("   3. 不可抢占：资源不能被强制释放");
        System.out.println("   4. 循环等待：线程形成循环等待链");
        System.out.println("   ");
        System.out.println("   避免死锁：按相同顺序获取锁、使用超时机制");
        
        System.out.println("\n========== 章节结束 ==========");
    }
}

// ==================== 辅助类 ====================

/**
 * 使用Lock的计数器
 */
class CounterWithLock {
    private int count = 0;
    private final java.util.concurrent.locks.Lock lock = new java.util.concurrent.locks.ReentrantLock();
    
    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }
    
    public int getCount() {
        return count;
    }
}

/**
 * 简单的有界缓冲区（生产者-消费者模型）
 */
class BoundedBuffer {
    private final int[] buffer;
    private int putPos = 0, takePos = 0, count = 0;
    
    public BoundedBuffer(int capacity) {
        buffer = new int[capacity];
    }
    
    public synchronized void put(int value) {
        while (count == buffer.length) {
            try { wait(); } catch (InterruptedException e) {}
        }
        buffer[putPos] = value;
        putPos = (putPos + 1) % buffer.length;
        count++;
        notifyAll();  // 唤醒等待的线程
    }
    
    public synchronized int take() {
        while (count == 0) {
            try { wait(); } catch (InterruptedException e) {}
        }
        int value = buffer[takePos];
        takePos = (takePos + 1) % buffer.length;
        count--;
        notifyAll();
        return value;
    }
}
