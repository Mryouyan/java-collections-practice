package com.practice.exercises.q33_map_practice; // 题33：Map 综合练习

import java.util.ArrayList; // ArrayList 实现
import java.util.HashMap; // HashMap 实现
import java.util.LinkedHashMap; // LinkedHashMap 保留插入顺序
import java.util.List; // List 接口
import java.util.Map; // Map 接口

/**
 * 1) 统计字符串中各字母出现次数。
 * 2) 演示数组 -> HashMap -> ArrayList -> HashMap 的互转思路。
 */
public class MapComprehensivePractice {
    public static void main(String[] args) {
        countCharacters("aababcbacbabcde"); // 调用词频统计
        convertBetweenCollections(); // 调用集合互转示例
    }

    private static void countCharacters(String text) {
        Map<Character, Integer> counter = new HashMap<>(); // 创建计数用的 Map
        for (char ch : text.toCharArray()) { // 遍历字符串的每个字符
            int oldCount = counter.getOrDefault(ch, 0); // 如果不存在则默认 0
            counter.put(ch, oldCount + 1); // 次数加 1 后重新放回 Map
        }
        System.out.println("字符出现次数：" + counter); // 打印统计结果
    }

    private static void convertBetweenCollections() {
        String[] fruits = {"apple", "banana", "cherry"}; // 原始数组

        // 数组 -> HashMap（使用下标作为键）
        Map<Integer, String> indexToFruit = new HashMap<>(); // 创建 Map
        for (int i = 0; i < fruits.length; i++) { // 遍历数组
            indexToFruit.put(i, fruits[i]); // 以下标为键，元素为值
        }
        System.out.println("数组转 HashMap：" + indexToFruit); // 打印转换结果

        // HashMap -> ArrayList（将 entry 集合转换为列表）
        List<Map.Entry<Integer, String>> entryList = new ArrayList<>(indexToFruit.entrySet()); // Map 的 entrySet 是一个集合，直接放入 ArrayList
        System.out.println("HashMap 转 ArrayList：" + entryList); // 打印列表

        // ArrayList -> HashMap（按列表顺序重新放入 LinkedHashMap，保持顺序）
        Map<Integer, String> backToMap = new LinkedHashMap<>(); // 使用 LinkedHashMap 保留顺序
        for (Map.Entry<Integer, String> entry : entryList) { // 遍历列表中的每个 entry
            backToMap.put(entry.getKey(), entry.getValue()); // 放入新的 Map
        }
        System.out.println("ArrayList 再转回 HashMap：" + backToMap); // 打印最终结果
    }
}
