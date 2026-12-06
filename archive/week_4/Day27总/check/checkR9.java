// 题 checkR9（#9 递归跨层状态，复习，约 25 分钟）
//
// 练什么：递归时，上层要把下层的结果**接住**，而且这次要带回**两个量**（最大值 + 它的下标）。
//
// 要你写：从下标 i 开始，在 a[i..] 里找最大值，同时记住它在下标几。
//   返回值约定：int[2] = {最大值, 下标}；a[i..] 一个元素都没有 → 返回 null。
//   同值规矩（你自己定死，注释里写清）：出现多个相同最大值时，取下标最小的那个。
//
// 硬规则（4 条）：
//   1. 方法上方先写三行契约：// 返回：________ / null 表示：________ / 同值取：________
//   2. 只许递归。方法里不许出现 for、while。
//   3. 不许用 Stream、不许用 Math.max。
//   4. 先填下面三格预测，再点运行。
//
// 三问（每题一句，写在下面）：
//   ① 为什么不直接返回 int，而返回 int[]？
//   ② 如果上层忘了接住下层的返回值、直接拿 a[i] 去比，哪几条判据会挂？
//   ③ 空数组为什么返回 null，不返回 {0, 0}？
//
public class checkR9 {

    // 你写
    static int[] maxAndIndex(int[] a, int i) {
        if (a.length == 0 || i >= a.length) {
            return null;
        }

        if (i == a.length - 1) {
            return new int[]{a[i], i};
        }

        int[] arr = maxAndIndex(a, i + 1);
        if (a[i] > arr[0]) {//连着两次i+1导致好多地方根本没比较
            //以后记住 如果已经有一个i+1了下面就慎用i+1
            return new int[]{a[i], i};
        } else if (a[i] < arr[0]) {
            return arr;
        } else if (a[i] == arr[0]) {
            return new int[]{a[i], i};
        }


        return arr;
    }

    // 三问答案：
    // ①因为题目要求需要一个数组
    // ②
    // ③因为0，0是一个有效数 有可能个别的数组结果是0，0 空数组换成null不容易混淆

    // ===== 下面不用改 =====
    static void show(String name, int[] r) {
        if (r == null) {
            System.out.println(name + " → null");
        } else {
            System.out.println(name + " → " + r[0] + ", " + r[1]);
        }
    }

    public static void main(String[] args) {
        int[] a1 = {3, 9, 2};
        int[] a2 = {};
        int[] a3 = {5};
        int[] a4 = {-3, -9, -2};
        int[] a5 = {1, 2, 3, 4};
        int[] a6 = {2, 2, 2};

        // 预测① maxAndIndex(a1, 0) = 9,1
        // 预测② maxAndIndex(a2, 0) = null
        // 预测③ maxAndIndex(a4, 0) = -2,2

        show("判据1 {3,9,2} 从0       期望 9, 1 ", maxAndIndex(a1, 0));
        show("判据2 {}                期望 null ", maxAndIndex(a2, 0));
        show("判据3 {5}               期望 5, 0 ", maxAndIndex(a3, 0));
        show("判据4 {-3,-9,-2}        期望 -2, 2", maxAndIndex(a4, 0));
        show("判据5 {1,2,3,4} 从2     期望 4, 3 ", maxAndIndex(a5, 2));
        show("判据6 {2,2,2}           期望 2, 0 ", maxAndIndex(a6, 0));
    }
}
