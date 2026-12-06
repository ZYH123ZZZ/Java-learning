// 题 checkR7B（#7 递归出口，第三骨架：区间收缩，约 25 分钟）
//
// 练什么：递归不一定要"从 i 走到末尾"，也可以"把区间一点点缩小"。这是二分、快排、
//         以后链表分段处理的共同形状。
//
// 要你写：统计 a 里下标 [from, to) 这一段中有几个等于 target 的元素。
//   [from, to) 的意思是：from 那一格算，to 那一格不算。
//   例子：a = {1,2,1,2,1}，from = 0，to = 5，target = 1  →  返回 3
//   区间为空（from >= to）→ 返回 0
//
// 硬规则（4 条）：
//   1. 方法上方先写契约三行：// 区间：________ / 空区间：________ / 每次递归怎么缩：________
//   2. 只许递归。方法里不许出现 for、while。
//   3. 不许用 Stream。
//   4. 先填下面三格预测（就在方法上方），再点运行。
//
// 三问（每题一句，写在下面）：
//   ① 每次递归，区间靠什么变小？停在哪？
//   ② 这题能不能只写一个出口？为什么？
//   ③ from > to 时你的代码会怎样（不是 from == to）？
//
public class checkR7B {

    // 你写

    // 预测① countIn({1,2,1,2,1}, 0, 5, 1) = ______
    // 预测② countIn({1,2,1,2,1}, 2, 2, 1) = ______
    // 预测③ countIn({},          0, 0, 9) = ______

    static int countIn(int[] a, int from, int to, int target) {

        return -1;
    }

    // 三问答案：
    // ①
    // ②
    // ③

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        int[] a1 = {1, 2, 1, 2, 1};
        int[] a2 = {};
        int[] a3 = {2, 2};
        int[] a4 = {1};
        int[] a5 = {1, 1, 1, 1};

        System.out.println("判据1 {1,2,1,2,1} [0,5) target=1   期望 3    → " + countIn(a1, 0, 5, 1));
        System.out.println("判据2 {} [0,0) target=9           期望 0    → " + countIn(a2, 0, 0, 9));
        System.out.println("判据3 {2,2} [0,2) target=1        期望 0    → " + countIn(a3, 0, 2, 1));
        System.out.println("判据4 {1} [0,1) target=1          期望 1    → " + countIn(a4, 0, 1, 1));
        System.out.println("判据5 {1,2,1,2,1} [2,2) target=1  期望 0    → " + countIn(a1, 2, 2, 1));
        System.out.println("判据6 {1,1,1,1} [1,3) target=1    期望 2    → " + countIn(a5, 1, 3, 1));
        System.out.println("判据7 {1,2,1,2,1} [3,1) target=1  期望 0    → " + countIn(a1, 3, 1, 1));
    }
}
