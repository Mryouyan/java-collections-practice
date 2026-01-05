package com.practice.exercises.q30_set_comprehensive; // 题30：Set 综合练习

import com.practice.exercises.common.Student; // 复用 Student 类

import java.util.HashSet; // HashSet 实现
import java.util.Random; // 随机数生成器
import java.util.Set; // Set 接口
import java.util.TreeSet; // TreeSet 实现

/**
 * 综合演示 HashSet 与 TreeSet：
 * 1) HashSet 存放自定义对象，依赖 equals/hashCode 去重。
 * 2) TreeSet 存放自定义对象，要求对象实现 Comparable 或提供 Comparator。
 * 3) 生成 1-20 范围的不重复偶数集合。
 */
public class SetComprehensiveDemo {
    public static void main(String[] args) {
        demoHashSetWithStudents(); // 调用 HashSet 示例
        demoTreeSetWithStudents(); // 调用 TreeSet 示例
        demoEvenNumbers(); // 调用偶数去重示例
    }

    private static void demoHashSetWithStudents() {
        Set<Student> hashSet = new HashSet<>(); // 创建 HashSet
        hashSet.add(new Student("Alice", 20)); // 添加学生1
        hashSet.add(new Student("Alice", 20)); // 字段相同，会被视为重复
        hashSet.add(new Student("Bob", 22)); // 添加学生2
        System.out.println("HashSet（自定义对象去重）：" + hashSet); // 打印结果，观察重复被去掉
    }

    private static void demoTreeSetWithStudents() {
        // TreeSet 依赖元素的可比较性：Student 已实现 Comparable，按姓名->年龄->成绩排序
        Set<Student> treeSet = new TreeSet<>(); // 创建 TreeSet
        treeSet.add(new Student("Cathy", 19)); // 添加元素
        treeSet.add(new Student("Andy", 21)); // 添加元素
        treeSet.add(new Student("Bella", 20)); // 添加元素

        System.out.println("TreeSet（按 Student 自然顺序排序）：" + treeSet); // 打印有序结果

        // 也可以传入 Comparator 重新定义排序规则，例如按年龄降序
        Set<Student> ageDescSet = new TreeSet<>(
                (s1, s2) -> Integer.compare(s2.getAge(), s1.getAge()) // 自定义比较器：年龄从大到小
        );
        ageDescSet.add(new Student("Derek", 23)); // 添加
        ageDescSet.add(new Student("Emily", 19)); // 添加
        ageDescSet.add(new Student("Frank", 21)); // 添加
        System.out.println("TreeSet（按年龄降序）：" + ageDescSet); // 打印按年龄排序的结果
    }

    private static void demoEvenNumbers() {
        Set<Integer> evenNumbers = new HashSet<>(); // 使用 HashSet 去重
        Random random = new Random(); // 创建随机数生成器
        // 持续生成，直到收集到 5 个不重复偶数
        while (evenNumbers.size() < 5) { // 控制循环
            int candidate = random.nextInt(20) + 1; // 生成 1-20 的随机数
            if (candidate % 2 == 0) { // 只保留偶数
                evenNumbers.add(candidate); // 加入 Set，自动去重
            }
        }
        System.out.println("1-20 不重复偶数集合：" + evenNumbers); // 打印集合
    }
}
