package com.practice.exercises.q28_list_practice2; // 题28：List 去重练习

import java.util.ArrayList; // ArrayList 实现
import java.util.Collections; // Collections 工具类
import java.util.List; // List 接口
import java.util.Random; // Random 随机数生成器

/**
 * 生成 1-20 范围的不重复随机数，使用 List + contains 去重。
 */
public class UniqueRandomListDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(); // 用于存放随机数的列表
        Random random = new Random(); // 创建随机数生成器

        // 持续生成，直到列表包含 10 个不重复的数字
        while (numbers.size() < 10) { // 控制循环次数
            int candidate = random.nextInt(20) + 1; // 生成 1-20 之间的随机数
            if (!numbers.contains(candidate)) { // 如果列表中没有这个数字
                numbers.add(candidate); // 添加到列表
            } // 若已存在则忽略，本次循环结束
        }

        System.out.println("原始随机顺序：" + numbers); // 打印生成的随机顺序

        Collections.sort(numbers); // 使用工具类排序，便于观察去重结果
        System.out.println("排序后结果：" + numbers); // 打印排序后的列表
    }
}
