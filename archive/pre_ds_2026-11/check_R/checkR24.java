// ============================================================
//  复习卷 #24 · 区间 [from, to)
//  学习 2026-11-23   第一次挂：i < to - 1 少最后一格
//  复查 2026-11-30（第 1 次）
//
//  约定（文档里就这一种，不许换）：
//      from 能取到，to 取不到
//
//  规矩：
//    1. 每个方法第一行上方写一句注释：// [from, to)  from 能取到，to 取不到
//    2. 空区间 from == to 不许特判，靠循环自己不跑
//    3. 越界挡在门口，抛 IllegalArgumentException
//    4. 三问写在注释里
// ============================================================

public class checkR24 {

    // ==================== 4.1 sumRange ====================
    // 把 a 里 [from, to) 这一段加起来。
    //
    // 越界怎么算：from < 0、to > a.length、from > to
    //             这三种都抛 new IllegalArgumentException("区间不合法")
    static int sumRange(int[] a, int from, int to) {
        if (from < 0 || to > a.length || from > to) {
            throw new IllegalArgumentException("区间不合法");
        }
        int sum = 0;
        for (int i = from; i < to; i++) {
            sum += a[i];
        }
        return sum;   // ← 换成你的
    }


    // ==================== 4.2 copyRange ====================
    // 把 a 里 [from, to) 这一段抄成一个新数组返回。
    // 越界规则同上。
    // 空区间返回长度 0 的数组，不是 null。
    static int[] copyRange(int[] a, int from, int to) {
        if (from < 0 || to > a.length || from > to) {
            throw new IllegalArgumentException("区间不合法");
        }
        int[] newA = new int[to - from];
        int j = 0;
        for (int i = from; i < to; i++) {
            newA[j] = a[i];
            j++;
        }
        return newA;   // ← 换成你的
    }


    // ==================== 三问 ====================
    //
    // 三问① from == to 的时候，你的 for 循环跑了几次？
    //       为什么这种情况不用单独写一句 if 去挡？
    //
    //   我的答案：一次 因为这也符合要求
    //
    //
    // 三问② for 里写 i < to 和写 i <= to，差几格？
    //       举个具体数组和 from/to 说清楚差的是哪一格。
    //
    //   我的答案：差一 比如from=2，to=4，实际上求的是2，3两个 但是如果<=就是2，3，4了
    //
    //
    // 三问③ copyRange 返回之后，原来的 a 还能不能接着用？
    //       改返回的那个数组，a 会不会跟着变？为什么？
    //
    //   我的答案：能 不会 因为是一个新数组


    // ==================== 下面是判据，不要改 ====================
    static int score = 0;
    static int total = 0;

    static void check(String what, boolean ok) {
        total++;
        if (ok) score++;
        System.out.println(what + (ok ? "   ✓" : "   ✗"));
    }

    static boolean throwsIAE(int[] a, int from, int to) {
        try {
            sumRange(a, from, to);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        } catch (Exception e) {
            System.out.println("   （抛的是 " + e.getClass().getSimpleName() + "，不是 IllegalArgumentException）");
            return false;
        }
    }

    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 4, 5 };

        System.out.println("===== 4.1 sumRange =====");
        check("sumRange(a,1,4) = 9",   sumRange(a, 1, 4) == 9);
        check("sumRange(a,0,5) = 15",  sumRange(a, 0, 5) == 15);
        check("sumRange(a,2,2) = 0",   sumRange(a, 2, 2) == 0);
        check("sumRange(a,0,0) = 0",   sumRange(a, 0, 0) == 0);
        check("sumRange({},0,0) = 0",  sumRange(new int[]{}, 0, 0) == 0);
        check("sumRange(a,3,4) = 4",   sumRange(a, 3, 4) == 4);

        System.out.println();
        System.out.println("===== 越界 =====");
        check("from < 0 抛异常",        throwsIAE(a, -1, 2));
        check("to > length 抛异常",     throwsIAE(a, 0, 6));
        check("from > to 抛异常",       throwsIAE(a, 2, 1));

        System.out.println();
        System.out.println("===== 4.2 copyRange =====");
        int[] c1 = copyRange(a, 1, 4);
        check("copyRange(a,1,4) 长度 3", c1 != null && c1.length == 3);
        check("copyRange(a,1,4) 内容是 2 3 4",
                c1 != null && c1.length == 3 && c1[0] == 2 && c1[1] == 3 && c1[2] == 4);

        int[] c2 = copyRange(a, 2, 2);
        check("空区间返回长度 0（不是 null）", c2 != null && c2.length == 0);

        int[] c3 = copyRange(a, 0, 5);
        boolean independent = false;
        if (c3 != null && c3.length == 5) {
            c3[0] = 999;
            independent = (a[0] == 1);
        }
        check("改副本不影响原数组", independent);

        System.out.println();
        System.out.println("===== 总分：" + score + " / " + total + " =====");
        if (score == total) {
            System.out.println("主链全过。三问① ② ③ 还没答，答完才算收。");
        } else {
            System.out.println("没过。先别改代码，把错的那几条圈出来想清楚。");
        }
    }
}
