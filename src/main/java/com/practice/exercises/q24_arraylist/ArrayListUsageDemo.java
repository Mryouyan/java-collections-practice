package com.practice.exercises.q24_arraylist; // 题24：ArrayList 练习

import com.practice.exercises.common.Student; // 复用公共 Student 类

import java.util.ArrayList; // ArrayList 实现类
import java.util.Iterator; // 迭代器接口
import java.util.List; // List 接口

/**
 * 通过 ArrayList 展示动态数组的特点，以及两种常见遍历方式。
 */
public class ArrayListUsageDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(); // 创建一个存放整数的 ArrayList
        numbers.add(10); // 添加元素
        numbers.add(20); // 再添加一个
        numbers.add(30); // 再添加一个

        System.out.println("ArrayList（整数）：" + numbers); // 直接打印查看内部顺序

        // 迭代器遍历，适合在遍历过程中安全地删除元素
        System.out.println("迭代器遍历整数：");
        Iterator<Integer> numberIterator = numbers.iterator(); // 获取迭代器
        while (numberIterator.hasNext()) { // 判断是否还有下一个元素
            Integer value = numberIterator.next(); // 取出当前元素
            System.out.println("当前值：" + value); // 输出当前值
        }

        // 存储自定义对象的 ArrayList
        List<Student> students = new ArrayList<>(); // 创建学生列表
        students.add(new Student("Lily", 18)); // 添加学生对象
        students.add(new Student("Mark", 22)); // 再添加一个
        students.add(new Student("Nina", 19)); // 再添加一个

        System.out.println("\nArrayList（学生）for-each 遍历：");
        for (Student student : students) { // for-each 遍历更简洁
            System.out.println("学生：" + student); // 打印学生
        }
    }
}

