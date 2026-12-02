// ============================================================
// 复习卷 checkR25 —— 台账 #27「equals 与"谁在调 equals"」
// 到期：2026-12-01（第 1 次复习）
//
// 规则：
//   1. 先填「预测区」三格，再运行。跑之前不许改预测。
//   2. 只写 Card 里的 equals（hashCode 可选，写了加分）。
//   3. 禁 import java.util.Objects，禁 IDE 自动生成（自己敲）。
//   4. 改完直接保存，喊我，我编译跑。
// ============================================================

import java.util.Objects;

class Card {
    private int num;
    private String suit;

    Card(int num, String suit) {
        this.num = num;
        this.suit = suit;
    }

    public int getNum() { return num; }
    public String getSuit() { return suit; }

    // ------------------------------------------------------------
    // 你要写的：两个 Card 相等 = num 相同 且 suit 相同
    //
    // 必须挡住这几种：
    //   - 传进来是 null      → 返回 false，不许炸
    //   - 传进来是自己        → 返回 true
    //   - 传进来是别的类对象  → 返回 false，不许炸
    // ------------------------------------------------------------
    // TODO 你的 equals 写在这里
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Card)) {
            return false;
        }
        Card c = (Card) o;
        return Objects.equals(suit, c.suit) && c.num == num;
    }

    // 可选：写了 equals 就该配一个 hashCode
    // TODO 你的 hashCode 写在这里（不想写就删掉这两行注释）
    @Override
    public int hashCode() {
        return Objects.hash(num, suit);
    }

    @Override
    public String toString() {
        return suit + num;
    }
}


public class checkR25 {

    static int pass = 0;
    static int fail = 0;

    static void ck(String label, boolean ok, String got) {
        if (ok) {
            pass++;
            System.out.println("OK   " + label + "  " + got);
        } else {
            fail++;
            System.out.println("FAIL " + label + "  " + got);
        }
    }

    public static void main(String[] args) {

        // ============================================================
        // 预测区 —— 三格先填，填完再往下看
        //
        // 预测 1： "abc".equals(null)         返回 →
        // 预测 2： null == null 吗，那 null.equals("abc") 会怎样 →
        // 预测 3： card1.equals(null)          返回 →
        // ============================================================
        // 我的预测 1：false
        // 我的预测 2：不等于 炸
        // 我的预测 3：false


        System.out.println("========== 六条判据 ==========");

        Card c1 = new Card(5, "红桃");
        Card c2 = new Card(5, "红桃");
        Card c3 = new Card(5, "黑桃");
        Card c4 = new Card(6, "红桃");

        // 判据 1：同 num 同 suit 的两个不同对象，必须相等
        ck("1 同点数同花色 → true", c1.equals(c2), "c1.equals(c2) = " + safeEquals(c1, c2));

        // 判据 2：同 num 不同 suit
        ck("2 同点数不同花色 → false", !c1.equals(c3), "c1.equals(c3) = " + safeEquals(c1, c3));

        // 判据 3：不同 num 同 suit
        ck("3 不同点数同花色 → false", !c1.equals(c4), "c1.equals(c4) = " + safeEquals(c1, c4));

        // 判据 4：和自己比
        ck("4 和自己比 → true", c1.equals(c1), "c1.equals(c1) = " + safeEquals(c1, c1));

        // 判据 5：和 null 比，不许炸
        ck("5 和 null 比 → false，不炸", safeEquals(c1, null) == Boolean.FALSE, "c1.equals(null) = " + safeEquals(c1, null));

        // 判据 6：和别的类比，不许炸
        ck("6 和 String 比 → false，不炸", safeEquals(c1, "红桃5") == Boolean.FALSE, "c1.equals(\"红桃5\") = " + safeEquals(c1, "红桃5"));

        System.out.println();
        System.out.println("========== 预测核对 ==========");
        System.out.println("预测 1 实际： \"abc\".equals(null)  = " + "abc".equals(null));
        System.out.println("预测 2 实际： null.equals(\"abc\")   → 会抛异常，这里是证据：");
        try {
            String n = null;
            boolean r = n.equals("abc");
            System.out.println("           返回 " + r + "（没炸？那说明我讲错了）");
        } catch (NullPointerException e) {
            System.out.println("           NullPointerException: " + e.getMessage());
        }
        System.out.println("预测 3 实际： c1.equals(null)       = " + safeEquals(c1, null));
        System.out.println();
        System.out.println("另一个对照（谁在调，结果就不一样）：");
        System.out.println("   \"红桃5\".equals(c1.toString()) = " + "红桃5".equals(c1.toString()));
        System.out.println("   c1.toString() = " + c1.toString());

        System.out.println();
        System.out.println("通过 " + pass + " / " + (pass + fail));
    }

    /** 把 equals 包一层，炸了也不让整个卷子停在第一条 */
    static Boolean safeEquals(Object a, Object b) {
        try {
            return a.equals(b);
        } catch (NullPointerException e) {
            System.out.println("     !! NPE：a 是 null（" + a + "），谁在调 equals 就炸在谁身上");
            return null;
        } catch (Throwable e) {
            System.out.println("     !! 抛了 " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return null;
        }
    }
}
