# Java 集合练习工程

- 依据图片中的题号创建了对应包名（q22 ~ q34），每个包都包含带注释的示例代码，便于逐句理解。
- 代码偏向演示与练习，行间注释解释每一步的意图和核心知识点，适合边看边改。

## 运行方式

在仓库根目录执行：

```bash
# 编译到out目录
javac -d out $(find src/main/java -name "*.java")

# 按需运行某个练习的主类，例如：
java -cp out com.practice.exercises.q22_collection.CollectionBasicsDemo
```

## 练习包对照

- `com.practice.exercises.q22_collection`：Collection 容器基础（存储字符串/自定义对象并遍历）
- `com.practice.exercises.q23_list`：List 有序可重复的特性与常用操作
- `com.practice.exercises.q24_arraylist`：ArrayList 的动态数组特性与遍历方式
- `com.practice.exercises.q25_vector`：Vector 线程安全但过时的特性
- `com.practice.exercises.q26_linkedlist`：LinkedList 作为队列/双端队列的常用操作
- `com.practice.exercises.q27_list_practice1`：使用 ArrayList 管理学生成绩并计算班级平均分
- `com.practice.exercises.q28_list_practice2`：List 去重生成 1-20 范围的不重复随机数
- `com.practice.exercises.q29_set`：Set 不允许重复的特性，含自定义对象
- `com.practice.exercises.q30_set_comprehensive`：HashSet/TreeSet 存放自定义对象与偶数去重练习
- `com.practice.exercises.q31_hashmap`：HashMap 多种键值组合与遍历
- `com.practice.exercises.q32_treemap`：TreeMap 按键排序的用法
- `com.practice.exercises.q33_map_practice`：Map 词频统计与集合互转练习
- `com.practice.exercises.q34_concepts`：HashMap vs Hashtable 以及 List/Set/Map 概念对比（代码打印+注释）

可按题号运行对应包下的主类，查看控制台输出并结合注释理解要点。
