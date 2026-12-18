// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2A §4 单链表双指针变式 LinkedListVariants
 *
 * 硬约束：
 * 1. 严禁引入任何 java.util 容器类，严禁把节点值抄进数组再判断。
 * 2. 不要改动类名 LinkedListVariants、内部节点类 SNode（val / next）以及 2 个静态方法签名。
 * 3. 两题全部 O(1) 额外空间、直接在节点指针上完成：
 *    - 第 1 步：removeNthFromEnd(SNode head, int k) —— 删除单链表倒数第 k 个节点并返回新头节点
 *      （若 head == null、k <= 0 或 k 大于链表长度，抛 IllegalArgumentException）
 *    - 第 2 步：isPalindrome(SNode head)            —— 判断单链表是否回文（判断完须保持原链表完整不变）
 *
 * 建议用时：35 分钟（一次做一个方法，到点就停）。
 */

public class LinkedListVariants {
    public static class SNode {
        public int val;
        public SNode next;

        public SNode(int val) {
            this.val = val;
        }
    }

    // ==================== 第 1 步：删除单链表倒数第 k 个节点 ====================

    public static SNode removeNthFromEnd(SNode head, int k) {//dummy未添加
        int n = 0;
        if (head == null) {
            throw new IllegalArgumentException();
        }
        SNode headToCountN = head;
        while (headToCountN != null) {
            n++;
            headToCountN = headToCountN.next;
        }
        if (k <= 0 || k > n) {
            throw new IllegalArgumentException();
        }
        SNode dummy = new SNode(0);
        SNode prev = head;
        dummy.next = prev;
        SNode dummyPrev = dummy;
        for (int i = 0; i < n - k; i++) {
            prev = prev.next;
            dummyPrev = dummyPrev.next;
        }
        dummyPrev.next = prev.next;
//        SNode headToIndex = head;
//        for (int i = 0; i < (n - k) - 1; i++) {
//            headToIndex = headToIndex.next;
//        }
//        SNode kNode = headToIndex.next;
//        headToIndex.next = kNode.next;
//        kNode.next = null;
        // TODO 第 1 步：删除倒数第 k 个节点并返回新头节点；非法输入抛 IllegalArgumentException
        return dummy.next;
    }

    // ==================== 第 2 步：判断单链表是否回文 ====================

    private static SNode reverse(SNode head) {
        SNode prev = null;
        SNode curr = head;
        while (curr != null) {
            SNode currNext = curr.next;
            curr.next = prev;
            prev = curr;
            curr = currNext;
        }
        return prev;
    }
    public static boolean isPalindrome(SNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        SNode slow = head;
        SNode fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        SNode secondHead = slow;
        secondHead = reverse(secondHead);

        SNode p1 = head;
        SNode p2 = secondHead;
        boolean bl = true;
        while (p2 != null) {
            if (p1.val != p2.val) {
                bl = false;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        secondHead = reverse(secondHead);
        return bl;
        // TODO 第 2 步：O(1) 额外空间判断单链表是否回文，且不破坏原链表结构
    }

    // ==================== 以下为自测脚手架（不要改动） ====================

    private static int passCount = 0;
    private static int failCount = 0;

    private static void check(String name, boolean cond) {
        if (cond) {
            passCount++;
            System.out.println("[PASS] " + name);
        } else {
            failCount++;
            System.out.println("[FAIL] " + name);
        }
    }

    private static boolean throwsIAE(Runnable r) {
        try {
            r.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    private static SNode buildList(int... vals) {
        SNode dummy = new SNode(0);
        SNode tail = dummy;
        for (int v : vals) {
            tail.next = new SNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static String dump(SNode head, int maxSteps) {
        StringBuilder sb = new StringBuilder("[");
        SNode p = head;
        int steps = 0;
        while (p != null) {
            if (steps > maxSteps) return "<cycle-detected>";
            if (steps > 0) sb.append(", ");
            sb.append(p.val);
            p = p.next;
            steps++;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== 第 1 步测试：removeNthFromEnd 删除倒数第 k 个节点 ===");
        try {
            check("K1 删中间：[1,2,3,4,5] 删倒数第 2 个得 [1, 2, 3, 5]",
                    "[1, 2, 3, 5]".equals(dump(removeNthFromEnd(buildList(1, 2, 3, 4, 5), 2), 10)));

            check("K2 删尾节点：[1,2,3] 删倒数第 1 个得 [1, 2]",
                    "[1, 2]".equals(dump(removeNthFromEnd(buildList(1, 2, 3), 1), 10)));

            check("K3 删头节点：[1,2,3] 删倒数第 3 个得 [2, 3]",
                    "[2, 3]".equals(dump(removeNthFromEnd(buildList(1, 2, 3), 3), 10)));

            check("K4 单节点删空：[9] 删倒数第 1 个返回 null",
                    removeNthFromEnd(buildList(9), 1) == null);

            SNode list = buildList(10, 20, 30, 40);
            list = removeNthFromEnd(list, 2); // -> [10, 20, 40]
            list = removeNthFromEnd(list, 3); // -> [20, 40]
            check("K5 连续两次调用（删中再删头）得 [20, 40]（对象可继续使用）",
                    "[20, 40]".equals(dump(list, 10)));

            check("K6 非法 k <= 0 或空表均抛 IllegalArgumentException",
                    throwsIAE(() -> removeNthFromEnd(null, 1))
                            && throwsIAE(() -> removeNthFromEnd(buildList(1, 2), 0))
                            && throwsIAE(() -> removeNthFromEnd(buildList(1, 2), -2)));

            check("K7 k 大于链表长度（如长度 3 时 k=4）抛 IllegalArgumentException",
                    throwsIAE(() -> removeNthFromEnd(buildList(1, 2, 3), 4)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1 步运行异常：" + t);
        }

        System.out.println("\n=== 第 2 步测试：isPalindrome 回文单链表 ===");
        try {
            check("P1 空表与单节点 [7] 均为回文 true",
                    isPalindrome(null) && isPalindrome(buildList(7)));

            check("P2 两节点：[5,5] -> true，[5,6] -> false",
                    isPalindrome(buildList(5, 5)) && !isPalindrome(buildList(5, 6)));

            SNode oddYes = buildList(1, 2, 3, 2, 1);
            check("P3 奇数回文 [1,2,3,2,1] -> true 且原链未破坏",
                    isPalindrome(oddYes) && "[1, 2, 3, 2, 1]".equals(dump(oddYes, 10)));

            SNode evenYes = buildList(1, 2, 2, 1);
            check("P4 偶数回文 [1,2,2,1] -> true 且原链未破坏、连调两次仍为 true",
                    isPalindrome(evenYes)
                            && "[1, 2, 2, 1]".equals(dump(evenYes, 10))
                            && isPalindrome(evenYes));

            SNode nonPalMid = buildList(1, 2, 9, 4, 2, 1);
            check("P5 中间不等非回文 [1,2,9,4,2,1] -> false 且原链未破坏",
                    !isPalindrome(nonPalMid) && "[1, 2, 9, 4, 2, 1]".equals(dump(nonPalMid, 10)));

            SNode nonPalTail = buildList(1, 2, 3, 4);
            check("P6 常规非回文 [1,2,3,4] -> false 且原链未破坏",
                    !isPalindrome(nonPalTail) && "[1, 2, 3, 4]".equals(dump(nonPalTail, 10)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 2 步运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：自编变式题（无官方题号），对齐本教程 块2A §4 必做 2 题（删除单链表倒数第 k 个节点 + 判断单链表是否回文），
 *   同源模型对照经典双指针题（CCI 2.2 / 2.6，【公开题解交叉核对】，验收用例与接口以本教程 §4 为准）。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md §4
 * 本套覆盖错点：
 *   - A1（守卫在解引用之前 / 非法参数拦截）→ 判据 K6/K7/P1（k<=0、空表、k>len 先拦再动指针）
 *   - A4（语句顺序倒）→ 判据 K1/K3/P3/P4（先走 k 步再同步走；回文先反转再比对再还原）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 K1/K2/K3/P3（slow.next = slow.next.next、curr.next = prev）
 *   - A8（死循环 / 无条件推进 / 还原防成环）→ 判据 K5/P3/P4/P5（所有遍历与还原无环）
 *   - A9（删空返回 null）→ 判据 K4
 *   - A13（变量作用域 / dummy 原地不动与游标分离）→ 判据 K3/K4/K5（呼应本次盲写错点：dummy 不能拿来直接推进）
 *   - A14（非法参数按约定抛 IllegalArgumentException）→ 判据 K6/K7
 *   - B9（&& 与 || 组合）→ 判据 K6/P3/P4
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   单链表删节点 `slow.next = slow.next.next` 与反转 `curr.next = prev` 中，`=` 左边是节点的 `next` 字段，
 *   必须这样赋值才能改掉节点间的真实连线。
 *
 * 判据四行：
 * - 正常路径考什么：dummy + 快慢间距 k 步定位待删节点前驱；快慢找中点 + 原地反转后半 + 双端比对 + 反转还原。
 * - 边界考什么：删头节点、单节点删空、k <= 0 或 k 超出链表长度；空表/单节点/两节点/奇偶长度回文与中间不相等。
 * - 对象还能不能接着用：removeNthFromEnd 连续调用两次仍正确；isPalindrome 判断后还原后半链，原链完整且可重复调用。
 * - 不考什么：不考双向链表、不考 Floyd 判环、不使用 java.util 容器或辅助数组。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（对齐块 2A §4 必做 2 题 + 标明经典模型对照，无未核付费书原题）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体严禁 java.util 容器，零 java.util import）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（不破坏 §2 不可变结构，使用标准 SNode 与双指针模型）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲，非同骨架连出）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A4 A5 A8 A9 A13 A14 B9 共 8 条）
 * - [x] 除"建议用时 35 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
