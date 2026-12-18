// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2A §2.3 单链表反转与快慢指针三件套 LinkedListOps
 *
 * 硬约束：
 * 1. 严禁引入任何 java.util 容器类。
 * 2. 不要改动类名 LinkedListOps、内部节点类 SNode（val / next）以及 4 个静态方法签名。
 * 3. 单链表只有 next、没有 prev；所有操作直接在节点指针上完成，不借用数组或集合倒腾。
 *
 * 分步完成顺序（每写完一步即可运行 main，看对应 [PASS]）：
 * - 第 1 步：reverse(SNode head)          —— 原地三指针反转
 * - 第 2 步：findMiddle(SNode head)       —— 快慢指针找中点（偶数长返回后中点）
 * - 第 3 步：mergeSorted(SNode l1, SNode l2) —— 合并两条升序单链表
 * - 第 4 步：detectCycleEntry(SNode head) —— Floyd 快慢指针判环并找环入口
 *
 * 建议用时：45 分钟（分块做，到点就停）。
 */

public class LinkedListOps {
    public static class SNode {
        public int val;
        public SNode next;

        public SNode(int val) {
            this.val = val;
        }
    }

    // ==================== 第 1 步：原地三指针反转 ====================

    public static SNode reverse(SNode head) {
        SNode prev = null;
        SNode curr = head;
        while (curr != null) {
                SNode oldCurrNext = curr.next;
                curr.next = prev;
                prev = curr;
                curr = oldCurrNext;
        }
        // TODO 第 1 步：用 prev、curr、next 原地反转单链表并返回新头节点（0/1/多节点均需成立）
        return prev;
    }

    // ==================== 第 2 步：快慢指针找中点 ====================

    public static SNode findMiddle(SNode head) {
        SNode slow = head;
        SNode fast = head;
        while (fast != null && fast.next != null) {//fast.next要放到后面因为调了报错（如果fast==null）
            slow = slow.next;
            fast = fast.next.next;
        }
        // TODO 第 2 步：slow 每次 1 步、fast 每次 2 步；空表返回 null，偶数长返回后中点
        return slow;
    }

    // ==================== 第 3 步：合并两条升序单链表 ====================

    public static SNode mergeSorted(SNode l1, SNode l2) {
        SNode dummy = new SNode(0);
        SNode tail = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val > l2.val) {
                tail.next = l2;
                l2 = l2.next;
            } else {
                tail.next = l1;
                l1 = l1.next;
            }
            tail = tail.next;
        }
        while (l1 != null || l2 != null) {
            if (l1 == null) {
                tail.next = l2;
                l2 = l2.next;
            } else if (l2 == null) {
                tail.next = l1;
                l1 = l1.next;
            }
            tail = tail.next;
        }
        // TODO 第 3 步：用虚拟头节点 dummy + 尾指针依次接较小节点，最后把剩余非空链整段挂上
        return dummy.next;
    }

    // ==================== 第 4 步：Floyd 判环与找环入口 ====================

    public static SNode detectCycleEntry(SNode head) {
        SNode slow = head;
        SNode fast = head;
        while (true) {
            if (fast == null || fast.next == null) {
                return null;
            }
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                SNode q1 = head;
                SNode q2 = fast;
                while (true) {
                    if (q1 == q2) {
                        return q1;
                    }
                    q1 = q1.next;
                    q2 = q2.next;
                }
            }
        }
        // TODO 第 4 步：
        // 阶段一：slow 走 1 步、fast 走 2 步；若 fast 走到 null 说明无环返回 null；相遇则进阶段二
        // 阶段二：一个指针回 head、一个留相遇点，同速每次走 1 步，首次相遇点即环入口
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
        System.out.println("=== 第 1 步测试：reverse 原地三指针反转 ===");
        try {
            check("S1-1 空链表 reverse(null) 返回 null", reverse(null) == null);

            SNode single = new SNode(7);
            SNode revSingle = reverse(single);
            check("S1-2 单节点 [7] 反转仍为 [7] 且无环",
                    revSingle == single && "[7]".equals(dump(revSingle, 5)));

            SNode a1 = new SNode(1), a2 = new SNode(2), a3 = new SNode(3), a4 = new SNode(4), a5 = new SNode(5);
            a1.next = a2; a2.next = a3; a3.next = a4; a4.next = a5;
            SNode rev5 = reverse(a1);
            check("S1-3 [1,2,3,4,5] 原地反转得 [5,4,3,2,1]，新头为原节点 5 且原头 1 末尾指 null",
                    rev5 == a5 && a1.next == null && "[5, 4, 3, 2, 1]".equals(dump(rev5, 10)));

            SNode back5 = reverse(rev5);
            check("S1-4 再次反转还原为 [1,2,3,4,5]（对象可继续复用）",
                    back5 == a1 && "[1, 2, 3, 4, 5]".equals(dump(back5, 10)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1 步运行异常：" + t);
        }

        System.out.println("\n=== 第 2 步测试：findMiddle 快慢指针找中点 ===");
        try {
            check("S2-1 空链表 findMiddle(null) 返回 null", findMiddle(null) == null);

            SNode m1 = new SNode(9);
            check("S2-2 单节点 [9] 中点为节点 9", findMiddle(m1) == m1);

            SNode o1 = new SNode(1), o2 = new SNode(2), o3 = new SNode(3), o4 = new SNode(4), o5 = new SNode(5);
            o1.next = o2; o2.next = o3; o3.next = o4; o4.next = o5;
            check("S2-3 奇数长 [1,2,3,4,5] 中点为原节点 3", findMiddle(o1) == o3);

            SNode e1 = new SNode(10), e2 = new SNode(20), e3 = new SNode(30), e4 = new SNode(40);
            e1.next = e2; e2.next = e3; e3.next = e4;
            check("S2-4 偶数长 [10,20,30,40] 返回后中点 30", findMiddle(e1) == e3);

            SNode t1 = new SNode(10), t2 = new SNode(20);
            t1.next = t2;
            check("S2-5 两节点 [10,20] 返回后中点 20 且原链未被改动",
                    findMiddle(t1) == t2 && "[10, 20]".equals(dump(t1, 5)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 2 步运行异常：" + t);
        }

        System.out.println("\n=== 第 3 步测试：mergeSorted 合并两有序单链表 ===");
        try {
            check("S3-1 空链边界：(null,null)->null、(null,[2,4])->[2,4]、([1,3],null)->[1,3]",
                    mergeSorted(null, null) == null
                            && "[2, 4]".equals(dump(mergeSorted(null, buildList(2, 4)), 5))
                            && "[1, 3]".equals(dump(mergeSorted(buildList(1, 3), null), 5)));

            SNode merged1 = mergeSorted(buildList(1, 3, 5), buildList(2, 4, 6));
            check("S3-2 [1,3,5] 与 [2,4,6] 合并得 [1, 2, 3, 4, 5, 6]",
                    "[1, 2, 3, 4, 5, 6]".equals(dump(merged1, 10)));

            SNode merged2 = mergeSorted(buildList(1, 2, 2), buildList(2, 3, 7, 9));
            check("S3-3 不等长且含重复值 [1,2,2] 与 [2,3,7,9] 合并得 [1, 2, 2, 2, 3, 7, 9]",
                    "[1, 2, 2, 2, 3, 7, 9]".equals(dump(merged2, 12)));

            SNode merged3 = mergeSorted(buildList(1, 2), buildList(10, 20, 30));
            check("S3-4 整段拼接 [1,2] 与 [10,20,30] 得 [1, 2, 10, 20, 30]",
                    "[1, 2, 10, 20, 30]".equals(dump(merged3, 10)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 3 步运行异常：" + t);
        }

        System.out.println("\n=== 第 4 步测试：detectCycleEntry Floyd 判环与找环入口 ===");
        try {
            check("S4-1 空表与单节点无环均返回 null",
                    detectCycleEntry(null) == null && detectCycleEntry(new SNode(1)) == null);

            check("S4-2 无环链表 [1,2,3] 与 [1,2,3,4] 均返回 null",
                    detectCycleEntry(buildList(1, 2, 3)) == null
                            && detectCycleEntry(buildList(1, 2, 3, 4)) == null);

            SNode c1 = new SNode(1), c2 = new SNode(2), c3 = new SNode(3), c4 = new SNode(4), c5 = new SNode(5);
            c1.next = c2; c2.next = c3; c3.next = c4; c4.next = c5; c5.next = c3; // 5 -> 3
            check("S4-3 有环 1->2->3->4->5->3 返回原节点 3", detectCycleEntry(c1) == c3);

            SNode h10 = new SNode(10), h20 = new SNode(20), h30 = new SNode(30);
            h10.next = h20; h20.next = h30; h30.next = h10; // 入口就是 head
            check("S4-4 环入口在表头 10->20->30->10 返回原节点 10", detectCycleEntry(h10) == h10);

            SNode self = new SNode(99);
            self.next = self; // 单节点自环
            check("S4-5 单节点自环 99->99 返回原节点 99", detectCycleEntry(self) == self);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 4 步运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 口头 / 短答（代码全过后再答） ====================
 * 1. 反转单链表时，为什么每轮必须先暂存 next = curr.next，再改 curr.next = prev？循环结束为什么返回 prev 而不是 curr？
 * 2. 手推 Floyd 环入口公式：为什么相遇后一个指针回 head、一个留相遇点，同速各走 1 步，首次相遇点就是环入口？（写出 a = (k - 1)L + c 的由来）
 *
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：自编题（无官方题号）；对齐严蔚敏《数据结构（C 语言版）》第 2 章与经典单链表反转/快慢指针/有序归并/Floyd 判环模型
 *   （模型对照，验收用例与环入口推导以本教程 §2.3 与 §3 判据 3–4 为准）。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md §2.3（判据 3 & 4）
 * 本套覆盖错点：
 *   - A1（守卫在取值/解引用之后 / 条件顺序）→ 判据 S2-1/S2-2/S2-5/S4-1/S4-2（fast != null && fast.next != null 短路顺序不可颠倒）
 *   - A4（语句顺序倒）→ 判据 S1-3/S1-4/S3-2（反转先存 next 再改 curr.next；合并先挂节点再推进 tail）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 S1-3/S3-2..S3-4（curr.next = prev、tail.next = l1）
 *   - A8（死循环 / 推进必须无条件 / 防成环）→ 判据 S1-2..S1-4/S4-2..S4-5（反转推进不能关进 if；有环必须能停；dump 设步数上限防死循环）
 *   - A9（查找未命中返回 null）→ 判据 S1-1/S2-1/S4-1/S4-2（空表与无环严格返回 null）
 *   - A13（变量作用域 / 循环外声明指针）→ 判据 S1-3/S2-3/S3-2/S4-3（prev/curr、slow/fast、dummy/tail 声明在循环外）
 *   - B9（&& 与 || 组合）→ 判据 S2-4/S3-2/S4-2（fast != null && fast.next != null；l1 != null && l2 != null）
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   在单链表改线里，`curr.next = prev`、`tail.next = l1` 的 `=` 左边是节点的指针字段而不是普通局部变量名，
 *   这里必须这样写才能真正把链表箭头改过去。
 *
 * 判据四行：
 * - 正常路径考什么：原地三指针反转单链表、快慢指针 O(n) 定位中点（偶数取后中点）、虚拟头节点合并两升序链表、Floyd 两阶段判环并定位环入口节点。
 * - 边界考什么：null 空表、单节点链表、偶数/奇数长度、一条链为空的合并、不等长含重复值合并、环入口恰在 head 与单节点自环。
 * - 对象还能不能接着用：反转后原节点链无环且可再次反转还原；findMiddle 不破坏原链结构；合并后新链无断链无环。
 * - 不考什么：不考双向链表（§2.2）、不考删除倒数第 k 个节点与回文链表变式（留作 §4 配套练习）、不使用 java.util 容器类。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（已标自编题 + 严蔚敏第 2 章与经典单链表双指针模型对照，无未核付费书必做题）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体严禁 java.util 容器，零 java.util import）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（保留 LinkedListOps、SNode 及 4 个方法名与 Floyd 环入口推导）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（实算 SHA256 前 8 位 = 0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A4 A5 A8 A9 A13 B9 共 7 条）
 * - [x] 除"建议用时 45 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
