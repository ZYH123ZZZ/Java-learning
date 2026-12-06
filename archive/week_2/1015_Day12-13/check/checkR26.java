// ============================================================
// 复习卷 checkR26 —— 台账 #28「复杂度直觉（数内层跑几次）」
// 到期：2026-12-01（第 1 次复习）
//
// 规则：
//   1. 只填下面六个数字（跑几次），不写任何代码。
//   2. 六个数字填完，才允许运行。
//   3. 填错不用改，直接跑，看真实值。我要的是你的直觉，不是正确答案。
//
// 上次记录（11-24）：6A 把两层折成单层、预测空着；6B 预测三格错。
// 所以这次改了个格式：不让你说"O(n²)"，让你直接给数字。
// ============================================================

public class checkR26 {

    public static void main(String[] args) {

        // ============================================================
        // 预测区 —— 六格，填"内层代码总共被执行了几次"
        //
        // 下面每一段都是 n = 5。填具体数字，不要填 O(xxx)。
        // ============================================================

        // ---- 第一段 ----
        // count = 0;
        // for (int i = 0; i < 5; i++) {
        //     for (int j = 0; j < 3; j++) {
        //         count++;
        //     }
        // }
        int ans1 = 15;

        // ---- 第二段 ----
        // count = 0;
        // for (int i = 0; i < 5; i++) {
        //     for (int j = i; j < 5; j++) {
        //         count++;
        //     }
        // }
        int ans2 = 15;

        // ---- 第三段 ----
        // count = 0;
        // for (int i = 0; i < 5; i++) {
        //     for (int j = 0; j < i; j++) {
        //         count++;
        //     }
        // }
        int ans3 = 10;

        // ---- 第四段 ----
        // count = 0;
        // for (int i = 0; i < 5; i++) {
        //     for (int j = 0; j < 100; j++) {
        //         count++;
        //     }
        // }
        int ans4 = 500;

        // ---- 第五段 ----
        // count = 0;
        // for (int i = 0; i < 5; i++) {
        //     for (int j = i; j < 5; j++) {
        //         for (int k = 0; k < j; k++) {
        //             count++;
        //         }
        //     }
        // }
        int ans5 = 40;

        // ---- 第六段 ----
        // count = 0;
        // for (int i = 1; i <= 5; i++) {
        //     for (int j = 0; j < i * i; j++) {
        //         count++;
        //     }
        // }
        int ans6 = 55;


        // ============================================================
        // 三问（写在下面注释里，六个数字填完再写）
        // ============================================================
        // ① 第一段和第二段的次数一样，但两种写法长得完全不同。为什么它们都是 O(n²)？
        //    我的答案： 因为两个有不同的限制
        //
        // ② 第四段跑了多少次？如果 n 从 5 变成 1000，它跑几次？它还是 O(n²) 吗？
        //    我的答案：跑1000 * 100次 O(n³)
        //
        // ③ 第六段里内层是 i*i。n = 100 时大约跑几次？它是 O(n²) 还是 O(n³)？
        //    我的答案：O(n³)


        System.out.println("========== 实际值 ==========");
        System.out.println("第一段 预测 " + ans1 + "  实际 " + seg1() + mark(ans1, seg1()));
        System.out.println("第二段 预测 " + ans2 + "  实际 " + seg2() + mark(ans2, seg2()));
        System.out.println("第三段 预测 " + ans3 + "  实际 " + seg3() + mark(ans3, seg3()));
        System.out.println("第四段 预测 " + ans4 + "  实际 " + seg4() + mark(ans4, seg4()));
        System.out.println("第五段 预测 " + ans5 + "  实际 " + seg5() + mark(ans5, seg5()));
        System.out.println("第六段 预测 " + ans6 + "  实际 " + seg6() + mark(ans6, seg6()));

        System.out.println();
        System.out.println("========== 数字背后的形状 ==========");
        System.out.println("第一段 5 x 3            = 15   （定数层）");
        System.out.println("第二段 5 + 4 + 3 + 2 + 1 = 15   （三角）");
        System.out.println("第三段 0 + 1 + 2 + 3 + 4 = 10   （三角，少一行）");
        System.out.println("第四段 5 x 100          = 500  （定数层，但常数大）");
        System.out.println("第五段                   = " + seg5() + " （三角套三角）");
        System.out.println("第六段 1+4+9+16+25      = 55   （平方和）");

        System.out.println();
        System.out.println("========== 同样的形状，n 翻倍会怎样 ==========");
        System.out.println("n      第一段(n*3)  第二段(n(n+1)/2)  第六段(n(n+1)(2n+1)/6)");
        int[] ns = {5, 10, 20, 40, 100};
        for (int n : ns) {
            System.out.printf("%-6d %-13d %-17d %d%n",
                    n,
                    n * 3,
                    n * (n + 1) / 2,
                    n * (n + 1) * (2 * n + 1) / 6);
        }
    }

    static String mark(int pred, int real) {
        return pred == real ? "  ✓" : "  ✗";
    }

    static int seg1() {
        int c = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) { c++; }
        }
        return c;
    }

    static int seg2() {
        int c = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = i; j < 5; j++) { c++; }
        }
        return c;
    }

    static int seg3() {
        int c = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i; j++) { c++; }
        }
        return c;
    }

    static int seg4() {
        int c = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 100; j++) { c++; }
        }
        return c;
    }

    static int seg5() {
        int c = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = i; j < 5; j++) {
                for (int k = 0; k < j; k++) { c++; }
            }
        }
        return c;
    }

    static int seg6() {
        int c = 0;
        for (int i = 1; i <= 5; i++) {
            for (int j = 0; j < i * i; j++) { c++; }
        }
        return c;
    }
}
