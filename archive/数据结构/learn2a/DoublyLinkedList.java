// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2A §2.2 哨兵双向链表 DoublyLinkedList<Item>
 *
 * 硬约束：
 * 1. 严禁引入 java.util 容器类（仅保留已写好的 Iterator、NoSuchElementException）。
 * 2. 不要改动类名、DNode 结构、字段名（head、tail、n）以及已有公开方法的签名。
 * 3. 哨兵不变式：初始 head.next = tail 且 tail.prev = head；
 *    两个哨兵永不存业务数据、永不为 null、永不可被删除或移动。
 *
 * 分步完成顺序（每写完一步即可运行 main，看对应 [PASS]）：
 * - 第 1 步：DoublyLinkedList()、size()、isEmpty()
 * - 第 2 步：addFirst(Item item)、addLast(Item item)
 * - 第 3 步：remove(DNode<Item> x)、removeFirst()、removeLast()
 * - 第 4 步：moveToFirst(DNode<Item> x)、iterator()
 *
 * 建议用时：45 分钟（分块做，到点就停）。
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoublyLinkedList<Item> implements Iterable<Item> {
    public static class DNode<Item> {
        public Item item;
        public DNode<Item> prev, next;

        public DNode(Item item) {
            this.item = item;
        }
    }

    private final DNode<Item> head = new DNode<>(null);
    private final DNode<Item> tail = new DNode<>(null);
    private int n;

    // ==================== 第 1 步：接通哨兵与基础状态 ====================

    public DoublyLinkedList() {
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

    // ==================== 第 2 步：头插与尾插 ====================

    public DNode<Item> addFirst(Item item) {
        DNode<Item> first;
        first = new DNode<>(item);
        DNode<Item> oldHeadNext = head.next;
        first.prev = head;
        first.next = oldHeadNext;
        head.next = first;
        oldHeadNext.prev = first;
        n++;
        // TODO 第 2 步：新建 DNode(item)，挂到 head 与 head.next 之间（改 4 根线），n++，返回这个新节点
        return first;
    }

    public DNode<Item> addLast(Item item) {
        DNode<Item> last;
        last = new DNode<>(item);
        DNode<Item> oldTailPrev = tail.prev;
        tail.prev = last;
        last.prev = oldTailPrev;
        oldTailPrev.next = last;
        last.next = tail;
        n++;
        // TODO 第 2 步：新建 DNode(item)，挂到 tail.prev 与 tail 之间（改 4 根线），n++，返回这个新节点
        return last;
    }

    // ==================== 第 3 步：O(1) 摘除与头尾删 ====================

    public Item remove(DNode<Item> x) {
        if (x == null || x == head || x == tail || x.next == null || x.prev == null) {
            throw new IllegalArgumentException();
        }
        DNode<Item> oldX = x;
//        x.prev = x.next;
        DNode<Item> preVx = x.prev;
        DNode<Item> nexTx = x.next;
        preVx.next = nexTx;
        nexTx.prev = preVx;
        x.prev = null;
        x.next = null;
        n--;
        // TODO 第 3 步：
        // 1. 守卫：x == null || x == head || x == tail || x.prev == null || x.next == null 抛 IllegalArgumentException
        // 2. 摘除 x（让 x.prev 与 x.next 互相牵手）
        // 3. 断开 x 自己的前后指针（x.prev = null; x.next = null; 防游离 & 防重复删）
        // 4. n-- 并返回 x.item
        return oldX.item;
    }

    public Item removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        DNode<Item> x = head.next;
        remove(x);
        // TODO 第 3 步：空表抛 NoSuchElementException；否则复用 remove(...) 删除表头第一个真实节点并返回其值
        return x.item;
    }

    public Item removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        DNode<Item> x = tail.prev;
        remove(x);
        // TODO 第 3 步：空表抛 NoSuchElementException；否则复用 remove(...) 删除表尾最后一个真实节点并返回其值
        return x.item;
    }

    // ==================== 第 4 步：原节点复位移头与正序遍历 ====================

    public void moveToFirst(DNode<Item> x) {
        if (x == null || x == tail || x == head || x.prev == null || x.next == null) {
            throw new IllegalArgumentException();
        }
        if (x == head.next) {
            return;
        }
        DNode<Item> prevX = x.prev;
        DNode<Item> nextX = x.next;
        prevX.next = nextX;
        nextX.prev = prevX;
        DNode<Item> nextHead = head.next;
        head.next = x;
        x.prev = head;
        x.next = nextHead;
        nextHead.prev = x;
        // TODO 第 4 步：
        // 1. 守卫：x == null || x == head || x == tail || x.prev == null || x.next == null 抛 IllegalArgumentException
        // 2. 若 x 已经在表头（x == head.next），直接 return
        // 3. 从当前位置摘除 x，再原样挂到 head 与 head.next 之间（不新建节点、不改 n！）
    }

    @Override
    public Iterator<Item> iterator() {
        Iterator<Item> it = new Iterator<Item>() {
            DNode<Item> index = head.next;

            @Override
            public boolean hasNext() {
                if (index == tail) {
                    return false;
                }
                return true;
            }

            @Override
            public Item next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                DNode<Item> oldIndex = index;
                index = index.next;
                return oldIndex.item;
            }
        };
        // TODO 第 4 步：从 head.next 开始往后走到 tail 为止（不含哨兵）；耗尽后再调 next() 抛 NoSuchElementException
        return it;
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

    private static void checkException(String name, Class<? extends Throwable> expected, Runnable action) {
        try {
            action.run();
            failCount++;
            System.out.println("[FAIL] " + name + "（未抛 " + expected.getSimpleName() + "）");
        } catch (Throwable t) {
            if (expected.isInstance(t)) {
                passCount++;
                System.out.println("[PASS] " + name);
            } else {
                failCount++;
                System.out.println("[FAIL] " + name + "（抛了 " + t.getClass().getSimpleName() + "，期望 " + expected.getSimpleName() + "）");
            }
        }
    }

    /** 校验双向链指针完整性（防断链、防只连单向、防成环死循环） */
    private static boolean linksValid(DoublyLinkedList<?> list) {
        if (list.head == null || list.tail == null || list.n < 0) return false;
        if (list.head.prev != null || list.tail.next != null) return false;

        int forwardCount = 0;
        DNode<?> curr = list.head;
        int limit = list.n + 2;
        while (curr != list.tail) {
            DNode<?> nxt = curr.next;
            if (nxt == null || nxt.prev != curr) return false;
            curr = nxt;
            forwardCount++;
            if (forwardCount > limit) return false; // 成环防死循环
        }
        if (forwardCount != list.n + 1) return false;

        int backwardCount = 0;
        curr = list.tail;
        while (curr != list.head) {
            DNode<?> prv = curr.prev;
            if (prv == null || prv.next != curr) return false;
            curr = prv;
            backwardCount++;
            if (backwardCount > limit) return false;
        }
        return backwardCount == list.n + 1;
    }

    private static String dumpForward(DoublyLinkedList<?> list) {
        if (!linksValid(list)) return "<broken-links>";
        StringBuilder sb = new StringBuilder("[");
        DNode<?> p = list.head.next;
        while (p != list.tail) {
            if (sb.length() > 1) sb.append(", ");
            sb.append(p.item);
            p = p.next;
        }
        sb.append("]");
        return sb.toString();
    }

    private static String dumpBackward(DoublyLinkedList<?> list) {
        if (!linksValid(list)) return "<broken-links>";
        StringBuilder sb = new StringBuilder("[");
        DNode<?> p = list.tail.prev;
        while (p != list.head) {
            if (sb.length() > 1) sb.append(", ");
            sb.append(p.item);
            p = p.prev;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== 第 1 步测试：哨兵初始化 / size / isEmpty ===");
        try {
            DoublyLinkedList<Integer> s1 = new DoublyLinkedList<>();
            check("S1-1 初始 head.next==tail 且 tail.prev==head",
                    s1.head.next == s1.tail && s1.tail.prev == s1.head);
            check("S1-2 初始 size()==0、isEmpty()==true 且双向链合法",
                    s1.size() == 0 && s1.isEmpty() && linksValid(s1));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1 步运行异常：" + t);
        }

        System.out.println("\n=== 第 2 步测试：addFirst / addLast（正反向指针全检） ===");
        try {
            DoublyLinkedList<Integer> s2 = new DoublyLinkedList<>();
            DNode<Integer> n2 = s2.addFirst(2);
            DNode<Integer> n1 = s2.addFirst(1);
            DNode<Integer> n3 = s2.addLast(3);
            check("S2-1 混合头尾插返回对应节点且内容正确",
                    n1 != null && n2 != null && n3 != null
                            && Integer.valueOf(1).equals(n1.item)
                            && Integer.valueOf(2).equals(n2.item)
                            && Integer.valueOf(3).equals(n3.item));
            check("S2-2 正序为 [1, 2, 3]、逆序为 [3, 2, 1]、size()==3",
                    "[1, 2, 3]".equals(dumpForward(s2))
                            && "[3, 2, 1]".equals(dumpBackward(s2))
                            && s2.size() == 3 && !s2.isEmpty());

            // 另一组仅用 addLast 从空表插入
            DoublyLinkedList<String> words = new DoublyLinkedList<>();
            words.addLast("alpha");
            words.addLast("beta");
            check("S2-3 空表直接 addLast 两次得 [alpha, beta]",
                    "[alpha, beta]".equals(dumpForward(words))
                            && "[beta, alpha]".equals(dumpBackward(words))
                            && words.size() == 2);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 2 步运行异常：" + t);
        }

        System.out.println("\n=== 第 3 步测试：remove(DNode) / removeFirst / removeLast / 删空复用 ===");
        try {
            DoublyLinkedList<Integer> s3 = new DoublyLinkedList<>();
            checkException("S3-1 空表 removeFirst() 抛 NoSuchElementException",
                    NoSuchElementException.class, s3::removeFirst);
            checkException("S3-2 空表 removeLast() 抛 NoSuchElementException",
                    NoSuchElementException.class, s3::removeLast);

            DNode<Integer> a = s3.addLast(10);
            DNode<Integer> b = s3.addLast(20);
            DNode<Integer> c = s3.addLast(30);

            Integer mid = s3.remove(b);
            check("S3-3 remove(中间节点20) 返回 20，剩 [10, 30] 且 b 前后指针置 null",
                    Integer.valueOf(20).equals(mid)
                            && "[10, 30]".equals(dumpForward(s3))
                            && "[30, 10]".equals(dumpBackward(s3))
                            && s3.size() == 2
                            && b != null && b.prev == null && b.next == null);

            checkException("S3-4 重复删除已摘除节点 b 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> s3.remove(b));
            checkException("S3-5 remove(null) 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> s3.remove(null));
            checkException("S3-6 试图删除哨兵 head 或 tail 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> s3.remove(s3.head));
            checkException("S3-7 试图删除哨兵 tail 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> s3.remove(s3.tail));

            Integer first = s3.removeFirst();
            Integer last = s3.removeLast();
            check("S3-8 removeFirst(10) 与 removeLast(30) 后变空且链完整",
                    Integer.valueOf(10).equals(first)
                            && Integer.valueOf(30).equals(last)
                            && s3.isEmpty() && s3.size() == 0 && linksValid(s3)
                            && a != null && a.prev == null && c != null && c.next == null);

            // 删空后再复用
            s3.addFirst(99);
            s3.addLast(100);
            check("S3-9 删空后再插 99 与 100 -> [99, 100]",
                    "[99, 100]".equals(dumpForward(s3)) && "[100, 99]".equals(dumpBackward(s3)) && s3.size() == 2);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 3 步运行异常：" + t);
        }

        System.out.println("\n=== 第 4 步测试：moveToFirst(原节点复用) / iterator ===");
        try {
            DoublyLinkedList<Integer> s4 = new DoublyLinkedList<>();
            DNode<Integer> n2 = s4.addFirst(2);
            DNode<Integer> n1 = s4.addFirst(1);
            DNode<Integer> n3 = s4.addLast(3); // [1, 2, 3]

            s4.moveToFirst(n3);
            check("S4-1 moveToFirst(n3) 后变为 [3, 1, 2]、size==3 且 head.next 就是原对象 n3",
                    "[3, 1, 2]".equals(dumpForward(s4))
                            && "[2, 1, 3]".equals(dumpBackward(s4))
                            && s4.size() == 3
                            && s4.head.next == n3);

            // 已在表头的节点再次 moveToFirst（不得成环、不得坏链）
            s4.moveToFirst(n3);
            check("S4-2 已在表头的 n3 再次 moveToFirst 仍为 [3, 1, 2] 且不损坏指针",
                    "[3, 1, 2]".equals(dumpForward(s4)) && s4.size() == 3 && s4.head.next == n3);

            // 移动中间节点 n2 到表头
            s4.moveToFirst(n2);
            check("S4-3 moveToFirst(中间节点 n2) 得 [2, 3, 1] 且原引用 n1 仍可被直接 remove",
                    "[2, 3, 1]".equals(dumpForward(s4))
                            && Integer.valueOf(1).equals(s4.remove(n1))
                            && "[2, 3]".equals(dumpForward(s4)) && s4.size() == 2);

            checkException("S4-4 moveToFirst(已删节点 n1) 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> s4.moveToFirst(n1));
            checkException("S4-5 moveToFirst(哨兵 head) 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> s4.moveToFirst(s4.head));

            // 迭代器正序遍历 + 连续两次遍历互不干扰
            StringBuilder it1 = new StringBuilder();
            for (Integer x : s4) {
                if (it1.length() > 0) it1.append(",");
                it1.append(x);
            }
            StringBuilder it2 = new StringBuilder();
            for (Integer x : s4) {
                if (it2.length() > 0) it2.append(",");
                it2.append(x);
            }
            check("S4-6 for-each 正序输出 2,3 且不含哨兵，连跑两次一致",
                    "2,3".equals(it1.toString()) && "2,3".equals(it2.toString()));

            DoublyLinkedList<String> empty = new DoublyLinkedList<>();
            Iterator<String> it = empty.iterator();
            checkException("S4-7 空表 iterator().next() 抛 NoSuchElementException",
                    NoSuchElementException.class, () -> {
                        if (it == null) throw new NullPointerException("iterator() 返回了 null");
                        it.next();
                    });
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 4 步运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 口头 / 短答（代码全过后再答） ====================
 * 1. 为什么加了虚拟 head / tail 哨兵，头插、尾插和删除就不用写 if (head == null) 特判？
 * 2. 在缓存（LRU）场景下，为什么必须用 moveToFirst(DNode x) 复用原节点，而不能先 remove(x) 再 addFirst(x.item)？
 *
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：自编题（无官方题号）；虚拟头尾哨兵双向链表模型对齐 CLRS 第 3 版 §10.2 与严蔚敏《数据结构（C 语言版）》第 2 章
 *   （模型对照，验收用例与 moveToFirst 原节点复用契约以本教程 §2.2 与 §3 判据 2 为准）。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md §2.2（判据 2）
 * 本套覆盖错点：
 *   - A1（守卫在取值/解引用之后 / 条件顺序）→ 判据 S3-1/S3-2/S3-4..S3-7/S4-4/S4-5（空表与非法节点守卫先于解引用）
 *   - A3（忘更新 n 或状态失步）→ 判据 S2-2/S2-3/S3-3/S3-8/S4-1/S4-3（add 增 n、remove 减 n、moveToFirst 不改 n）
 *   - A4（语句顺序倒）→ 判据 S2-1..S2-3/S3-3/S4-1/S4-2（插入先接新节点或暂存邻节点防丢链；删除先摘除再置 null）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 S2-1..S4-3（head.next = node、x.prev.next = x.next、x.prev = null）
 *   - A8（死循环 / 指针成环 / 迭代推进）→ 判据 S4-2/S4-6（linksValid 步数上限防成环；iterator 推进至 tail 停止）
 *   - A13（变量作用域 / 内部类游标位置）→ 判据 S4-6/S4-7（iterator 每次返回独立游标，连续遍历两次一致）
 *   - B9（|| 与 && 组合）→ 判据 S3-4..S3-7/S4-4/S4-5（五项非法守卫短路 || 顺序，null 判断排第一）
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   在双链表接线与摘除里，`x.prev.next = x.next`、`x.next.prev = x.prev`、`head.next = node`、`x.prev = null`
 *   的 `=` 左边是节点的指针字段而不是普通局部变量名，这里必须这样写才能真正把链表指针改过去。
 *
 * 判据四行：
 * - 正常路径考什么：虚拟 head/tail 哨兵初始化、4 根线头插/尾插返回 DNode、已知节点 O(1) 摘除与头尾删、moveToFirst(DNode) 原节点复位移头（不新建、不改 n）及 0..n-1 顺序迭代。
 * - 边界考什么：空表 addFirst/addLast、空表 removeFirst/removeLast 抛 NoSuchElementException、remove/moveToFirst 传入 null/哨兵/已摘除节点抛 IllegalArgumentException、已在表头的节点再次 moveToFirst 不成环。
 * - 对象还能不能接着用：连续删空后可继续头尾插且双向指针一致；moveToFirst 后原节点引用依然有效，可直接再传给 remove(x)；连续两次 for-each 遍历互不干扰。
 * - 不考什么：不考单链表反转/快慢指针/Floyd 判环（§2.3）、不考哈希表联动的完整 LRUCache（块 5B）、不使用 java.util 容器类。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（已标自编题 + CLRS §10.2 / 严蔚敏第 2 章模型对照与教程 §2.2/§3 判据，无未核付费书必做题）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体禁 java.util 容器，仅白名单 Iterator/NoSuchElementException）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（保留 DoublyLinkedList、DNode、head/tail/n 及 moveToFirst(DNode) 等全部不可变项）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（实算 SHA256 前 8 位 = 0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A3 A4 A5 A8 A13 B9 共 7 条）
 * - [x] 除"建议用时 45 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
