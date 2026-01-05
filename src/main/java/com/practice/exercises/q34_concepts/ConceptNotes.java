package com.practice.exercises.q34_concepts; // 题34：概念梳理

/**
 * 通过打印文字的方式，快速回顾常见集合概念。
 * 运行 main 即可在控制台看到总结。
 */
public class ConceptNotes {
    public static void main(String[] args) {
        // HashMap vs Hashtable 的核心区别
        System.out.println("HashMap：非线程安全，允许 null 键和 null 值，性能更好，JDK1.2 引入。");
        System.out.println("Hashtable：线程安全，键和值都不允许为 null，JDK1.0 的遗留类，现已较少使用。");

        // List / Set / Map 的主要差异
        System.out.println("List：有序、可重复，常见实现 ArrayList（动态数组）、LinkedList（链表）。");
        System.out.println("Set：无序或有序（如 TreeSet），不允许重复，依赖 equals/hashCode 或 Comparator 去重与排序。");
        System.out.println("Map：键值对结构，键唯一，值可重复，常见实现 HashMap、TreeMap。");

        // 常见方法与注意点
        System.out.println("Map#get(key)：根据键取值，若键不存在返回 null，避免直接调用方法导致空指针。");
        System.out.println("Set 添加重复元素时会被忽略，可用 size 变化或返回值判断是否成功添加。");
        System.out.println("遍历 Map 推荐使用 entrySet，可同时拿到键和值，性能也更好。");
    }
}
