// 题 2.3A —— Collections.sort 的两种写法
//
// 写对了跑出来应该是这三对
//   判据1 你得到 [王五 71 | 张三 82 | 赵六 82 | 李四 95]
//   判据2 你得到 [张三 82 | 李四 95 | 王五 71 | 赵六 82]
//   判据3 你得到 [李四 95 | 赵六 82 | 张三 82 | 王五 71]
//
// 你要写三处，都标了 TODO
//   ① class Student 的 compareTo —— 按分数升序；分数相同按名字升序
//   ② main 里第一个 Collections.sort(list2, …) —— 按名字升序
//   ③ main 里第二个 Collections.sort(list3, …) —— 按分数降序
//
// 名字这一项就用 String 自带的 compareTo（姓名是 String，它自己会比）
//
// 禁：不许改判据、不许改 makeList、不许用 Arrays.sort
//
// ==================================================================
// 三问（写完再答，写在文件末尾的答格里）
//   ① compareTo 和 Comparator 都能决定谁前谁后，为什么还需要第二种？
//   ② (x, y) -> x.score - y.score 里，x 和 y 是什么类型？编译器怎么知道的？
//   ③ 把类头上的 implements Comparable<Student> 和整个 compareTo 方法删掉，
//      main 里的 Collections.sort(list1) 还能编译吗？为什么？
// ==================================================================

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class learn2_3A {

    static List<Student> makeList() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("李四", 95));
        list.add(new Student("赵六", 82));
        list.add(new Student("王五", 71));
        list.add(new Student("张三", 82));
        return list;
    }

    public static void main(String[] args) {

        // ---- 判据 1：用类自己的比大小开关 ----
        List<Student> list1 = makeList();
        Collections.sort(list1);
        judge(1, list1, "王五 71 | 张三 82 | 赵六 82 | 李四 95");

        // ---- 判据 2：临场给一条规矩，按名字升序 ----
        List<Student> list2 = makeList();
        Collections.sort(list2, (x, y) -> x.name.compareTo(y.name));
        judge(2, list2, "张三 82 | 李四 95 | 王五 71 | 赵六 82");

        // ---- 判据 3：临场给一条规矩，按分数降序 ----
        List<Student> list3 = makeList();
        Collections.sort(list3, (x, y) -> y.compareTo(x));
        judge(3, list3, "李四 95 | 赵六 82 | 张三 82 | 王五 71");
    }

    // ---- 下面不用动 ----
    static void judge(int no, List<Student> list, String want) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(" | ");
            }
            sb.append(list.get(i));
        }
        String got = sb.toString();
        System.out.println("判据" + no + " 你得到 [" + got + "]");
        System.out.println("      期望   [" + want + "]  " + (got.equals(want) ? "✓" : "✗"));
        System.out.println();
    }
}

class Student implements Comparable<Student> {

    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String toString() {
        return name + " " + score;
    }

    @Override
    public int compareTo(Student o) {
        if (score > o.score) {
            return 1;
        }
        if (score < o.score) {
            return -1;
        }
        return name.compareTo(o.name);
    }
}

// ==================================================================
// 三问答案
//
// ①可以自定义方法
//
// ②Student 因为前面写出来的list里面装的全是list
//
// ③能 因为String一类的本来就有compareTo
//
// ==================================================================
