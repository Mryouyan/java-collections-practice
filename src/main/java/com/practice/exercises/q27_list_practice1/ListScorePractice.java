package com.practice.exercises.q27_list_practice1; // 题27：List 综合练习（学生成绩）

import com.practice.exercises.common.Student; // 复用 Student 类

import java.util.ArrayList; // ArrayList 实现
import java.util.List; // List 接口
import java.util.Optional; // Optional 用于安全地处理查找结果

/**
 * 使用 ArrayList 管理学生成绩：
 * 1) 限制班级容量（不超过 14 人）。
 * 2) 计算平均分。
 * 3) 找出高于平均分的学生。
 * 4) 根据姓名更新成绩。
 */
public class ListScorePractice {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(); // 创建一个学生列表
        // 添加若干学生及成绩
        students.add(new Student("Alice", 19, 86.5));
        students.add(new Student("Bob", 20, 73.0));
        students.add(new Student("Cathy", 21, 92.5));
        students.add(new Student("David", 20, 67.0));

        // 尝试添加新学生，先检查容量是否超过 14 人
        addStudentIfRoom(students, new Student("Eva", 22, 88.0)); // 容量足够，添加成功

        // 计算并打印班级平均分
        double average = calculateAverageScore(students); // 计算平均分
        System.out.println("班级平均分：" + average); // 打印平均分

        // 找出高于平均分的学生
        System.out.println("高于平均分的学生：");
        for (Student student : students) { // 遍历学生列表
            if (student.getScore() > average) { // 判断是否高于平均分
                System.out.println(student.getName() + " -> " + student.getScore()); // 打印学生名和成绩
            }
        }

        // 按姓名更新成绩，演示“是否添加/修改某个学生的成绩”的逻辑
        updateScoreByName(students, "Bob", 78.5); // 将 Bob 的成绩更新到 78.5
        updateScoreByName(students, "Zoe", 90); // Zoe 不存在，提示未找到
    }

    private static void addStudentIfRoom(List<Student> students, Student student) {
        int capacityLimit = 14; // 设定班级容量上限
        if (students.size() >= capacityLimit) { // 判断当前人数是否已满
            System.out.println("班级已满，不再添加：" + student.getName()); // 提示未添加
            return; // 直接返回
        }
        students.add(student); // 若未满，则添加
        System.out.println("已添加学生：" + student.getName()); // 提示添加成功
    }

    private static double calculateAverageScore(List<Student> students) {
        if (students.isEmpty()) { // 避免除以 0
            return 0; // 没有学生时返回 0
        }
        double sum = 0; // 初始化总分
        for (Student student : students) { // 遍历累加
            sum += student.getScore(); // 加上当前学生成绩
        }
        return sum / students.size(); // 计算平均值
    }

    private static void updateScoreByName(List<Student> students, String name, double newScore) {
        // 使用流查找匹配的学生姓名，返回 Optional 包装的结果
        Optional<Student> target = students.stream()
                .filter(student -> student.getName().equalsIgnoreCase(name)) // 按姓名忽略大小写匹配
                .findFirst(); // 获取第一个匹配项

        if (target.isPresent()) { // 如果找到学生
            Student oldStudent = target.get(); // 取出旧对象
            // 通过新建对象的方式“更新成绩”（因为 Student 设计为不可变）
            Student updated = new Student(oldStudent.getName(), oldStudent.getAge(), newScore); // 创建新对象
            int index = students.indexOf(oldStudent); // 找到旧对象所在下标
            students.set(index, updated); // 用新对象替换
            System.out.println("已更新 " + name + " 的成绩为 " + newScore); // 打印更新结果
        } else {
            System.out.println("未找到姓名为 " + name + " 的学生，无法更新成绩"); // 未找到时的提示
        }
    }
}
