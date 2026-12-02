// 题 checkR9B（#9 递归跨层状态，第三卷，约 25 分钟）
//
// 练什么：还是"子层结果必须接住"，但这次**每层往下摘的不是一个字符，是两个**，
//         而且交回来的东西要**反着拼**。
//
// 要你写：把字符串里紧挨着的两个字符互换位置；末尾剩一个落单的，原样留在最后。
//   "abcdef"  → "badcfe"        "abcde"   → "badce"       "ab" → "ba"
//   "a"       → "a"             空串      → 空串          "中文测试" → "文中试测"
//
// 硬规则（5 条）：
//   1. 方法上方先写三行契约：// 返回：________ / 边界：________ / 落单的那个：________
//   2. 只许递归。方法里不许出现 for、while。
//   3. 不许用 StringBuilder、String.join、replaceAll、reverse。
//      只许用 substring / charAt / length / 一个 + 号拼字符串。
//   4. 每次往子层交几个字符，你自己定 —— 定完自己推一遍出口该写什么。
//   5. 先填下面三格预测，再点运行。
//
// 三问（每题一句，写在下面）：
//   ① 出口为什么必须挡住"只剩 1 个字符"？如果写成 s.length() == 0，
//      哪一条判据会炸、炸成什么？（不是"返回错值"，是具体现象）
//   ② 如果你 return 的时候按原来的先后顺序拼、不互换，六条判据里哪几条会挂？
//   ③ 下面这个写法为什么不能用：
//        return s.charAt(1) + s.charAt(0) + rest;
//
public class checkR9B {

    // 你写
    static String swapPairs(String s) {
        if (s.length() <= 1) {
            return s;
        }

        String Ss = swapPairs(s.substring(2));
        String s1 = s.substring(0, 2);

        return s1.substring(1) + s1.charAt(0) + Ss;
        // ==== 你的代码写在这里 ====
    }

    // 三问答案：
    // ①
    // ②
    // ③

    // ===== 下面不用改 =====
    static void show(String name, String got, String want) {
        System.out.println(name + " → 你得到 [" + got + "]  期望 [" + want + "]"
                + (got.equals(want) ? "   ✓" : "   ✗"));
    }

    public static void main(String[] args) {
        // 预测① swapPairs("abcdef")  =
        // 预测② swapPairs("abcde")   =
        // 预测③ swapPairs("中文测试") =

        show("判据1 abcdef   ", swapPairs("abcdef"), "badcfe");
        show("判据2 空串     ", swapPairs(""), "");
        show("判据3 a        ", swapPairs("a"), "a");
        show("判据4 abcde    ", swapPairs("abcde"), "badce");
        show("判据5 ab       ", swapPairs("ab"), "ba");
        show("判据6 中文测试 ", swapPairs("中文测试"), "文中试测");
    }
}
