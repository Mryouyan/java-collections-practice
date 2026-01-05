package com.practice.exercises.q23_list; // 题23：List 练习，突出有序+可重复

import java.util.ArrayList; // 选择 ArrayList 作为 List 实现
import java.util.List; // List 接口

/**
 * 展示 List 的有序、可重复特性以及按下标操作的常见方法。
 */
public class ListBasicsDemo {
    public static void main(String[] args) {
        List<String> todoList = new ArrayList<>(); // 创建一个待办事项列表，保持插入顺序
        todoList.add("阅读集合框架概览"); // 添加第1条待办
        todoList.add("练习 List 增删改查"); // 添加第2条待办
        todoList.add("复习迭代器使用"); // 添加第3条待办
        todoList.add("练习 List 增删改查"); // 再次添加相同内容，证明 List 允许重复

        System.out.println("原始列表：" + todoList); // 直接打印列表，观察顺序与重复

        todoList.add(1, "在指定位置插入内容"); // 使用带下标的 add，在索引1插入新元素
        System.out.println("插入后的列表：" + todoList); // 再次打印，验证插入后的顺序变化

        String firstTask = todoList.get(0); // 使用 get 按下标读取第0个元素
        System.out.println("第一个任务：" + firstTask); // 输出读取结果

        todoList.set(0, "用 set 修改第一个任务"); // 使用 set 修改指定位置的元素
        System.out.println("修改后的列表：" + todoList); // 打印修改效果

        todoList.remove(2); // 按下标删除索引2的元素，展示 remove(int index) 用法
        System.out.println("删除后的列表：" + todoList); // 打印删除后的列表

        // 使用 for 索引遍历，演示如何同时拿到下标与元素
        System.out.println("按下标遍历：");
        for (int i = 0; i < todoList.size(); i++) { // 经典 for 循环
            System.out.println("索引 " + i + " -> " + todoList.get(i)); // 输出索引和对应元素
        }
    }
}
