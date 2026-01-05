package com.practice.exercises.q25_vector; // 题25：Vector 练习（可选）

import java.util.List; // List 接口
import java.util.Vector; // 早期的线程安全 List 实现

/**
 * 展示 Vector 的用法，并在注释中说明它与 ArrayList 的区别。
 */
public class VectorUsageDemo {
    public static void main(String[] args) {
        List<String> messages = new Vector<>(); // 使用 Vector 创建线程安全的列表
        messages.add("Vector 的方法是同步的，线程安全"); // 添加元素并附带知识点
        messages.add("但大多数场景推荐使用 ArrayList + Collections.synchronizedList"); // 说明现代替代方案
        messages.add("Vector 仍然支持按下标访问和遍历"); // 提醒操作方式与 ArrayList 类似

        System.out.println("Vector 内容：" + messages); // 打印 Vector 的内容

        // 使用传统 for 循环，证明与 ArrayList 的 API 兼容
        for (int i = 0; i < messages.size(); i++) { // 按下标遍历
            System.out.println("索引 " + i + " -> " + messages.get(i)); // 输出每个元素
        }
    }
}
