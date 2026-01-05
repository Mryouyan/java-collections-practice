package com.practice.exercises.q32_treemap; // 题32：TreeMap 练习

import com.practice.exercises.common.Student; // 复用 Student 类

import java.util.Comparator; // Comparator 比较器
import java.util.Map; // Map 接口
import java.util.TreeMap; // TreeMap 实现

/**
 * TreeMap 会按键的“自然顺序”或自定义比较器排序。
 */
public class TreeMapPracticeDemo {
    public static void main(String[] args) {
        demoStringKeySorting(); // 字符串键的自然排序
        demoStudentKeySorting(); // 自定义对象作为键的排序
    }

    private static void demoStringKeySorting() {
        Map<String, String> map = new TreeMap<>(); // 创建 TreeMap，键为字符串，默认按字典序排序
        map.put("c", "C 字母"); // 插入键 c
        map.put("a", "A 字母"); // 插入键 a
        map.put("b", "B 字母"); // 插入键 b
        System.out.println("TreeMap 字符串键排序：" + map); // 打印，观察键自动排序
    }

    private static void demoStudentKeySorting() {
        // 自定义比较器：按年龄升序，再按姓名排序
        Comparator<Student> byAgeThenName = Comparator
                .comparingInt(Student::getAge) // 先比较年龄
                .thenComparing(Student::getName); // 年龄相同按姓名

        Map<Student, String> studentRank = new TreeMap<>(byAgeThenName); // 创建带比较器的 TreeMap
        studentRank.put(new Student("Alice", 20), "大二"); // 添加键值对
        studentRank.put(new Student("Bob", 19), "大一"); // 添加键值对
        studentRank.put(new Student("Cathy", 20), "大二"); // 添加键值对

        System.out.println("TreeMap 自定义对象键排序：" + studentRank); // 打印排序后的结果
    }
}
