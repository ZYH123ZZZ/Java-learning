// 复查卷 R33（2026-12-05，第 1 次复查）· Collections.sort 两种写法
// 覆盖：#33
//
// 闭卷。不许翻 第六周 / 以前的 checkR33*。
// 时间：40 分钟。
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C

import java.util.*;
import java.util.stream.Collectors;

// ===== 1. Comparable =====
class Student implements Comparable<Student> {
    int score;
    String name;

    // TODO 构造方法
    // TODO compareTo：按分数升序；分数一样怎么排你定，写一行注释说明
    //   （下面这个是占位，把 return 那行换成你的实现，别只删掉）

    Student(int score, String name) {
        this.score = score;
        this.name = name;
    }

    @Override
    public int compareTo(Student o) {
        if (score > o.score) {
            return 1;
        }
        if (score < o.score) {
            return -1;
        }
        return 0;
    }

    void print1() {
        System.out.println("score = " + score + " name = " + name);
    }

}

public class R33 {

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        // 往里放 4 个：张三 90、李四 70、王五 90、赵六 60
        list.add(new Student(90, "张三"));
        list.add(new Student(70, "李四"));
        list.add(new Student(90, "王五"));
        list.add(new Student(60, "赵六"));


        // ===== 2. 同一个 list，用 lambda 再按分数降序排一遍 =====
        // 不许新建 List，就在 list 上排。写在这里：

        Collections.sort(list, (a, b) -> b.score - a.score);
        for (Student s : list) {
            s.print1();
        }

        // ===== 3. 两种混用 =====
        // 如果 compareTo 写的是升序，而 sort 里传了降序的 Comparator，
        // 最后结果听谁的？一行答：
        //   你的答案：sort

        // ===== 4. 字符串排序 =====
        // {"banana", "an", "cherry", "apple"}：先按长度升序，长度一样按字母升序。
        // 写在这里：先用Collections.sort升序 然后用compareTo 匿名内部类
        List<String> li1 = new ArrayList<>(List.of("banana", "an", "cherry", "apple"));
        Collections.sort(li1,(a,b)->{
            if (a.length() == b.length()) {
                return a.compareTo(b);
            }
            return a.length() - b.length();
        });
    }
}
