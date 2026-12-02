// ============================================================
//  复习卷 #23 · 引用与门牌号（别名 / 浅拷贝 / 深拷贝）
//  学习 2026-11-23   第一次挂：把 int[] b = a 当成复制、术语说错
//  复查 2026-11-30（第 1 次）
//
//  规矩（违反就不算分）：
//    1. 先填【预测】四个数，填完再运行。边填边跑等于没做。
//    2. deepCopy 自己写，不许翻讲义、不许问我。
//    3. 三问写在注释里，不写在纸上拍给我也算。
// ============================================================

import java.util.Arrays;

public class checkR23 {

    // ==================== 第一部分：先填预测 ====================
    //
    // 下面这段代码按顺序在 main 里执行：
    //
    //   Box[] x = { new Box(1), new Box(2) };
    //
    //   Box[] y = x;                              // ← 第 1 行
    //   y[0].v = 9;
    //
    //   Box[] z = Arrays.copyOf(x, x.length);     // ← 第 2 行
    //   z[0].v = 7;
    //
    //   z = new Box[]{ new Box(5) };              // ← 第 3 行
    //   z[0].v = 3;
    //
    //   Box[] w = deepCopy(x);                    // ← 第 4 行
    //   w[0].v = 100;
    //
    // 问：每执行完一行，x[0].v 是多少？

    static int[] 预测 = {
        9,   // 预测1 —— 第 1 行之后，x[0].v = 9
        7,   // 预测2 —— 第 2 行之后，x[0].v = 7
        7,   // 预测3 —— 第 3 行之后，x[0].v = 1
        7    // 预测4 —— 第 4 行之后，x[0].v = 1
    };


    // ==================== 第二部分：写 deepCopy ====================
    // 要求：返回一个全新的数组，里面每个 Box 也必须是新的。
    //       改副本里的 Box，原数组里的不能跟着变。
    static Box[] deepCopy(Box[] src) {
        Box[] new1 = new Box[src.length];
        for (int i = 0; i < src.length; i++) {
            new1[i] = new Box(src[i].v);
        }
        return new1;   // ← 换成你的
    }
    // ==================== 第三部分：三问 ====================
    //
    // 三问① 别名、浅拷贝、"换掉手里的纸"、深拷贝——
    //       这四种情况各自"改一处会不会影响另一处"？一句话一个。
    //
    //   我的答案：会，会，不会，不会
    //
    //
    // 三问② Arrays.copyOf 之后，z == x 吗？z[0] == x[0] 吗？
    //       两个都要答，并说为什么。
    //
    //   我的答案：错 对 因为数组编号是新的但是内容一样
    //
    //
    // 三问③ 实验跑完，原来的 x 还能不能接着用？为什么？
    //
    //   我的答案：能


    // ==================== 下面是判据，不要改 ====================
    public static void main(String[] args) {
        int score = 0;
        int total = 0;

        Box[] x = { new Box(1), new Box(2) };

        Box[] y = x;
        y[0].v = 9;
        int a1 = x[0].v;

        Box[] z = Arrays.copyOf(x, x.length);
        z[0].v = 7;
        int a2 = x[0].v;

        z = new Box[]{ new Box(7) };
        z[0].v = 3;
        int a3 = x[0].v;
        boolean zIsNewArray = (z != x);

        Box[] w = deepCopy(x);
        int a4 = -999;
        boolean wOk = false;
        boolean everyValueOk = false;
        if (w != null && w.length == x.length && w[0] != null) {
            everyValueOk = true;
            for (int i = 0; i < w.length; i++) {
                if (w[i] == null || w[i].v != x[i].v) {
                    everyValueOk = false;
                }
            }
            w[0].v = 100;
            a4 = x[0].v;
            wOk = true;
        }

        int[] actual = { a1, a2, a3, a4 };
        String[] name = { "第1行后 x[0].v", "第2行后 x[0].v", "第3行后 x[0].v", "第4行后 x[0].v" };

        System.out.println("===== 第一部分：四格预测 =====");
        for (int i = 0; i < 4; i++) {
            total++;
            boolean ok = (预测[i] == actual[i]);
            if (ok) score++;
            System.out.println(name[i] + "  你填 " + 预测[i] + "   实际 " + actual[i]
                    + (ok ? "   ✓" : "   ✗"));
        }

        System.out.println();
        System.out.println("===== 第二部分：deepCopy =====");

        total++;
        if (wOk) {
            score++;
            System.out.println("deepCopy 返回可用数组            ✓");
        } else {
            System.out.println("deepCopy 返回 null 或长度不对      ✗");
        }

        total++;
        if (wOk && w != x) {
            score++;
            System.out.println("副本不是原数组本身                ✓");
        } else {
            System.out.println("副本和原数组是同一个              ✗");
        }

        total++;
        if (wOk && w[0] != x[0]) {
            score++;
            System.out.println("副本里的 Box 是新造的             ✓");
        } else {
            System.out.println("副本里的 Box 还是原来那个         ✗");
        }

        total++;
        if (wOk && a4 == 7) {
            score++;
            System.out.println("改副本的 Box，原件没被带着变      ✓");
        } else {
            System.out.println("改副本的 Box，原件也变了          ✗");
        }

        total++;
        if (everyValueOk) {
            score++;
            System.out.println("副本每个 Box 装的值都和原件一样   ✓");
        } else {
            System.out.println("副本有些 Box 装错了值（是不是写死了第 0 个？）✗");
        }

        total++;
        if (zIsNewArray) {
            score++;
            System.out.println("第3行 z 换成了新数组             ✓");
        } else {
            System.out.println("第3行 z 没换成新数组              ✗");
        }

        System.out.println();
        System.out.println("===== 总分：" + score + " / " + total + " =====");
        if (score == total) {
            System.out.println("第一部分与第二部分全过。三问① ② ③ 还没答，答完才算收。");
        } else {
            System.out.println("没过。把错的那几格圈出来，先别改代码，想清楚为什么。");
        }
    }
}


// 题里用到的箱子：v 就是里面装的那个数
class Box {
    int v;
    Box(int v) {
        this.v = v;
    }
}
