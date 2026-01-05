package com.practice.exercises.q22_collection; // 题22：Collection 容器基础示例

import com.practice.exercises.common.Student; // 复用公共的学生类

import java.util.ArrayList; // 使用 ArrayList 实现 Collection
import java.util.Collection; // 引入顶层 Collection 接口

/**
 * 演示 Collection 接口的基本使用：存储字符串与自定义对象并遍历。
 * 每一步都带有注释，帮助理解“为什么要这么写”。
 */
public class CollectionBasicsDemo {
    public static void main(String[] args) {
        // 使用多态：声明为 Collection，实际用 ArrayList 实现，方便以后替换其他实现
        Collection<String> languages = new ArrayList<>(); // 创建存放字符串的集合
        languages.add("Java"); // add 方法在末尾追加元素
        languages.add("Python"); // Collection 允许重复，后续List会更强调有序+可重复
        languages.add("Go"); // 再添加一个元素

        System.out.println("遍历字符串集合："); // 输出提示，告诉学习者接下来会看到遍历效果
        for (String language : languages) { // for-each 是 Collection 最常用的遍历方式
            System.out.println("语言：" + language); // 打印每个元素，观察插入顺序被保留
        }

        // 创建存放自定义对象的集合，依旧使用 Collection 作为引用类型
        Collection<Student> students = new ArrayList<>(); // 使用公共 Student 类
        students.add(new Student("Alice", 20)); // 添加第一个学生对象
        students.add(new Student("Bob", 21)); // 再添加一个学生
        students.add(new Student("Cathy", 19)); // 添加第三个学生

        System.out.println("\n遍历自定义对象集合："); // 换行后提示当前阶段
        students.forEach(student -> System.out.println("学生：" + student)); // forEach+lambda 简洁遍历

        // 展示 Collection 的 size 方法，方便学习者了解元素个数
        System.out.println("\n集合大小：" + students.size()); // 调用 size 查看元素数量
    }
}
