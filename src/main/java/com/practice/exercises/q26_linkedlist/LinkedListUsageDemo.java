package com.practice.exercises.q26_linkedlist; // 题26：LinkedList 练习

import java.util.LinkedList; // LinkedList 实现
import java.util.Queue; // Queue 接口，用来展示队列用法
import java.util.Deque; // Deque 接口，用来展示双端队列用法

/**
 * 通过队列/双端队列视角理解 LinkedList。
 */
public class LinkedListUsageDemo {
    public static void main(String[] args) {
        // 作为队列：先进先出
        Queue<String> queue = new LinkedList<>(); // 使用接口引用，强调“按需替换实现”
        queue.offer("第1个任务"); // offer 往队尾放入元素
        queue.offer("第2个任务"); // 再放入一个
        queue.offer("第3个任务"); // 再放入一个

        System.out.println("队列模式：");
        while (!queue.isEmpty()) { // 只要不为空就持续取出
            System.out.println("处理：" + queue.poll()); // poll 从队首取出元素，取完返回 null
        }

        // 作为双端队列：同时支持头尾操作
        Deque<String> deque = new LinkedList<>(); // 使用 Deque 接口引用
        deque.addFirst("头部插入"); // 在头部插入
        deque.addLast("尾部插入"); // 在尾部插入
        deque.push("栈式压入"); // push 等价于 addFirst，可模拟栈

        System.out.println("\n双端队列模式：");
        System.out.println("peekFirst -> " + deque.peekFirst()); // 查看头部但不移除
        System.out.println("peekLast -> " + deque.peekLast()); // 查看尾部但不移除
        System.out.println("pop -> " + deque.pop()); // pop 等价于从头部弹出
        System.out.println("pollLast -> " + deque.pollLast()); // 从尾部弹出
        System.out.println("剩余元素：" + deque); // 打印剩余元素，观察操作后的状态
    }
}
