// demoRecur.java —— 不是题，不用写任何代码，直接运行，看输出。
//
// 这个程序只干一件事：把递归"下去"和"回来"这两趟打印出来。
// 你要看的是：打印出来的顺序。
//
public class demoRecur {

    static int sum(int[] a, int i) {
        System.out.println("下去   i=" + i);

        if (i == a.length) {
            System.out.println("到底了，返回 0");
            return 0;
        }

        int rest = sum(a, i + 1);                     // 问子层
        System.out.println("回来   i=" + i + "   子层给我 " + rest);

        return a[i] + rest;
    }

    public static void main(String[] args) {
        int[] a = {3, 9, 2};
        System.out.println("总和 = " + sum(a, 0));
    }
}
