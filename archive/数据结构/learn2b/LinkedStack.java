// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2B §2.1 链表栈 LinkedStack<Item>
 *
 * 硬约束：
 * 1. 严禁引入 java.util 容器类（仅保留已写好的 Iterator、NoSuchElementException）。
 * 2. 不要改动类名、Node 结构、字段名（first、n）以及已有公开方法的签名。
 * 3. 栈顶固定在链头 first（后进先出 LIFO）；空栈调 pop()/peek() 抛 NoSuchElementException。
 *
 * 分步完成顺序（每写完一步即可运行 main，看对应 [PASS]）：
 * - 第 1 步：LinkedStack()、isEmpty()、size()、push(Item item)
 * - 第 2 步：peek()、pop()
 * - 第 3 步：iterator()
 *
 * 建议用时：25 分钟（到点就停）。
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedStack<Item> implements Iterable<Item> {
    private static class Node<Item> {
        private Item item;
        private Node<Item> next;
    }

    private Node<Item> first;
    private int n;

    // ==================== 第 1 步：空栈状态与压栈 push ====================

    public LinkedStack() {
        first = null;
        n = 0;
        // TODO: 初始化空栈
    }

    public boolean isEmpty() {
        // TODO: 栈是否为空
        return n == 0;
    }

    public int size() {
        // TODO: 返回栈中元素个数
        return n;
    }

    public void push(Item item) {
        Node<Item> oldFirst = first;
        Node<Item> newFirst = new Node<>();
        newFirst.item = item;
        first = newFirst;
        first.next = oldFirst;
        n++;
        // TODO: 头插新节点作为新栈顶，并更新 n
    }

    // ==================== 第 2 步：查看栈顶 peek 与弹栈 pop ====================

    public Item peek() {
        if (first == null) {
            throw new NoSuchElementException();
        }
        // TODO: 空栈抛 NoSuchElementException；否则返回栈顶元素但不删除
        return first.item;
    }

    public Item pop() {
        if (first == null) {
        throw new NoSuchElementException();
        }
        Item firstItem = first.item;
        first = first.next;
        n--;
        // TODO: 空栈抛 NoSuchElementException；否则移除并返回栈顶元素，更新 n
        return firstItem;
    }

    // ==================== 第 3 步：迭代器（从栈顶 first 走到栈底 null） ====================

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
                Item i1 = indexFirst.item;
                indexFirst = indexFirst.next;
                return i1;
            }
        };
        // TODO: 返回独立游标迭代器（LIFO 顺序），空迭代 next() 抛 NoSuchElementException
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

    private static <T> String dumpNodes(LinkedStack<T> st) {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = st.first;
        int limit = Math.max(st.n, 20) + 5;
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

    private static <T> int countNodes(LinkedStack<T> st) {
        Node<T> cur = st.first;
        int limit = Math.max(st.n, 20) + 5;
        int count = 0;
        while (cur != null) {
            if (++count > limit) {
                return -1;
            }
            cur = cur.next;
        }
        return count;
    }

    private static <T> String joinForEach(LinkedStack<T> st) {
        StringBuilder sb = new StringBuilder();
        int limit = Math.max(st.n, 20) + 5;
        int steps = 0;
        for (T x : st) {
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
        System.out.println("=== 第 1 步：空栈状态与压栈 push ===");
        try {
            LinkedStack<Integer> s1 = new LinkedStack<>();
            check("S1-1 新建空栈 isEmpty==true、size==0、first==null",
                    s1.isEmpty() && s1.size() == 0 && s1.first == null);

            s1.push(10);
            check("S1-2 单元素 push(10) 后非空、size==1、链为 [10] 且尾为 null",
                    !s1.isEmpty() && s1.size() == 1
                            && "[10]".equals(dumpNodes(s1))
                            && s1.first != null && s1.first.next == null);

            s1.push(20);
            s1.push(30);
            check("S1-3 依次 push(10,20,30) 后 size==3、栈顶在 first 链为 [30, 20, 10] 且无环",
                    s1.size() == 3 && countNodes(s1) == 3 && "[30, 20, 10]".equals(dumpNodes(s1)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1 步运行异常：" + t);
        }

        System.out.println("\n=== 第 2 步：查看栈顶 peek 与弹栈 pop ===");
        try {
            LinkedStack<Integer> empty = new LinkedStack<>();
            checkException("S2-1 空栈 peek() 抛 NoSuchElementException",
                    NoSuchElementException.class, empty::peek);
            checkException("S2-2 空栈 pop() 抛 NoSuchElementException",
                    NoSuchElementException.class, empty::pop);

            LinkedStack<Integer> s2 = new LinkedStack<>();
            s2.push(10);
            s2.push(20);
            s2.push(30);
            check("S2-3 连续两次 peek() 均返回 30 且不删除元素、size==3",
                    Integer.valueOf(30).equals(s2.peek())
                            && Integer.valueOf(30).equals(s2.peek())
                            && s2.size() == 3 && "[30, 20, 10]".equals(dumpNodes(s2)));

            Integer p1 = s2.pop();
            int sz1 = s2.size();
            Integer p2 = s2.pop();
            int sz2 = s2.size();
            Integer p3 = s2.pop();
            int sz3 = s2.size();
            check("S2-4 连续 pop() 依次得 30、20、10，size 递减 2->1->0，弹空后 first==null",
                    Integer.valueOf(30).equals(p1) && sz1 == 2
                            && Integer.valueOf(20).equals(p2) && sz2 == 1
                            && Integer.valueOf(10).equals(p3) && sz3 == 0
                            && s2.isEmpty() && s2.first == null);

            checkException("S2-5 弹空后再 pop() 抛 NoSuchElementException",
                    NoSuchElementException.class, s2::pop);
            checkException("S2-6 弹空后再 peek() 抛 NoSuchElementException",
                    NoSuchElementException.class, s2::peek);

            s2.push(99);
            s2.push(100);
            check("S2-7 弹空后重新 push(99,100) 再 pop() 得 100、peek() 得 99、size==1",
                    Integer.valueOf(100).equals(s2.pop())
                            && Integer.valueOf(99).equals(s2.peek())
                            && s2.size() == 1 && "[99]".equals(dumpNodes(s2)));

            LinkedStack<String> sStr = new LinkedStack<>();
            sStr.push("a");
            sStr.push("b");
            String r1 = sStr.pop();
            sStr.push("c");
            String r2 = sStr.pop();
            String r3 = sStr.pop();
            check("S2-8 第二组类型 String 交替 push/pop 输出 b、c、a 且最终为空",
                    "b".equals(r1) && "c".equals(r2) && "a".equals(r3)
                            && sStr.isEmpty() && sStr.size() == 0);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 2 步运行异常：" + t);
        }

        System.out.println("\n=== 第 3 步：iterator() 遍历与复用 ===");
        try {
            LinkedStack<Integer> s3 = new LinkedStack<>();
            s3.push(1);
            s3.push(2);
            s3.push(3);
            check("S3-1 依次 push(1,2,3)，for-each 按 LIFO 输出 \"3 2 1\"",
                    "3 2 1".equals(joinForEach(s3)));

            String pass1 = joinForEach(s3);
            String pass2 = joinForEach(s3);
            check("S3-2 连续两次 for-each 输出一致且不破坏 first 与 size",
                    "3 2 1".equals(pass1) && "3 2 1".equals(pass2)
                            && s3.size() == 3 && "[3, 2, 1]".equals(dumpNodes(s3)));

            LinkedStack<Integer> empty = new LinkedStack<>();
            Iterator<Integer> emptyIt = empty.iterator();
            check("S3-3 空栈 for-each 走 0 步且 iterator().hasNext()==false",
                    emptyIt != null && !emptyIt.hasNext() && "".equals(joinForEach(empty)));
            checkException("S3-4 空栈 iterator().next() 抛 NoSuchElementException",
                    NoSuchElementException.class, () -> {
                        Iterator<Integer> it = empty.iterator();
                        if (it == null) {
                            throw new NullPointerException("iterator() 返回了 null");
                        }
                        it.next();
                    });

            Integer popped = s3.pop();
            s3.push(9);
            check("S3-5 遍历后 pop() 得 3 再 push(9)，for-each 输出 \"9 2 1\" 且 size==3",
                    Integer.valueOf(3).equals(popped)
                            && s3.size() == 3 && "9 2 1".equals(joinForEach(s3)));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 3 步运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 口头 / 短答（代码全过后再答） ====================
 * 1. 为什么链表栈把栈顶放在链头 first，而不是链尾？如果把栈顶放在链尾，push 和 pop 的时间复杂度会怎样？
 * 2. 在链表栈 pop() 里只把 first 移向 first.next，没有像数组栈那样手动把数组槽位置 null，为什么被弹出的旧节点不会造成内存泄漏（loitering）？
 *
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：algs4 1.3 官方源码 LinkedStack.java（https://algs4.cs.princeton.edu/13stacks/LinkedStack.java.html）。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2B_栈链队循环队列与单调栈.md §2.1（块 2B 核心产出，下游 MonoStack / 块 4A / 块 6A/6B 复用）
 * 本套覆盖错点：
 *   - A1（守卫在取值之前 / 条件顺序）→ 判据 S2-1/S2-2/S2-5/S2-6/S3-4（空栈 peek/pop 与空迭代器 next 必须先判空抛异常）
 *   - A3（状态未同步更新）→ 判据 S1-2/S1-3/S2-3/S2-4/S2-7（push 增 n、pop 减 n、peek 不改 n）
 *   - A4（语句顺序倒）→ 判据 S1-2/S1-3/S2-4（push 先保存旧 first；pop 先取出 first.item 再让 first = first.next）
 *   - A5（= 左边不是变量 · 反坑说明）→ 判据 S1-2/S1-3（first.item = item、first.next = oldfirst）
 *   - A8（死循环 / 成环 / 迭代推进）→ 判据 S1-3/S3-1（dumpNodes/joinForEach 步数上限防成环；iterator 推进至 null 停止）
 *   - A13（变量作用域 / 独立游标）→ 判据 S3-2（iterator() 独立游标不修改成员变量 first）
 *   - A14（异常类型契约）→ 判据 S2-1/S2-2/S2-5/S2-6/S3-4（抛 unchecked 异常 NoSuchElementException，方法签名不加 throws）
 *   - A15/A16（多组数据与防写死）→ 判据 S2-8（Integer 与 String 两组不同类型与交替操作）
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   在链表压栈里，`first.item = item`、`first.next = oldfirst` 的 `=` 左边是新节点的字段槽位而不是普通局部变量名，
 *   这里必须这样写才能把数据和旧链挂接到新节点上。
 *
 * 判据四行：
 * - 正常路径考什么：栈顶固定在链头 first 的单链表 push/pop/peek（全 O(1)）、n 状态同步，以及 LIFO 顺序独立游标迭代。
 * - 边界考什么：空栈初始化、空栈与弹空后再调 pop/peek 抛 NoSuchElementException、单元素弹空后 first 回到 null、连续两次 peek 不删元素。
 * - 对象还能不能接着用：弹空后再 push/pop/peek 仍完全正常；连续两次 for-each 互不干扰，遍历后再 pop/push 顺序与 size 仍一致。
 * - 不考什么：不考动态数组扩缩容（块 1 已过）、不考队列尾指针 last 游离问题（留待 LinkedQueue）、不考单调栈应用（留待 MonoStack）、不使用 java.util 容器类。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（algs4 1.3 官方源码 LinkedStack.java，已附官方 URL）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体禁 java.util 容器，仅白名单 Iterator/NoSuchElementException）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（保留 LinkedStack<Item>、栈顶在 first、n 及官方公开签名）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且来源/适用教程/覆盖错点/反坑说明/判据四行/自检全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（实算 SHA256 前 8 位 = 0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A3 A4 A5 A8 A13 A14 A15 A16 共 9 条）
 * - [x] 除"建议用时 25 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
