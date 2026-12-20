// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2A 终局巩固变式 · 重排单链表 ReorderListVariant
 *
 * 硬约束：
 * 1. 严禁引入任何 java.util 容器类，严禁借数组存放节点或数值。
 * 2. 不要改动类名 ReorderListVariant、内部节点类 SNode（val / next）以及 reorderList(SNode head) 签名。
 * 3. 原地 O(1) 额外空间，将 L0 -> L1 -> L2 -> ... -> Ln 重排为 L0 -> Ln -> L1 -> L(n-1) -> L2 -> ...
 *    （例：[1, 2, 3, 4, 5] -> [1, 5, 2, 4, 3]；[1, 2, 3, 4] -> [1, 4, 2, 3]）
 * 4. 必须原地改节点指针（不能只交换 val 数值），且重排后链表无环、末尾指向 null。
 *
 * 建议用时：25 分钟（块 2A 最后一道变式，做完即进块 2B）。
 */

public class ReorderListVariant {
    public static class SNode {
        public int val;
        public SNode next;

        public SNode(int val) {
            this.val = val;
        }
    }

    // ==================== 重排单链表 ====================
    public static void reorderList(SNode head) {
        if (head == null || head.next == null) {
            return;
        }
        SNode fast = head;
        SNode slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        //
        if (fast != null) {
            slow = slow.next;
        }
        SNode head1 = head;
        while (true) {
            if (head1.next == slow) {
                head1.next = null;
                break;
            }
            head1 = head1.next;
        }
        //
        SNode secondHead = slow;
        secondHead = reverse(secondHead);
        int n = 0;
        SNode head2 = head;
        while (secondHead != null && head2 != null) {
            n++;
            if (n % 2 == 1) {
                SNode headNext = head2.next;
                SNode secondHeadNext = secondHead.next;
                head2.next = secondHead;
                secondHead.next = headNext;
                secondHead = secondHeadNext;
            }
            head2 = head2.next;
        }
        // TODO：原地重排单链表为 L0 -> Ln -> L1 -> L(n-1) -> ...（要求 O(1) 额外空间、改指针不换 val、无环）
    }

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
        System.out.println("=== 重排单链表测试：reorderList ===");
        try {
            reorderList(null);
            SNode one = new SNode(7);
            reorderList(one);
            check("R1 空表与单节点 [7] 不报错且原样保持无环",
                    one.next == null && "[7]".equals(dump(one, 5)));

            SNode t1 = new SNode(1), t2 = new SNode(2);
            t1.next = t2;
            reorderList(t1);
            check("R2 两节点 [1,2] 重排仍为 [1, 2] 且原节点复用无环",
                    t1.next == t2 && t2.next == null && "[1, 2]".equals(dump(t1, 5)));

            SNode a1 = new SNode(1), a2 = new SNode(2), a3 = new SNode(3);
            a1.next = a2; a2.next = a3;
            reorderList(a1);
            check("R3 3 节点 [1,2,3] -> [1, 3, 2] 且原地改指针（非改 val）",
                    a1.next == a3 && a3.next == a2 && a2.next == null
                            && "[1, 3, 2]".equals(dump(a1, 10)));

            SNode b1 = new SNode(1), b2 = new SNode(2), b3 = new SNode(3), b4 = new SNode(4);
            b1.next = b2; b2.next = b3; b3.next = b4;
            reorderList(b1);
            check("R4 偶数 4 节点 [1,2,3,4] -> [1, 4, 2, 3] 且原地改指针",
                    b1.next == b4 && b4.next == b2 && b2.next == b3 && b3.next == null
                            && "[1, 4, 2, 3]".equals(dump(b1, 10)));

            SNode c1 = new SNode(1), c2 = new SNode(2), c3 = new SNode(3), c4 = new SNode(4), c5 = new SNode(5);
            c1.next = c2; c2.next = c3; c3.next = c4; c4.next = c5;
            reorderList(c1);
            check("R5 奇数 5 节点 [1,2,3,4,5] -> [1, 5, 2, 4, 3] 且原地改指针",
                    c1.next == c5 && c5.next == c2 && c2.next == c4 && c4.next == c3 && c3.next == null
                            && "[1, 5, 2, 4, 3]".equals(dump(c1, 10)));

            SNode d1 = new SNode(1), d2 = new SNode(2), d3 = new SNode(3),
                    d4 = new SNode(4), d5 = new SNode(5), d6 = new SNode(6);
            d1.next = d2; d2.next = d3; d3.next = d4; d4.next = d5; d5.next = d6;
            reorderList(d1);
            check("R6 偶数 6 节点 [1,2,3,4,5,6] -> [1, 6, 2, 5, 3, 4] 且可再次重排不崩",
                    "[1, 6, 2, 5, 3, 4]".equals(dump(d1, 12)));
            reorderList(d1);
            check("R7 对结果再调用一次 reorderList 得 [1, 4, 6, 3, 2, 5]（对象可继续使用且无环）",
                    "[1, 4, 6, 3, 2, 5]".equals(dump(d1, 12)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：自编块 2A 终局组合巩固变式（无官方题号），同源模型对照经典单链表三件套组合题（LeetCode 143 Reorder List，【公开题解交叉核对】）。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md（§2.3 + §4 组合巩固）
 * 本套覆盖错点：
 *   - A1（守卫在解引用之前）→ 判据 R1/R2（null、单节点、两节点不崩）
 *   - A3（必须接住辅助方法返回值）→ 判据 R3/R4/R5/R6（专打刚犯的 void reverse 未接新头错）
 *   - A4（语句顺序倒）→ 判据 R3/R4/R5（先接住 slow.next 再断 slow.next = null；交替穿插先存两边 next 再改线）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 R3/R4/R5（p1.next = p2、p2.next = next1、slow.next = null）
 *   - A8（断链防成环 / 推进无条件）→ 判据 R2..R7（不断开前半尾巴必成环，dump 带步数上限检环）
 *   - A13（变量作用域 / 指针分工）→ 判据 R3..R7
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   交替穿插 `p1.next = p2`、`p2.next = next1` 以及断链 `slow.next = null` 的 `=` 左边是节点字段，
 *   必须这样赋值才能改掉节点间的真实连线；同时辅助反转方法必须 return 新表头，不能写 void。
 *
 * 判据四行：
 * - 正常路径考什么：快慢指针找中点 + 断链切分前后两半 + 带返回值原地反转后半段 + 双指针交替穿插合并。
 * - 边界考什么：null、单节点、2 节点、3 节点、偶数长（4/6）与奇数长（5），且用引用 == 验证是原地改指针而非改 val。
 * - 对象还能不能接着用：重排后链表无环、末尾指 null，且对结果再次调用 reorderList 仍正确工作。
 * - 不考什么：不考双向链表、不考 Floyd 判环、不使用 java.util 容器或数组。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（自编组合巩固变式，标明经典同源模型对照）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体严禁 java.util 容器，零 java.util import）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（不破坏 §2 不可变项，直接复测 SNode 中点+反转+合并）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲，非同骨架连出）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A3 A4 A5 A8 A13 共 6 条）
 * - [x] 除"建议用时 25 分钟"外，题目里是否不含其他日历/排期？（已确认）
 */
