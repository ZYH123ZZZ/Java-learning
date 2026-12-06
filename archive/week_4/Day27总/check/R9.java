// 复查卷 R9（2026-12-05，第 3 次复查）· 递归跨层状态
// 覆盖：#9
//
// 闭卷。不许翻 第四周练习 递归那几节 / 以前的 checkR9*。
// 时间：40 分钟。
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C
//
// 和 #7「递归出口」的分工：那一条考"什么时候停"，这一条考"停之前
// 把子结果一层层带上来"。出口写对但没接住返回值，这一条就挂。

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class R9 {

    // ===== 1. 嵌套 List 的总元素数 =====
    // List<Object> 里的元素可能是 Integer，也可能是另一个 List。
    // 递归数出最底层的 Integer 一共几个。
    public static int countLeaves(List<Object> list) {
        if (list.size() == 0) {
            return 0;
        }
        if (list.getFirst() instanceof Integer) {
            return countLeaves(list.subList(1, list.size())) + 1;
        }
        if (list.getFirst() instanceof List<?>) {
            return countLeaves(list.subList(1, list.size())) + countLeaves((List<Object>) list.getFirst());
        }
        return 0;
    }

    // ===== 2. 递归找最大值 =====
    // 返回 a[from] 到 a[a.length-1] 之间的最大值。a 至少有一个元素。
    public static int maxOf(int[] a, int from) {
        if (from > a.length - 1) {
            return a[from - 1];
        }
        int max = maxOf(a, from + 1);
        if (max < a[from]) {
            max = a[from];
        }
        return max;
    }

    // ===== 3. 返回值没接住 =====
    // A: 求数组和
    //    int sum(int[] a, int i) {
    //        if (i == a.length) return 0;
    //        sum(a, i + 1);
    //        return a[i];
    //    }
    //    → 错在哪（一行）：return a[i];没有接住返回值
    //
    // B: 数节点的子孙个数
    //    int count(Node n) {
    //        if (n == null) return 0;
    //        for (Node c : n.children) count(c);
    //        return 1;
    //    }
    //    → 错在哪（一行）：return 1;依旧没接住

    // ===== 4. 纸上追踪 =====
    //   int f(int n) { return n <= 1 ? 1 : n + f(n - 1); }
    // f(4) 展开写三层，标出每一层"已拿到子结果"那一刻的值。
    //
    //   你的展开：
    //

    public static void main(String[] args) {
         System.out.println(countLeaves(List.of(1, List.of(2, 3), List.of(List.of(4)))));
         System.out.println(maxOf(new int[]{3, 9, 2, 7}, 0));
    }
}
