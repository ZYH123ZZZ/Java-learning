// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2A 哨兵双链表与单链表核心盲写 Block2ACoreBlind
 *
 * 硬约束：
 * 1. 严禁引入任何 java.util 容器类。
 * 2. 不要改动类名、内部节点类（DNode / SNode）、字段名（head / tail / n）与已有方法签名。
 * 3. 本次为盲写验真，不附步骤提示，直接独立写出以下 7 个方法：
 *    - 哨兵双链表：SentinelList()、addFirst(Item)、addLast(Item)、remove(DNode<Item>)、moveToFirst(DNode<Item>)
 *    - 单链表核心：reverse(SNode)、mergeSorted(SNode, SNode)
 *
 * 建议用时：25 分钟（到点就停）。
 */

public class Block2ACoreBlind {

    // ==================== 节点定义（不要改动） ====================

    public static class DNode<Item> {
        public Item item;
        public DNode<Item> prev, next;

        public DNode(Item item) {
            this.item = item;
        }
    }

    public static class SNode {
        public int val;
        public SNode next;

        public SNode(int val) {
            this.val = val;
        }
    }

    // ==================== 哨兵双链表（盲写） ====================

    public static class SentinelList<Item> {
        private final DNode<Item> head = new DNode<>(null);
        private final DNode<Item> tail = new DNode<>(null);
        private int n;

        // TODO 第 1 题（盲写）：接通哨兵 head 与 tail
        public SentinelList() {
            head.next = tail;
            tail.prev = head;
            n = 0;
        }

        public int size() {
            return n;
        }

        public boolean isEmpty() {
            return n == 0;
        }

        // TODO 第 2 题（盲写）：头插并返回新节点
        public DNode<Item> addFirst(Item item) {
            DNode<Item> first = new DNode<>(item);
            DNode<Item> headNext = head.next;
            head.next = first;
            headNext.prev = first;
            first.prev = head;
            first.next = headNext;
            n++;//Forget
            return first;
        }

        // TODO 第 3 题（盲写）：尾插并返回新节点
        public DNode<Item> addLast(Item item) {
            DNode<Item> last = new DNode<>(item);
            DNode<Item> tailPrev = tail.prev;
            tail.prev = last;
            tailPrev.next = last;
            last.prev = tailPrev;
            last.next = tail;
            n++;//Forget
            return last;
        }

        // TODO 第 4 题（盲写）：O(1) 摘除已知节点 x 并返回其值；非法节点抛 IllegalArgumentException
        public Item remove(DNode<Item> x) {
            if (x == null || x == head || x == tail || x.next == null || x.prev == null) {
                throw new IllegalArgumentException();
            }
//            if (x == null) {               写错了
//                throw new IllegalArgumentException();
//            }
            DNode<Item> nextX = x.next;
            DNode<Item> prevX = x.prev;
            prevX.next = nextX;
            nextX.prev = prevX;
            x.next = null;
            x.prev = null;
            n--;//Forget
            return x.item;
        }

        // TODO 第 5 题（盲写）：将已知节点 x 原节点复位移到表头；非法节点抛 IllegalArgumentException
        public void moveToFirst(DNode<Item> x) {
            if (x == null || x == head || x == tail || x.next == null || x.prev == null) {
                throw new IllegalArgumentException();
            }
//            if (x == null) {               写错了
//                throw new IllegalArgumentException();
//            }
            DNode<Item> nextX = x.next;
            DNode<Item> prevX = x.prev;
            prevX.next = nextX;
            nextX.prev = prevX;
            DNode<Item> headNext = head.next;
            head.next = x;
            headNext.prev = x;
            x.prev = head;
            x.next = headNext;
        }
    }

    // ==================== 单链表指针核心 2 方法（盲写） ====================

    // TODO 第 6 题（盲写）：原地反转单链表并返回新头节点
    public static SNode reverse(SNode head) {
        SNode curr = head;
        SNode prev = null;
        while (curr != null) {
            SNode currNExt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = currNExt;
        }
        return prev;//这里因为最后一个节点是null所以reverse头节点是null
    }

    // TODO 第 7 题（盲写）：合并两条升序单链表并返回新头节点
    public static SNode mergeSorted(SNode l1, SNode l2) {
        SNode dummy = new SNode(0);
        SNode prev = dummy;//Forget
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                prev.next = l1;
                l1 = l1.next;
            } else {
                prev.next = l2;
                l2 = l2.next;
            }
            prev = prev.next;
        }
        while (l1 != null || l2 != null) {
            if (l1 != null) {
                prev.next = l1;
                l1 = l1.next;
            }else {
                prev.next = l2;
                l2 = l2.next;
            }
            prev = prev.next;
        }
        return dummy.next;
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

    private static <Item> String dumpForward(SentinelList<Item> list, int maxSteps) {
        StringBuilder sb = new StringBuilder("[");
        DNode<Item> p = list.head.next;
        int steps = 0;
        while (p != list.tail) {
            if (p == null) return "<broken-null>";
            if (steps > maxSteps) return "<cycle-detected>";
            if (steps > 0) sb.append(", ");
            sb.append(p.item);
            p = p.next;
            steps++;
        }
        sb.append("]");
        return sb.toString();
    }

    private static <Item> String dumpBackward(SentinelList<Item> list, int maxSteps) {
        StringBuilder sb = new StringBuilder("[");
        DNode<Item> p = list.tail.prev;
        int steps = 0;
        while (p != list.head) {
            if (p == null) return "<broken-null>";
            if (steps > maxSteps) return "<cycle-detected>";
            if (steps > 0) sb.append(", ");
            sb.append(p.item);
            p = p.prev;
            steps++;
        }
        sb.append("]");
        return sb.toString();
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

    private static String dumpS(SNode head, int maxSteps) {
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
        System.out.println("=== 第 1~3 题测试：哨兵初始化 + addFirst + addLast ===");
        try {
            SentinelList<String> list = new SentinelList<>();
            check("S1 空表哨兵互指且 size=0、isEmpty=true",
                    list.head.next == list.tail && list.tail.prev == list.head
                            && list.size() == 0 && list.isEmpty());

            DNode<String> b = list.addFirst("B");
            DNode<String> a = list.addFirst("A");
            check("S2 连续 addFirst(B, A)：顺序 [A, B]、反序 [B, A]、size=2、返回对应原节点",
                    a != null && b != null && list.head.next == a && list.tail.prev == b
                            && list.size() == 2
                            && "[A, B]".equals(dumpForward(list, 10))
                            && "[B, A]".equals(dumpBackward(list, 10)));

            DNode<String> c = list.addLast("C");
            DNode<String> d = list.addLast("D");
            check("S3 再连续 addLast(C, D)：顺序 [A, B, C, D]、反序 [D, C, B, A]、size=4",
                    c != null && d != null && list.tail.prev == d && list.size() == 4
                            && "[A, B, C, D]".equals(dumpForward(list, 10))
                            && "[D, C, B, A]".equals(dumpBackward(list, 10)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1~3 题运行异常：" + t);
        }

        System.out.println("\n=== 第 4 题测试：SentinelList.remove ===");
        try {
            SentinelList<String> list = new SentinelList<>();
            DNode<String> a = list.addLast("A");
            DNode<String> b = list.addLast("B");
            DNode<String> c = list.addLast("C");

            String removedB = list.remove(b);
            check("R1 删中间节点 B：返回值、size=2、正反双向链完整",
                    "B".equals(removedB) && list.size() == 2
                            && "[A, C]".equals(dumpForward(list, 10))
                            && "[C, A]".equals(dumpBackward(list, 10)));

            check("R2 被删节点 B 的 prev/next 已置 null",
                    b != null && b.prev == null && b.next == null);

            check("R3 重复删除已摘除节点 B 抛 IllegalArgumentException 且 size 不变",
                    throwsIAE(() -> list.remove(b)) && list.size() == 2);

            String removedA = list.remove(a);
            String removedC = list.remove(c);
            check("R4 依次删头尾清空后 size=0、isEmpty=true、哨兵互指",
                    "A".equals(removedA) && "C".equals(removedC)
                            && list.size() == 0 && list.isEmpty()
                            && list.head.next == list.tail && list.tail.prev == list.head);

            list.addFirst("Y");
            list.addFirst("X");
            check("R5 清空后再 addFirst(Y, X) 正反双向链仍正常（对象可复用）",
                    list.size() == 2
                            && "[X, Y]".equals(dumpForward(list, 10))
                            && "[Y, X]".equals(dumpBackward(list, 10)));

            check("R6 非法参数守卫：remove(null / head / tail) 均抛 IllegalArgumentException",
                    throwsIAE(() -> list.remove(null))
                            && throwsIAE(() -> list.remove(list.head))
                            && throwsIAE(() -> list.remove(list.tail))
                            && list.size() == 2);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 4 题运行异常：" + t);
        }

        System.out.println("\n=== 第 5 题测试：SentinelList.moveToFirst ===");
        try {
            SentinelList<String> list = new SentinelList<>();
            DNode<String> n1 = list.addLast("1");
            DNode<String> n2 = list.addLast("2");
            DNode<String> n3 = list.addLast("3");

            list.moveToFirst(n3);
            check("M1 尾节点 3 移到表头：正反链一致、size=3、原节点引用复用",
                    list.size() == 3 && list.head.next == n3
                            && "[3, 1, 2]".equals(dumpForward(list, 10))
                            && "[2, 1, 3]".equals(dumpBackward(list, 10)));

            list.moveToFirst(n1);
            check("M2 中间节点 1 移到表头：正反链一致、size=3、原节点引用复用",
                    list.size() == 3 && list.head.next == n1
                            && "[1, 3, 2]".equals(dumpForward(list, 10))
                            && "[2, 3, 1]".equals(dumpBackward(list, 10)));

            list.moveToFirst(n1);
            check("M3 已在表头的节点 1 再移头：无环、顺序与 size 不变",
                    list.size() == 3 && list.head.next == n1
                            && "[1, 3, 2]".equals(dumpForward(list, 10))
                            && "[2, 3, 1]".equals(dumpBackward(list, 10)));

            SentinelList<String> single = new SentinelList<>();
            DNode<String> only = single.addLast("ONLY");
            single.moveToFirst(only);
            check("M4 单节点链表 moveToFirst：无环、size=1、哨兵完好",
                    single.size() == 1 && single.head.next == only && single.tail.prev == only
                            && "[ONLY]".equals(dumpForward(single, 5))
                            && "[ONLY]".equals(dumpBackward(single, 5)));

            list.remove(n3);
            list.addLast("4");
            check("M5 moveToFirst 后继续 remove/addLast 仍正反一致（对象可复用）",
                    list.size() == 3
                            && "[1, 2, 4]".equals(dumpForward(list, 10))
                            && "[4, 2, 1]".equals(dumpBackward(list, 10)));

            check("M6 非法参数守卫：null / head / tail / 已删节点均抛 IllegalArgumentException",
                    throwsIAE(() -> list.moveToFirst(null))
                            && throwsIAE(() -> list.moveToFirst(list.head))
                            && throwsIAE(() -> list.moveToFirst(list.tail))
                            && throwsIAE(() -> list.moveToFirst(n3))
                            && list.size() == 3);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 5 题运行异常：" + t);
        }

        System.out.println("\n=== 第 6 题测试：reverse 原地反转 ===");
        try {
            check("V1 空表 reverse(null) 返回 null", reverse(null) == null);

            SNode single = new SNode(7);
            SNode revSingle = reverse(single);
            check("V2 单节点 [7] 反转返回原节点且无环",
                    revSingle == single && "[7]".equals(dumpS(revSingle, 5)));

            SNode a1 = new SNode(1), a2 = new SNode(2), a3 = new SNode(3), a4 = new SNode(4), a5 = new SNode(5);
            a1.next = a2; a2.next = a3; a3.next = a4; a4.next = a5;
            SNode rev5 = reverse(a1);
            check("V3 [1,2,3,4,5] 原地反转得 [5,4,3,2,1] 且原头 1 末尾指 null",
                    rev5 == a5 && a1.next == null && "[5, 4, 3, 2, 1]".equals(dumpS(rev5, 10)));

            SNode back5 = reverse(rev5);
            check("V4 连续反转两次还原 [1,2,3,4,5]（对象可复用）",
                    back5 == a1 && "[1, 2, 3, 4, 5]".equals(dumpS(back5, 10)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 6 题运行异常：" + t);
        }

        System.out.println("\n=== 第 7 题测试：mergeSorted 合并有序单链表 ===");
        try {
            check("G1 空链边界：(null,null)->null、(null,[2,4])->[2,4]、([1,3],null)->[1,3]",
                    mergeSorted(null, null) == null
                            && "[2, 4]".equals(dumpS(mergeSorted(null, buildList(2, 4)), 5))
                            && "[1, 3]".equals(dumpS(mergeSorted(buildList(1, 3), null), 5)));

            check("G2 交错等长 [1,3,5] 与 [2,4,6] 合并得 [1, 2, 3, 4, 5, 6]",
                    "[1, 2, 3, 4, 5, 6]".equals(dumpS(mergeSorted(buildList(1, 3, 5), buildList(2, 4, 6)), 10)));

            check("G3 不等长含重复值 [1,2,2] 与 [2,3,7,9] 合并得 [1, 2, 2, 2, 3, 7, 9]",
                    "[1, 2, 2, 2, 3, 7, 9]".equals(dumpS(mergeSorted(buildList(1, 2, 2), buildList(2, 3, 7, 9)), 12)));

            check("G4 两侧整段拼接：[1,2]+[10,20,30] 与 [10,20,30]+[1,2] 均得 [1, 2, 10, 20, 30]",
                    "[1, 2, 10, 20, 30]".equals(dumpS(mergeSorted(buildList(1, 2), buildList(10, 20, 30)), 10))
                            && "[1, 2, 10, 20, 30]".equals(dumpS(mergeSorted(buildList(10, 20, 30), buildList(1, 2)), 10)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 7 题运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：自编块 2A 盲写靶向复核题（无官方题号），抽取 §2.2 DoublyLinkedList 哨兵初始化/头尾插/O(1)删/原节点移头 与 §2.3 LinkedListOps 原地反转/合并有序链表。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md（§2.2 & §2.3 留存复核）
 * 本套覆盖错点：
 *   - A1（守卫在取值/改线之前 / 短路顺序）→ 判据 R3/R6/M6/V1/G1（null/哨兵/已摘除节点守卫必须在解引用前）
 *   - A3（状态同步：增减更新 n，移头不改 n）→ 判据 S1/S2/S3/R1/R3/R4/M1/M2/M3
 *   - A4（语句顺序倒）→ 判据 S2/S3/R1/M1/V3/G2（先暂存旧邻接再改指针；先挂节点再推 tail）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 S1/S2/S3/R1/M1/V3/G2（head.next = tail、x.prev.next = x.next、curr.next = prev、tail.next = l1）
 *   - A8（死循环 / 防成环）→ 判据 M3/M4/V2/V3/V4（表头再移头不自环；反转无环且推进无条件）
 *   - A9（空输入返回 null）→ 判据 V1/G1
 *   - A13（变量作用域 / 循环外声明指针）→ 判据 V3/G2（prev/curr、dummy/tail 声明在循环外）
 *   - A14（按约定抛 IllegalArgumentException）→ 判据 R3/R6/M6
 *   - B9（&& 与 || 组合）→ 判据 R6/M6/G2
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   链表改线中 `head.next = tail`、`x.prev.next = x.next`、`curr.next = prev`、`tail.next = l1` 的 `=` 左边是节点字段而非普通变量名，
 *   必须这样赋值才能修改节点之间的真实引用。
 *
 * 判据四行：
 * - 正常路径考什么：哨兵双链表初始化、头尾插改 4 根线、O(1) 摘除与原节点复位移头、单链表原地三指针反转、虚拟头节点合并两条升序单链表。
 * - 边界考什么：空表哨兵互指、null/哨兵/重复删已摘除节点、已在表头与单节点 moveToFirst、空表与单节点反转、任一链为空与双侧剩余段拼接。
 * - 对象还能不能接着用：清空后继续 addFirst、moveToFirst 后继续 remove/addLast 正反双向链完整；reverse 两次还原原链无环。
 * - 不考什么：不重考 iterator 模板，不考 findMiddle 与 Floyd（Q2 推导已通过），不使用 java.util 容器类。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（自编块 2A 盲写靶向复核题，对齐 §2.2 & §2.3 核心方法）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体严禁 java.util 容器，零 java.util import）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（保留哨兵 head/tail、addFirst/addLast/remove(DNode)/moveToFirst(DNode)、reverse(SNode)、mergeSorted(SNode, SNode)）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲，非同骨架连出）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（实算 SHA256 前 8 位 = 0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A3 A4 A5 A8 A9 A13 A14 B9 共 9 条）
 * - [x] 除"建议用时 25 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
