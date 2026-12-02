// 复查卷 R4 —— 冒泡排序（#4，B 档，2026-11-25 到期）
//
// 规则：闭卷，不翻第二周练习，不给提示。约 30 分钟。
//
// 要你写：把数组从小到大排好，直接在原数组上改，不许返回新数组。
//
// 硬规则（4 条）：
//   1. 只改 bubbleSort 一个方法，main 一个字不许动
//   2. 不许用 Arrays.sort / Collections.sort / Stream
//   3. 先填下面两行预测，再点运行
//   4. 三个问要各写一句中文答案
//
// 公开判据（4 条）：{5,1,4}→[1,4,5] / {}→[] 不崩 / {1}→[1] / {3,3,1}→[1,3,3]
// 另有几条判据不写出来，跑完你自己看结果。
//
public class checkR4 {

    // 你写
    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {//第一次写成j = i开始了 这个永远不对
                if (a[j] > a[j + 1]) {
                    int tmp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = tmp;
                }
            }
        }
    }

    // 问①：外层循环跑几趟就够？为什么？
    // 答：跑数组的长度-1趟 因为冒泡比的是第i个和第i+1个 所以第二个不用跑 跑了反而会炸
    // 问②：内层为什么是 j < a.length - 1 - i，那个 - i 是干什么的？
    // 答：因为每冒泡排序排一轮 排的是从小到大 所以每一轮都有一个极大值在最后固定
    // 问③：如果数组本来就已经有序，你的代码还会不会跑满所有轮？怎么让它提前停？
    // 答：会 不知道怎么提前停 我只知道不会进if

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        int[] a = {5, 1, 4};
        int[] empty = {};
        int[] one = {1};
        int[] dup = {3, 3, 1};
        int[] two = {2, 1};
        int[] sorted = {1, 2, 3};
        int[] same = {7, 7, 7};

        // 预测① bubbleSort({5,1,4}) 之后 = 1，4，5
        // 预测② bubbleSort({})      之后 = {}

        bubbleSort(a);
        System.out.println("判据1 [5,1,4]    期望 [1, 4, 5]      实际 " + java.util.Arrays.toString(a));

        bubbleSort(empty);
        System.out.println("判据2 []         期望 []             实际 " + java.util.Arrays.toString(empty));

        bubbleSort(one);
        System.out.println("判据3 [1]        期望 [1]            实际 " + java.util.Arrays.toString(one));

        bubbleSort(dup);
        System.out.println("判据4 [3,3,1]    期望 [1, 3, 3]      实际 " + java.util.Arrays.toString(dup));

        bubbleSort(two);
        System.out.println("判据5 [2,1]      期望 [1, 2]         实际 " + java.util.Arrays.toString(two));

        bubbleSort(sorted);
        System.out.println("判据6 [1,2,3]    期望 [1, 2, 3]      实际 " + java.util.Arrays.toString(sorted));

        bubbleSort(same);
        System.out.println("判据7 [7,7,7]    期望 [7, 7, 7]      实际 " + java.util.Arrays.toString(same));
    }
}
