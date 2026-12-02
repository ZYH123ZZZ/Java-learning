// 题 learn1_9A（1.9 事实 vs 自己定的规矩，改错题，约 25 分钟）
//
// 练什么：分清两件事——
//   事实（跑一次就定死，教材上写着）：数组 `a` 有 a.length 个格子，
//        最大下标是 a.length - 1；下标超出这个范围，运行时直接抛异常。
//   规矩（每道题自己写一行，不定就出错）：这道题里 `to` 这个参数，
//        到底算不算在要数的范围里。
//
// 下面这个方法有两处问题，改完要能过 6 条判据。
// 题目要求：数 a[from] 到 a[to-1] 里，有多少个数字落在 [lo, hi] 这个范围（两端都算）。
//           合法输入：0 <= from <= to <= a.length
//
// 硬规则（4 条）：
//   1. 只改 countInRange 这一个方法，类、main、判据都不许动
//   2. 不许用 Arrays.* / Stream / Collections
//   3. 先填下面两行预测，再点运行
//   4. for 循环上面加一行注释，写死你怎么理解 to（这就是"规矩"那句）
//
// 出处：`数据结构前_大白话版_2026-11-23.md:252` 1.9 节；数组长度与最大下标 `第二周练习.md:120`
//
public class learn1_9A {

    // 你改
    static int countInRange(int[] a, int from, int to, int lo, int hi) {
        int c = 0;
        // 你写规矩
        //to就是像length一样的数 并非从0开始 而是从1开始 所以要想通过数组就要 - 1
        for (int i = from; i < to; i++) {//(<=) -> (<)
            int v = a[i];
            if (v >= lo && v <= hi) {//(<) -> (<=)
                c++;
            }
        }
        return c;
    }

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        int[] a = {5, 1, 9, 3};

        // 预测① countInRange({5,1,9,3}, 0, 4, 2, 6) = 2
        // 预测② countInRange({4,4,4}, 0, 3, 4, 4)     = 3

        System.out.println("判据1 一般情况：     " + countInRange(a, 0, 4, 2, 6) + "    期望 2");
        System.out.println("判据2 全范围 [1,9]： " + countInRange(a, 0, 4, 1, 9) + "    期望 4");
        System.out.println("判据3 空数组：       " + countInRange(new int[0], 0, 0, 0, 9) + "    期望 0");
        System.out.println("判据4 空区间：       " + countInRange(new int[]{1, 2}, 1, 1, 0, 9) + "    期望 0");
        System.out.println("判据5 相等要算进去： " + countInRange(new int[]{4, 4, 4}, 0, 3, 4, 4) + "    期望 3");

        int[] keep = {4, 4, 4};
        countInRange(keep, 0, 3, 4, 4);
        System.out.println("判据6 原数组没被改： " + java.util.Arrays.toString(keep) + "    期望 [4, 4, 4]");

        // 三问（各一句，写在下面注释里就行）
        // 问1：a.length 是"最后一格的下标"还是"格子个数"？
        // 答：格子个数
        // 问2：i <= to 为什么在 to = a.length 时会崩？
        // 答：因为to是格子个数 而格子个数总是比下标多一个
    }
}
