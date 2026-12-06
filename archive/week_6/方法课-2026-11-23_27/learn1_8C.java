// 1.8 改错题（约 20 分钟）
//
// 下面 minOf 是"用递归求最小值"，写成这样是错的，一共有两个错。
// 你的任务：把两个错都改掉，让 7 条判据全过。
//
// 硬规则（3 条）：
//   1. 只改 minOf 这个方法，main 一个字都不许动
//   2. 先填三行预测，再点运行
//   3. 改完把两个错各写一句话，写在「我改的」那里
//
public class learn1_8C {

    static Integer minOf(int[] a, int i) {
        if (a.length == 0) {
            return null;
        }
        if (i > a.length - 1) {
            return null;
        }
        if (i == a.length - 1) {
            return a[i];
        }
        Integer rest = minOf(a, i + 1);
        if (a[i] < rest) {
            return a[i];
        }
        return rest;
    }

    // 我改的：
    // 错①：没有设置输出数a[i]的 守卫
    // 错②：没有设置判null的守卫

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        int[] a = {3, 9, 2};
        int[] neg = {-5, -9, -2};
        int[] one = {7};
        int[] same = {2, 2, 2};
        int[] two = {1, 4};

        // 预测① minOf(a, 0)    = 9
        // 预测② minOf(neg, 0)  = -2
        // 预测③ minOf(new int[0], 0) = 0

        // 判据1 期望：2
        System.out.println("判据1: " + minOf(a, 0));

        // 判据2 期望：-9
        System.out.println("判据2: " + minOf(neg, 0));

        // 判据3 期望：null
        System.out.println("判据3: " + minOf(new int[0], 0));

        // 判据4 期望：7
        System.out.println("判据4: " + minOf(one, 0));

        // 判据5 期望：2
        System.out.println("判据5: " + minOf(same, 0));

        // 判据6 期望：4   （从下标 1 开始，只剩 {4}）
        System.out.println("判据6: " + minOf(two, 1));

        // 判据7 期望：null
        System.out.println("判据7: " + minOf(two, 2));
    }
}
