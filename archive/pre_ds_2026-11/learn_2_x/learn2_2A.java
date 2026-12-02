// 题 2.2A —— 给 Score 装"比大小开关"（约 10 分钟）
// 你只写一处：class Score 里的 compareTo。
// main 我全给好了，不用改，也不要问 ArrayList 怎么写，今天不讲那个。
//
// 规则：
//   1. 按 points 从小到大（升序）
//   2. compareTo 里只许出现 this.points 和 o.points 的比较
//   3. 三问③写在文件最下面那行注释里
import java.util.ArrayList;
import java.util.Collections;

public class learn2_2A {

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        ArrayList<Score> list = new ArrayList<>();
        list.add(new Score("张三", 82));
        list.add(new Score("李四", 95));
        list.add(new Score("王五", 71));
        list.add(new Score("赵六", 82));

        Collections.sort(list);
        for (Score s : list) {
            System.out.println(s.name + " " + s.points);
        }
    }
}

class Score implements Comparable<Score> {
    String name;
    int points;

    Score(String name, int points) {
        this.name = name;
        this.points = points;
    }

    // 你写这里
    @Override
    public int compareTo(Score o) {
        if (this.points < o.points) {
            return 1;
        }
        if (this.points > o.points) {
            return -1;
        }
        return 0;
        // 你写
    }
}

// 三问③：Collections.sort 跑完以后，list 里装的那四个 Score 还是原来那四个对象吗？
// 我的答案：是的 但是会被排序
