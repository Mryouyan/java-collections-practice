package com.practice.exercises.q29_set; // 题29：Set 使用练习

import com.practice.exercises.common.Student; // 复用 Student 类

import java.util.HashSet; // HashSet 实现
import java.util.Set; // Set 接口

/**
 * 展示 Set 的“不允许重复”特性，包含基础类型与自定义对象。
 */
public class SetBasicsDemo {
    public static void main(String[] args) {
        Set<Integer> ids = new HashSet<>(); // 创建存放整数的 HashSet
        ids.add(1); // 添加数字1
        ids.add(2); // 添加数字2
        ids.add(2); // 再次添加2，HashSet 会自动去重
        System.out.println("整数 Set：" + ids); // 打印，观察没有重复的2

        // 存放自定义对象时，equals 和 hashCode 决定“是否重复”
        Set<Student> students = new HashSet<>(); // 创建存放学生的 Set
        students.add(new Student("Alice", 20)); // 添加学生1
        students.add(new Student("Alice", 20)); // 字段相同，因 equals/hashCode 相同，会被视为重复
        students.add(new Student("Bob", 21)); // 添加另一名学生
        System.out.println("学生 Set：" + students); // 打印，观察重复的对象未被保留
    }
}
