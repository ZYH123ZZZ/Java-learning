// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2B §2.1 单链表头插背包 Bag<Item>
 *
 * 硬约束：
 * 1. 严禁引入 java.util 容器类（仅保留已写好的 Iterator、NoSuchElementException）。
 * 2. 不要改动类名、Node 结构、字段名（first、n）以及已有公开方法的签名。
 * 3. add(Item item) 必须使用【头插】，使迭代顺序与插入顺序相反（例如依次 add 5、1、2，遍历输出 2 1 5）。
 *
 * 分步完成顺序（每写完一步即可运行 main，看对应 [PASS]）：
 * - 第 1 步：Bag()、isEmpty()、size()、add(Item item)
 * - 第 2 步：iterator()
 *
 * 建议用时：20 分钟（到点就停）。
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Bag<Item> implements Iterable<Item> {
    private static class Node<Item> {
        private Item item;
        private Node<Item> next;

    }

    private Node<Item> first;
    private int n;

    // ==================== 第 1 步：空背包状态与头插 add ====================

    public Bag() {
        n = 0;
        first = null;
        // TODO: 初始化空背包
    }

    public boolean isEmpty() {
        // TODO: 背包是否为空
        return n == 0;
    }

    public int size() {
        // TODO: 返回当前元素个数
        return n;
    }

    public void add(Item item) {
        Node<Item> firstOld = first;
        Node<Item> itemNode = new Node<>();
        itemNode.item = item;
        first = itemNode;
        first.next = firstOld;
        n++;
        // TODO: 头插新节点，并更新元素个数 n
    }

    // ==================== 第 2 步：迭代器（从 first 走到 null） ====================

    @Override
    public Iterator<Item> iterator() {
        Iterator<Item> it = new Iterator<Item>() {
            Node<Item> indexFirst = first;
            @Override
            public boolean hasNext() {
                return indexFirst != null;
            }

            @Override
            public Item next() {
                if (indexFirst == null) {
                    throw new NoSuchElementException();
                }
                Item firstItem = indexFirst.item;
                indexFirst = indexFirst.next;
                return firstItem;
            }
        };
        // TODO: 返回独立游标迭代器；hasNext() 判断是否到尾，next() 判空抛 NoSuchElementException 后取值并推进
        return it;
    }

    // ==================== 以下为自测脚手架（不要修改） ====================

    private static int passCount = 0;
    private static int failCount = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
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
            System.out.println("[FAIL] " + name + "（未抛出预期异常 " + expected.getSimpleName() + "）");
        } catch (Throwable t) {
            if (expected.isInstance(t)) {
                passCount++;
                System.out.println("[PASS] " + name);
            } else {
                failCount++;
                System.out.println("[FAIL] " + name + "（预期 " + expected.getSimpleName() + "，实际 " + t + "）");
            }
        }
    }

    private static <T> String dumpNodes(Bag<T> bag) {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = bag.first;
        int limit = Math.max(bag.n, 20) + 5;
        int steps = 0;
        while (cur != null) {
            if (++steps > limit) {
                return "<CYCLE>";
            }
            if (steps > 1) {
                sb.append(", ");
            }
            sb.append(cur.item);
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }

    private static <T> int countNodes(Bag<T> bag) {
        Node<T> cur = bag.first;
        int limit = Math.max(bag.n, 20) + 5;
        int count = 0;
        while (cur != null) {
            if (++count > limit) {
                return -1;
            }
            cur = cur.next;
        }
        return count;
    }

    private static <T> String joinForEach(Bag<T> bag) {
        StringBuilder sb = new StringBuilder();
        int limit = Math.max(bag.n, 20) + 5;
        int steps = 0;
        for (T x : bag) {
            if (++steps > limit) {
                return "<CYCLE>";
            }
            if (steps > 1) {
                sb.append(" ");
            }
            sb.append(x);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== 第 1 步：空背包状态与头插 add ===");
        try {
            Bag<Integer> b1 = new Bag<>();
            check("S1-1 新建空背包 isEmpty==true、size==0、first==null",
                    b1.isEmpty() && b1.size() == 0 && b1.first == null);

            b1.add(5);
            check("S1-2 单元素 add(5) 后非空、size==1、链为 [5] 且尾为 null",
                    !b1.isEmpty() && b1.size() == 1
                            && "[5]".equals(dumpNodes(b1))
                            && b1.first != null && b1.first.next == null);

            b1.add(1);
            b1.add(2);
            check("S1-3 依次 add(5,1,2) 后 size==3、底层头插链为 [2, 1, 5] 且无环",
                    b1.size() == 3 && countNodes(b1) == 3 && "[2, 1, 5]".equals(dumpNodes(b1)));

            Bag<String> bStr = new Bag<>();
            bStr.add("a");
            bStr.add("b");
            bStr.add("c");
            bStr.add("a");
            check("S1-4 泛型 String 含重复元素 add(a,b,c,a) 后 size==4、链为 [a, c, b, a]",
                    bStr.size() == 4 && countNodes(bStr) == 4 && "[a, c, b, a]".equals(dumpNodes(bStr)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1 步运行异常：" + t);
        }

        System.out.println("\n=== 第 2 步：iterator() 遍历与边界 ===");
        try {
            Bag<Integer> b2 = new Bag<>();
            b2.add(5);
            b2.add(1);
            b2.add(2);
            check("S2-1 判据 1：依次 add(5,1,2)，for-each 输出 \"2 1 5\"",
                    "2 1 5".equals(joinForEach(b2)));

            Bag<Integer> empty = new Bag<>();
            Iterator<Integer> emptyIt = empty.iterator();
            check("S2-2 空背包 for-each 走 0 步且 iterator().hasNext()==false",
                    emptyIt != null && !emptyIt.hasNext() && "".equals(joinForEach(empty)));

            String firstPass = joinForEach(b2);
            String secondPass = joinForEach(b2);
            check("S2-3 连续两次 for-each 输出一致且不破坏 first 与 size",
                    "2 1 5".equals(firstPass) && "2 1 5".equals(secondPass)
                            && b2.size() == 3 && "[2, 1, 5]".equals(dumpNodes(b2)));

            checkException("S2-4 空背包 iterator().next() 抛 NoSuchElementException",
                    NoSuchElementException.class, () -> {
                        Iterator<Integer> it = empty.iterator();
                        if (it == null) {
                            throw new NullPointerException("iterator() 返回了 null");
                        }
                        it.next();
                    });

            Bag<Integer> single = new Bag<>();
            single.add(42);
            Iterator<Integer> singleIt = single.iterator();
            boolean singleOk = singleIt != null && singleIt.hasNext()
                    && Integer.valueOf(42).equals(singleIt.next())
                    && !singleIt.hasNext();
            check("S2-5 单元素迭代器取 1 次得 42，之后 hasNext()==false", singleOk);
            checkException("S2-6 单元素迭代器走完后再调 next() 抛 NoSuchElementException",
                    NoSuchElementException.class, () -> {
                        if (singleIt == null) {
                            throw new NullPointerException("iterator() 返回了 null");
                        }
                        singleIt.next();
                    });

            b2.add(99);
            check("S2-7 遍历后继续 add(99) 对象可复用，size==4 且输出 \"99 2 1 5\"",
                    b2.size() == 4 && "99 2 1 5".equals(joinForEach(b2)));

            Bag<String> sBag = new Bag<>();
            sBag.add("x");
            sBag.add("y");
            check("S2-8 第二组类型 Bag<String> add(x,y) 遍历输出 \"y x\"",
                    "y x".equals(joinForEach(sBag)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 2 步运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 口头 / 短答（代码全过后再答） ====================
 * 1. Bag 为什么采用头插而不是尾插？这与后面块 6（图邻接表）有什么关系？
 * 2. 在 iterator() 里为什么要新建独立游标 current = first 来往后走，而不能直接把成员变量 first = first.next 往后移？
 *
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：algs4 1.3 官方源码 Bag.java（https://algs4.cs.princeton.edu/13stacks/Bag.java.html）。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2B_栈链队循环队列与单调栈.md §2.1（判据 1）
 * 本套覆盖错点：
 *   - A1（守卫在取值之前 / 条件顺序）→ 判据 S2-4/S2-6（next() 必须先判 !hasNext() 抛异常，再解引用 current.item）
 *   - A3（状态未同步更新）→ 判据 S1-2/S1-3/S1-4/S2-7（add 必须 n++，确保 size() 与实际节点数一致）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 S1-2/S1-3/S1-4（first.item = item、first.next = oldfirst）
 *   - A8（死循环 / 指针成环 / 推进无条件）→ 判据 S1-3/S2-1/S2-5（dumpNodes/joinForEach 步数上限防成环；next() 推进 current = current.next 至 null 停止）
 *   - A13（变量作用域 / 独立游标位置）→ 判据 S2-3（iterator() 每次返回独立游标，不得直接改动成员变量 first）
 *   - A14（异常类型契约）→ 判据 S2-4/S2-6（空迭代器 next() 抛 unchecked 异常 NoSuchElementException，方法签名不加 throws）
 *   - A15/A16（多组数据与防写死）→ 判据 S1-4/S2-8（Integer 与 String 两组不同类型与数据）
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   在链表头插里，`first.item = item`、`first.next = oldfirst` 的 `=` 左边是新节点的字段槽位而不是普通局部变量名，
 *   这里必须这样写才能把数据和后继链真正挂到新节点上。
 *
 * 判据四行：
 * - 正常路径考什么：单链表头插 add(Item)（先保存旧 first 再挂新节点并 n++）、isEmpty/size 状态维护，以及从 first 走到 null 的泛型迭代器遍历（逆插入序）。
 * - 边界考什么：空背包初始化与 0 步遍历、空到单元素首次头插（尾指向 null）、空迭代器与单元素走完后再调 next() 抛 NoSuchElementException、含重复元素不丢节点。
 * - 对象还能不能接着用：连续两次 for-each 遍历输出完全一致且不破坏 first 与 size；遍历完后再 add(99) 新元素仍可正确挂到链头并参与下一次遍历。
 * - 不考什么：不考删除元素（Bag 设计不支持 remove）、不考尾插与队列双指针（留待 LinkedQueue）、不考迭代并发修改检测（fail-fast 留待块 5B）、不使用 java.util 容器类。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（algs4 1.3 官方源码 Bag.java，已附官方 URL）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体禁 java.util 容器，仅白名单 Iterator/NoSuchElementException）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（保留 Bag<Item>、Node<Item>、first/n、头插约定与官方公开签名）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（实算 SHA256 前 8 位 = 0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A3 A5 A8 A13 A14 A15 A16 共 8 条）
 * - [x] 除"建议用时 20 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
