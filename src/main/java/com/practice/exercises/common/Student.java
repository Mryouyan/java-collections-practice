package com.practice.exercises.common; // 声明包名，方便在不同练习中重复使用同一个学生类

import java.util.Objects; // 导入Objects工具类，便于实现equals和hashCode

/**
 * 基础的学生类，包含名字、年龄和可选的成绩。
 * 实现了Comparable，便于在TreeSet、TreeMap等需要排序的容器中使用。
 */
public class Student implements Comparable<Student> {
    private final String name; // 学生姓名，使用final表示创建后不再修改，便于保持不可变
    private final int age; // 学生年龄
    private final double score; // 成绩字段，可用于需要成绩的练习

    // 提供只包含姓名和年龄的构造方法，适用于不关注成绩的练习
    public Student(String name, int age) {
        this(name, age, 0); // 复用三个参数的构造方法，减少重复代码
    }

    // 提供包含姓名、年龄和成绩的构造方法，便于成绩相关的练习
    public Student(String name, int age, double score) {
        this.name = name; // 记录姓名
        this.age = age; // 记录年龄
        this.score = score; // 记录成绩
    }

    // 提供getter，方便外部读取字段，同时保持对象本身不可变
    public String getName() {
        return name; // 返回姓名
    }

    public int getAge() {
        return age; // 返回年龄
    }

    public double getScore() {
        return score; // 返回成绩
    }

    @Override
    public int compareTo(Student other) {
        // 先按姓名字典序比较，再按年龄比较，最后按成绩比较，确保TreeSet/TreeMap有稳定顺序
        int nameCompare = this.name.compareTo(other.name); // 比较姓名
        if (nameCompare != 0) {
            return nameCompare; // 如果姓名不同，直接返回比较结果
        }
        int ageCompare = Integer.compare(this.age, other.age); // 姓名相同则比较年龄
        if (ageCompare != 0) {
            return ageCompare; // 如果年龄不同，返回比较结果
        }
        return Double.compare(this.score, other.score); // 姓名和年龄都相同则比较成绩
    }

    @Override
    public boolean equals(Object o) {
        // 先判断引用是否相同，可快速处理同一个对象的比较
        if (this == o) return true; // 同一引用必然相等
        // 再判断类型是否匹配，不是同类型直接返回false
        if (o == null || getClass() != o.getClass()) return false; // 类型不一致不相等
        Student student = (Student) o; // 安全地向下转型
        // 对比关键字段，决定“相等”的业务含义：这里使用姓名、年龄和成绩
        return age == student.age
                && Double.compare(student.score, score) == 0
                && Objects.equals(name, student.name); // 比较字段
    }

    @Override
    public int hashCode() {
        // 使用Objects.hash组合关键字段，保证与equals保持一致
        return Objects.hash(name, age, score); // 生成哈希值
    }

    @Override
    public String toString() {
        // 友好的字符串表示，便于调试和输出
        return "Student{name='" + name + '\'' + ", age=" + age + ", score=" + score + '}'; // 返回拼接后的描述
    }
}
