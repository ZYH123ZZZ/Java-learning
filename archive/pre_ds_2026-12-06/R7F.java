// 复查卷 R7F（2026-12-03，第 3 次复查）· 递归出口
// 覆盖：#7 递归出口
//
// 闭卷。不许翻 第四周练习.md:688-810，不许翻以前的 checkR7*。
// 时间：40 分钟。写不出来的地方留注释，别空着交。
//
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C
//
// 四道题都在这个文件里。写完喊我，我自己编译跑 —— 不许贴运行结果替我做。

public class R7F {

    // ===== 1. sumDigits =====
    // 返回 n 各位数字之和。
    //   sumDigits(0)    = 0
    //   sumDigits(1234) = 10
    //   sumDigits(-123) = 6
    // 负数怎么剥掉符号随你，但出口必须自己写清楚。
    public static int sumDigits(int n) {
        if (n == 0) {
            return 0;
        }

        return sumDigits(n / 10) + Math.abs(n % 10);
    }

    // ===== 2. isPalindrome =====
    // 递归判断回文。
    //   ""=true  "a"=true  "aba"=true  "abba"=true  "ab"=false  "abc"=false
    public static boolean isPalindrome(String s) {
        if (s.length() <= 1) {
            return true;
        }
        boolean b1 = false;
        String s1 = s.substring(0, 1);
        String s2 = s.substring(s.length() - 1, s.length());
        s = s.substring(1, s.length() - 1);
        if (s1.equals(s2)) {
            b1 = isPalindrome(s);
        } else if (!s1.equals(s2)) {
            b1 = false;
            return b1;
        }
        return b1;
    }

    // ===== 3. 三处出口错在哪 =====
    // 每段只写一行：错在哪儿。写在下面注释里。
    //
    // A   if (n == 1) return 1;
    //     return n + f(n - 1);        调用 f(0)
    //     → 你的答案：如果n走不到1这个值就拦不住了
    //
    // B   int r = g(n - 1) + n;
    //     if (n == 0) return 0;
    //     return r;
    //     → 你的答案：出口应该写在最上面 同样的 如果n走不到0就拦不住
    //
    // C   if (n == 0) return 0;
    //     return h(n - 1);            少写了什么
    //     → 你的答案：少了return的运算 这样大概率最后只会输出一个0 而且填负数会一直走下去

    // ===== 4. 纸上追踪 =====
    //   p(n) = n <= 1 ? 1 : n * p(n - 2)
    // p(6) 等于多少？展开写到下面注释里，至少三层，像教材 :709-717 那样
    // 一层层往下，再一层层往回收。
    //
    //   你的展开：p(6) = 6 * p (4)
    //           p(4) = 4 * p (2)
    //           p(2) = 2 * p (0)
    //           p(0) = 1
    //           p(2) = 2 * 1 = 2
    //           p(4) = 4 * 2 = 6
    //           p(6) = 6 * 6 = 36


    public static void main(String[] args) {
        // 写完在这里调，先自己跑一遍
        System.out.println(sumDigits(-123));
        // System.out.println(sumDigits(1234));
//        System.out.println(isPalindrome("abba"));
//        System.out.println(isPalindrome("aba"));
//        System.out.println(isPalindrome("ab"));
        System.out.println(isPalindrome("sbbs"));
        // System.out.println(isPalindrome("abba"));
    }
}
