package org.example.chapter5;

import java.util.*;

/**
 * 第2.5章 集合框架（容器）
 * 
 * 本章学习目标：
 * 1. 理解集合框架的体系结构
 * 2. 掌握List、Set、Map三大接口及其实现类
 * 3. 掌握集合的遍历方式
 * 4. 理解集合的泛型
 * 5. 掌握Collections工具类的使用
 * 6. 理解集合的底层实现原理
 */

public class CollectionFramework {
    
    public static void main(String[] args) {
        System.out.println("========== 第2.5章 集合框架（容器） ==========");
        
        // ==================== 集合框架体系结构 ====================
        System.out.println("\n【集合框架体系结构】");
        System.out.println("   Collection（单列集合）");
        System.out.println("   ├── List（有序，可重复）");
        System.out.println("   │   ├── ArrayList（数组实现，查询快，增删慢）");
        System.out.println("   │   ├── LinkedList（链表实现，增删快，查询慢）");
        System.out.println("   │   └── Vector（线程安全，已过时）");
        System.out.println("   └── Set（无序，不可重复）");
        System.out.println("       ├── HashSet（哈希表实现，无序）");
        System.out.println("       ├── LinkedHashSet（链表+哈希表，有序）");
        System.out.println("       └── TreeSet（红黑树实现，排序）");
        System.out.println("   ");
        System.out.println("   Map（双列集合，键值对）");
        System.out.println("   ├── HashMap（哈希表，无序，线程不安全）");
        System.out.println("   ├── LinkedHashMap（有序）");
        System.out.println("   ├── TreeMap（排序）");
        System.out.println("   └── Hashtable（线程安全，已过时）");
        
        // ==================== 1. List接口 ====================
        System.out.println("\n【1. List接口 - 有序可重复】");
        
        // 1.1 ArrayList
        System.out.println("\n   (1) ArrayList - 动态数组");
        List<String> arrayList = new ArrayList<>();
        
        // 添加元素
        arrayList.add("苹果");
        arrayList.add("香蕉");
        arrayList.add("橙子");
        arrayList.add("香蕉");  // List允许重复
        
        System.out.println("   ArrayList内容：" + arrayList);
        System.out.println("   大小：" + arrayList.size());
        System.out.println("   获取索引1的元素：" + arrayList.get(1));
        
        // 修改元素
        arrayList.set(1, "葡萄");
        System.out.println("   修改后：" + arrayList);
        
        // 删除元素
        arrayList.remove("橙子");
        System.out.println("   删除'橙子'后：" + arrayList);
        
        // 遍历ArrayList
        System.out.println("\n   ArrayList遍历方式：");
        
        // 方式1：for循环
        System.out.print("   for循环：");
        for (int i = 0; i < arrayList.size(); i++) {
            System.out.print(arrayList.get(i) + " ");
        }
        System.out.println();
        
        // 方式2：增强for循环
        System.out.print("   增强for：");
        for (String fruit : arrayList) {
            System.out.print(fruit + " ");
        }
        System.out.println();
        
        // 方式3：迭代器
        System.out.print("   迭代器：");
        Iterator<String> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
        
        // 方式4：forEach（Lambda表达式）
        System.out.print("   forEach：");
        arrayList.forEach(fruit -> System.out.print(fruit + " "));
        System.out.println();
        
        // 1.2 LinkedList
        System.out.println("\n   (2) LinkedList - 双向链表");
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.addFirst(5);   // 在头部添加
        linkedList.addLast(40);   // 在尾部添加
        
        System.out.println("   LinkedList内容：" + linkedList);
        System.out.println("   第一个元素：" + linkedList.getFirst());
        System.out.println("   最后一个元素：" + linkedList.getLast());
        
        // LinkedList特有方法
        linkedList.removeFirst();
        System.out.println("   删除第一个后：" + linkedList);
        
        // ==================== 2. Set接口 ====================
        System.out.println("\n【2. Set接口 - 无序不可重复】");
        
        // 2.1 HashSet
        System.out.println("\n   (1) HashSet - 哈希表实现，无序");
        Set<String> hashSet = new HashSet<>();
        hashSet.add("张三");
        hashSet.add("李四");
        hashSet.add("王五");
        hashSet.add("张三");  // 重复元素不会被添加
        
        System.out.println("   HashSet内容：" + hashSet);  // 顺序不确定
        System.out.println("   大小：" + hashSet.size());
        System.out.println("   是否包含'李四'：" + hashSet.contains("李四"));
        
        // 2.2 LinkedHashSet
        System.out.println("\n   (2) LinkedHashSet - 保持插入顺序");
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("北京");
        linkedHashSet.add("上海");
        linkedHashSet.add("广州");
        linkedHashSet.add("深圳");
        
        System.out.println("   LinkedHashSet内容：" + linkedHashSet);  // 按插入顺序
        
        // 2.3 TreeSet
        System.out.println("\n   (3) TreeSet - 自动排序");
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(20);
        treeSet.add(80);
        treeSet.add(10);
        treeSet.add(30);
        
        System.out.println("   TreeSet内容：" + treeSet);  // 自动升序排序
        
        // TreeSet自定义排序（降序）
        Set<Integer> treeSetDesc = new TreeSet<>(Comparator.reverseOrder());
        treeSetDesc.add(50);
        treeSetDesc.add(20);
        treeSetDesc.add(80);
        System.out.println("   TreeSet降序：" + treeSetDesc);
        
        // ==================== 3. Map接口 ====================
        System.out.println("\n【3. Map接口 - 键值对】");
        
        // 3.1 HashMap
        System.out.println("\n   (1) HashMap - 哈希表实现，无序");
        Map<String, Integer> hashMap = new HashMap<>();
        
        // 添加键值对
        hashMap.put("语文", 90);
        hashMap.put("数学", 95);
        hashMap.put("英语", 88);
        hashMap.put("语文", 92);  // key相同，value会被覆盖
        
        System.out.println("   HashMap内容：" + hashMap);
        System.out.println("   大小：" + hashMap.size());
        System.out.println("   获取'数学'的成绩：" + hashMap.get("数学"));
        System.out.println("   是否包含key'英语'：" + hashMap.containsKey("英语"));
        System.out.println("   是否包含value 90：" + hashMap.containsValue(90));
        
        // 遍历HashMap
        System.out.println("\n   HashMap遍历方式：");
        
        // 方式1：遍历key
        System.out.print("   遍历key：");
        for (String key : hashMap.keySet()) {
            System.out.print(key + "=" + hashMap.get(key) + " ");
        }
        System.out.println();
        
        // 方式2：遍历value
        System.out.print("   遍历value：");
        for (Integer value : hashMap.values()) {
            System.out.print(value + " ");
        }
        System.out.println();
        
        // 方式3：遍历entry（推荐）
        System.out.print("   遍历entry：");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.print(entry.getKey() + "=" + entry.getValue() + " ");
        }
        System.out.println();
        
        // 方式4：forEach（Lambda）
        System.out.print("   forEach：");
        hashMap.forEach((k, v) -> System.out.print(k + "=" + v + " "));
        System.out.println();
        
        // 3.2 LinkedHashMap
        System.out.println("\n   (2) LinkedHashMap - 保持插入顺序");
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("一", "壹");
        linkedHashMap.put("二", "贰");
        linkedHashMap.put("三", "叁");
        System.out.println("   LinkedHashMap内容：" + linkedHashMap);
        
        // 3.3 TreeMap
        System.out.println("\n   (3) TreeMap - key自动排序");
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("banana", 10);
        treeMap.put("apple", 5);
        treeMap.put("orange", 8);
        System.out.println("   TreeMap内容（按key排序）：" + treeMap);
        
        // ==================== 4. 集合工具类Collections ====================
        System.out.println("\n【4. Collections工具类】");
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(2);
        numbers.add(8);
        numbers.add(1);
        numbers.add(9);
        
        System.out.println("   原列表：" + numbers);
        
        // 排序
        Collections.sort(numbers);
        System.out.println("   排序后：" + numbers);
        
        // 反转
        Collections.reverse(numbers);
        System.out.println("   反转后：" + numbers);
        
        // 最大值、最小值
        System.out.println("   最大值：" + Collections.max(numbers));
        System.out.println("   最小值：" + Collections.min(numbers));
        
        // 填充
        Collections.fill(numbers, 0);
        System.out.println("   填充0后：" + numbers);
        
        // 打乱顺序
        numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        Collections.shuffle(numbers);
        System.out.println("   打乱后：" + numbers);
        
        // ==================== 5. 泛型 ====================
        System.out.println("\n【5. 泛型（Generics）】");
        System.out.println("   泛型：参数化类型，编译时类型检查，避免强制类型转换");
        
        // 不使用泛型（不安全）
        List rawList = new ArrayList();
        rawList.add("hello");
        rawList.add(123);  // 可以添加任何类型
        String str = (String) rawList.get(0);  // 需要强制转换
        // String str2 = (String) rawList.get(1);  // 运行时错误：ClassCastException
        
        // 使用泛型（安全）
        List<String> genericList = new ArrayList<>();
        genericList.add("hello");
        // genericList.add(123);  // 编译错误：只能添加String类型
        String safeStr = genericList.get(0);  // 不需要强制转换
        System.out.println("   泛型列表获取：" + safeStr);
        
        // 自定义泛型方法
        System.out.println("   泛型方法示例：");
        Integer[] intArr = {1, 2, 3};
        String[] strArr = {"a", "b", "c"};
        System.out.println("   打印整数数组：" + printArray(intArr));
        System.out.println("   打印字符串数组：" + printArray(strArr));
        
        // ==================== 6. 集合的底层原理简述 ====================
        System.out.println("\n【6. 集合底层原理简述】");
        System.out.println("   ArrayList：底层是动态数组，默认初始容量10，扩容为1.5倍");
        System.out.println("   LinkedList：底层是双向链表，每个节点包含prev、next指针");
        System.out.println("   HashMap：底层是数组+链表+红黑树（JDK1.8+）");
        System.out.println("          初始容量16，负载因子0.75，冲突时形成链表，");
        System.out.println("          链表长度>8且数组长度>64时转为红黑树");
        System.out.println("   HashSet：底层使用HashMap，元素作为key，value是一个固定对象");
        System.out.println("   TreeSet/TreeMap：底层是红黑树，保持元素有序");
        
        System.out.println("\n========== 章节结束 ==========");
    }
    
    // 泛型方法
    public static <T> String printArray(T[] array) {
        StringBuilder sb = new StringBuilder("[");
        for (T element : array) {
            sb.append(element).append(", ");
        }
        if (sb.length() > 1) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append("]");
        return sb.toString();
    }
}
