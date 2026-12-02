// 1.8 递归返回值三态（约 25 分钟）
//
// 已学过，这一节不重讲，直接查。
//
// 要你写一个递归方法：返回 a[i] 到 a[末尾] 里最大的那个数。
//   走到没有元素了（i 越界）→ 返回 null，表示"这一段没有结果"
//
// 硬规则（4 条）：
//   1. 方法正上方必须写一行契约注释，照着下面这个格式填满三态：
//        // 返回：_____ 有效值 / _____ = 没有 / _____ = 合法空
//      写不出来就先别写方法体
//   2. 只能用递归，不许 for / while
//   3. 先填三行预测，再点运行
//   4. 不许用 Stream，不许用 Math.max
//
// 另外在下面「问」那里各写一句中文回答。
//
public class learn1_8A {


    // 返回：比较的大值 有效值 / i越界 = 没有 / a空 = 没有
    static Integer maxOf(int[] a, int i) {

        if (a.length == 0) {
            return null;
        }

        if (i >= a.length) {
            return null;
        }

        if (i == a.length - 1) {
            return a[i];
        }

        Integer in = maxOf(a, i + 1);

        if (a[i] > in) {
            return a[i];
        } else if (a[i] < in) {
            return in;
        }
        return a[i];
    }

    // 问①：这里为什么不能用 0 表示"这一段没有结果"？
    // 答 全负数时0会被当成答案

    // 问②：父层拿到 null 之后，必须做什么才不会再出第二个错？
    // 答：设置守卫

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        int[] a = {3, 9, 2};
        int[] neg = {-5, -9, -2};
        int[] one = {7};
        int[] same = {2, 2, 2};
        int[] two = {1, 4};

        // 预测① maxOf(a, 0)    = ______
        // 预测② maxOf(neg, 0)  = ______
        // 预测③ maxOf(new int[0], 0) = ______

        // 判据1 期望：9
        System.out.println("判据1: " + maxOf(a, 0));

        // 判据2 期望：-2   ← 全负数的段，能查住"用 0 当没有"的写法
        System.out.println("判据2: " + maxOf(neg, 0));

        // 判据3 期望：null
        System.out.println("判据3: " + maxOf(new int[0], 0));

        // 判据4 期望：7
        System.out.println("判据4: " + maxOf(one, 0));

        // 判据5 期望：2
        System.out.println("判据5: " + maxOf(same, 0));

        // 判据6 期望：4   （从下标 1 开始，只看到 {4}）
        System.out.println("判据6: " + maxOf(two, 1));

        // 判据7 期望：null （下标等于长度，越界即"没有"）
        System.out.println("判据7: " + maxOf(two, 2));
    }
}
