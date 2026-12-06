// 题 checkR7（复习 #7 递归出口，C 档，约 20 分钟，闭卷）
//
// 出处：教材第四周练习.md:699-730（sum/fact 的递归写法）、:721（递归出口那一行）。
//
// 要你写一个递归方法：数一数 a 里从第 i 个开始往后，有几个偶数。
//
// 硬规则（5 条）：
//   1. 必须用递归；不许用 for、while、Stream
//   2. 方法上方必须写三行契约注释，模板已经给了，填完再写代码
//   3. 出口只有一个，写清楚"走到哪儿算走完"
//   4. 先填下面三格预测，再点运行
//   5. 只改这一个方法
//
public class checkR7 {

    // 契约（先填这三行，再写代码）
    //   出口：i 走到 a.length 就返回 0
    //   每层：这一格  观察是否是偶数 然后计数，剩下的交给 上一个
    //   整句：返回 数字
    static int countEven(int[] a, int i) {
        if (a.length == 0 || i > a.length) {
            return 0;
        }

        if (i == a.length) {
            return 0;
        }

        int count = countEven(a, i + 1);
        if (a[i] % 2 == 0) {
            count++;
        }
        return count;
    }

    // ===== 三问：在这三行「答：」后面各写一句（不用写代码）=====
    //
    // 问① 出口为什么写成 `i == a.length`，而不是 `i == a.length - 1`？//这里我刚开始没想到会炸
    // 答：因为如果是后面需要判断是否是偶数 前面直接交给统一条件判断就行
    //
    // 问② 要是出口写成 `if (i == a.length - 1) return 0;`，传一个空数组进来会出什么结果？
    // 答：炸
    //
    // 问③ 递归里最容易写错的是哪一步？你以前踩过几次？
    // 答：        int count = countEven(a, i + 1);这一题是这一步

    // ===== 下面不用改 =====
    public static void main(String[] args) {

        // 预测① countEven({2,3,4}, 0) = 2
        // 预测② countEven({}, 0) = 0
        // 预测③ countEven({1,3,5}, 0) = 0

        System.out.println("判据1 混一组:   " + countEven(new int[]{2, 3, 4}, 0) + "    期望 2");
        System.out.println("判据2 空数组:   " + countEven(new int[]{}, 0) + "    期望 0");
        System.out.println("判据3 全奇数:   " + countEven(new int[]{1, 3, 5}, 0) + "    期望 0");
        System.out.println("判据4 只有一个: " + countEven(new int[]{2}, 0) + "    期望 1");
        System.out.println("判据5 全偶数:   " + countEven(new int[]{4, 6, 8}, 0) + "    期望 3");
        System.out.println("判据6 一长串:   " + countEven(new int[]{1, 2, 3, 4, 5, 6}, 0) + "    期望 3");

        int[] big = {2, 4, 7, 9, 10};
        System.out.println("判据7 从中间起: " + countEven(big, 3) + "    期望 1");
    }
}
