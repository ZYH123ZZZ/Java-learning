// 复查卷 R10（2026-12-04，第 2 次复查）· Iterator 边界 + 单行道
// 覆盖：#10 Iterator
//
// 闭卷。不许翻 第五周练习 / 第五周补漏 / 以前的 checkR10*。
// 时间：40 分钟。写不出来的地方留注释，别空着交。
//
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class R10 {

    // ===== 1. 用 Iterator 走一遍：求和 + 找最大值 =====
    // 不许用下标、不许用 for-each，只能用 iterator() 拿到的那个 it。
    // 返回 {和, 最大值}；list 是空的时候返回什么，你自己定，写一行注释说明。
    public static int[] sumAndMax(List<Integer> list) {
        if (list.isEmpty()) {
            int[] Empty = {0,0};
            return Empty;
        }

        Iterator<Integer> it = list.iterator();
        int max = it.next();
        int sum = max;
        while (it.hasNext()) {
            int i1 = it.next();
            sum += i1;
            if (max < i1) {
                max = i1;
            }
        }
        int[] result = {sum, max};
        return result;
    }

    // ===== 2. 预测输出 =====
    //   List<Integer> l = new ArrayList<>(List.of(1, 2, 3));
    //   Iterator<Integer> it = l.iterator();
    //   while (it.hasNext()) System.out.print(it.next() + " ");
    //   while (it.hasNext()) System.out.print(it.next() + " ");
    //
    // 第二行 while 会打出什么？→ 你的答案：
    //
    // 想让第二遍重新走一遍，该怎么改？（一行）→ 你的答案：

    // ===== 3. 边遍历边删 =====
    // 下面两段，哪段会炸？炸的写出异常名。
    //
    // A:  for (Integer x : list) { if (x < 0) list.remove(x); }
    // B:  Iterator<Integer> it = list.iterator();
    //     while (it.hasNext()) { if (it.next() < 0) it.remove(); }
    //
    //   你的答案：

    // ===== 4. 只用一个 iterator 分两类 =====
    // 把 list 里能被 2 整除的挑进 evens，其余进 odds。
    // 只许调用一次 list.iterator()。
    public static void split(List<Integer> list, List<Integer> evens, List<Integer> odds) {
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            int i1 = it.next();
            if (i1 % 2 == 0) {
                evens.add(i1);
            } else {
                odds.add(i1);
            }
        }
    }

    public static void main(String[] args) {
         List<Integer> l = new ArrayList<>(List.of(3, -1, 8, 2));
         System.out.println(sumAndMax(l)[0] + " " + sumAndMax(l)[1]);
    }
}
