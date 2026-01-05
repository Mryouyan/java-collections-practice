package com.practice.exercises.q31_hashmap; // 题31：HashMap 练习

import com.practice.exercises.common.Student; // 复用 Student 类

import java.util.HashMap; // HashMap 实现
import java.util.Map; // Map 接口

/**
 * 演示 HashMap 的常见键值组合与遍历方式。
 */
public class HashMapPracticeDemo {
    public static void main(String[] args) {
        demoStringToString(); // 字符串->字符串
        demoIntegerToString(); // 整型->字符串
        demoStringToStudent(); // 字符串->自定义对象
        demoStudentToString(); // 自定义对象->字符串
    }

    private static void demoStringToString() {
        Map<String, String> countryCapital = new HashMap<>(); // 创建 HashMap
        countryCapital.put("China", "Beijing"); // put 方法添加键值对
        countryCapital.put("Japan", "Tokyo"); // 再添加一条
        countryCapital.put("USA", "Washington"); // 再添加一条
        System.out.println("String->String: " + countryCapital); // 打印整个 Map
    }

    private static void demoIntegerToString() {
        Map<Integer, String> idName = new HashMap<>(); // 创建 HashMap
        idName.put(1, "Alice"); // 键是整数，值是姓名
        idName.put(2, "Bob"); // 添加第二条
        idName.put(3, "Cathy"); // 添加第三条
        // 遍历 entrySet，更高效地同时拿到键和值
        System.out.println("Integer->String 遍历：");
        for (Map.Entry<Integer, String> entry : idName.entrySet()) { // entrySet 返回键值对视图
            System.out.println("id=" + entry.getKey() + ", name=" + entry.getValue()); // 打印键值对
        }
    }

    private static void demoStringToStudent() {
        Map<String, Student> nameToStudent = new HashMap<>(); // 键是姓名，值是学生对象
        nameToStudent.put("leader", new Student("Leader", 25)); // 添加领导对象
        nameToStudent.put("intern", new Student("Intern", 19)); // 添加实习生
        System.out.println("String->Student: " + nameToStudent); // 打印 Map
    }

    private static void demoStudentToString() {
        Map<Student, String> studentToRole = new HashMap<>(); // 键是学生对象，值是角色
        studentToRole.put(new Student("Alice", 20), "班长"); // 添加键值对
        studentToRole.put(new Student("Bob", 21), "学习委员"); // 添加键值对
        System.out.println("Student->String: " + studentToRole); // 打印 Map
    }
}
