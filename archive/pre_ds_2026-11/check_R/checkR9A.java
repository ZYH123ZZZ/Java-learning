// 题 checkR9A（#9 递归跨层状态，换骨架重出，约 25 分钟）
//
// 练什么：还是"子层把结果交给父层"，但这次**父层必须拆开子层交回来的东西看**，
//         而且要自己定"相邻一样时留谁"。
//
// 要你写：把字符串里**紧挨着的重复字符压成一个**。
//   "aabbcc" → "abc"        "aab" → "ab"        "abc" → "abc"（本来就不同，原样）
//   空串 → 空串             单字符 → 它自己
//
// 硬规则（5 条）：
//   1. 方法上方先写三行契约：// 返回：________ / 边界：________ / 相邻相同时：________
//   2. 只许递归。方法里不许出现 for、while。
//   3. 不许用 StringBuilder、不许用 String.join、不许用 replaceAll（那是作弊）。
//      只许用 substring / charAt / length / 一个 + 号拼字符串。
//   4. char 是基本类型，比两个字符用 == 就行，别写成 .equals。
//   5. 先填下面三格预测，再点运行。
//
// 三问（每题一句，写在下面）：
//   ① 如果接到子层结果之后不写那个 if、每层都直接 return s.charAt(0) + rest，
//      哪几条判据会挂？为什么？
//   ② 代码里会出现 rest.charAt(0)。为什么不直接拿 s.charAt(0) 跟 s.charAt(1) 比？
//      这两个写法差在哪？
//   ③ 出口为什么写 s.length() <= 1，而不是 s.length() == 0？
//
public class checkR9A {

    // 你写
    static String squeeze(String s) {
        // ==== 你的代码写在这里 ====
        if (s.isEmpty()) {
            return "";
        }

        if (s.length() <= 1) {
            return s;
        }

        String s1 = squeeze(s.substring(1));

        if (s.charAt(0) == s.charAt(1)) {
            return s1;
        }


        return s.charAt(0) + s1;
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
        // 预测① squeeze("aabbcc") =
        // 预测② squeeze("aab")    =
        // 预测③ squeeze("abc")    =

        show("判据1 aabbcc   ", squeeze("aabbcc"), "abc");
        show("判据2 空串     ", squeeze(""), "");
        show("判据3 a        ", squeeze("a"), "a");
        show("判据4 abc      ", squeeze("abc"), "abc");
        show("判据5 aab      ", squeeze("aab"), "ab");
        show("判据6 水水平   ", squeeze("水水平"), "水平");
    }
}
