// 题 checkR7A（#7 递归出口，第二骨架，约 20 分钟）
//
// 练什么：出口有几种情况、哪一步该"提前收工"不再往下走。
// 上一个骨架是"一路加到底"；这个是"找到就停"。
//
// 要你写：从下标 i 开始，在 a[i..] 里找**第一个** >= limit 的元素，返回它的下标；找不到返回 -1。
//   例子：a = {1,5,9,2}，i = 0，limit = 5  →  返回 1（a[1] 是 5）
//
// 硬规则（4 条）：
//   1. 方法上方先写契约三行：// 返回： / -1 表示：________ / 找到之后：________
//   2. 只许递归。方法里不许出现 for、while。
//   3. 不许用 Stream。
//   4. 先填下面三格预测，再点运行。
//
// 三问（每题一句，写在下面）：
//   ① 这个方法有几个"出口"？分别是什么情况？
//   ② 如果先写 "return firstIndexAtLeast(a, i + 1, limit);" 再判断 a[i]，结果会变成什么？
//   ③ -1 为什么能和"合法下标 0"区分开？
//
public class checkR7A {

    // 你写

    // 预测① firstIndexAtLeast({1,5,9,2}, 0, 5)  = 1
    // 预测② firstIndexAtLeast({1,2,3},   0, 10) = -1
    // 预测③ firstIndexAtLeast({},        0, 0)  = -1

    //返回a[i] // -1表示没有找到 //找到之后返回并结束递归
    static int firstIndexAtLeast(int[] a, int i, int limit) {
        if (a.length <= i) {
            return -1;
        }


        if (a[i] >= limit) {
            return i;
        }
        int count = firstIndexAtLeast(a, i + 1, limit);



        return count;
    }

    // 三问答案：
    // ①两个 超限和找到第一个大于等于limit的数
    // ②会先返回值再比较（不会）
    // ③因为一个是找不到 另一个是0

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        int[] a1 = {1, 5, 9, 2};
        int[] a2 = {1, 2, 3};
        int[] a3 = {};
        int[] a4 = {7};
        int[] a5 = {4, 4, 4};

        // 预测格挪到方法上方了（见 :22）

        System.out.println("判据1 {1,5,9,2} limit=5   期望 1     → " + firstIndexAtLeast(a1, 0, 5));
        System.out.println("判据2 {1,2,3} limit=10    期望 -1    → " + firstIndexAtLeast(a2, 0, 10));
        System.out.println("判据3 {1,2,3} 从1 limit=2 期望 1     → " + firstIndexAtLeast(a2, 1, 2));
        System.out.println("判据4 {} limit=0          期望 -1    → " + firstIndexAtLeast(a3, 0, 0));
        System.out.println("判据5 {7} limit=7         期望 0     → " + firstIndexAtLeast(a4, 0, 7));
        System.out.println("判据6 {4,4,4} limit=4     期望 0     → " + firstIndexAtLeast(a5, 0, 4));
        System.out.println("判据7 {1,2,5} limit=5     期望 2     → " + firstIndexAtLeast(new int[]{1, 2, 5}, 0, 5));
    }
}
