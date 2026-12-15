// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
//
// 块 1 · 盲写验收：泛型动态数组栈 ResizingArrayStackBlind<Item>（无步骤提示）
// 要求：从零独立实现无参构造器（初始容量 8）、isEmpty、size、push、pop、peek、private resize(int capacity)。
//       1) 满时容量翻倍；1/4 满且非空时容量减半
//       2) pop 必须断引用防对象游离；空栈 pop/peek 抛 NoSuchElementException("Stack underflow") 并写 Javadoc
// 约束：import 只允许 java.util.NoSuchElementException（可选 Iterator），严禁任何 java.util 容器；
//       resize 开头保留 resizeCount++; 供 main 统计搬家次数（原 ResizingArrayStack.java 保持不动）

import java.util.NoSuchElementException;

public class ResizingArrayStackBlind<Item> {
    private static final int INIT_CAPACITY = 8;

    private Item[] a;
    private int n;
    private int resizeCount;

    public ResizingArrayStackBlind() {//这个不知道干啥的 看原文才想起来
        n = 0;
        a = (Item[]) new Object[INIT_CAPACITY];
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    private void resize(int capacity) {
        resizeCount++;
        int aVlb = n;//第一次把扩容缩容判据写这里了 第二次不知道push扩容pop缩
//        if (aL / 4 == aVlb && aVlb > 0) {
//            Item[] aNew;
//            aNew = (Item[]) new Object[aL / 2];
//            for (int i = 0; i < aVlb; i++) {
//                aNew[i] = a[i];
//            }
//            aNew = a;
//        } else if (aL == aVlb) {
//            Item[] aNew;
//            aNew = (Item[]) new Object[aL * 2];
//            for (int i = 0; i < aVlb; i++) {
//                aNew[i] = a[i];
//            }
//            aNew = a;
//        }
        Item[] aNew;
        aNew = (Item[]) new Object[capacity];
        for (int i = 0; i < aVlb; i++) {
            aNew[i] = a[i];
        }
        a = aNew;
    }

    public void push(Item item) {
        if (a.length == n) {
            resize(a.length * 2);
        }
            a[n] = item;
        n++;
    }

    /**
     * 抽走最顶层的栈然后返回
     * @return 最顶层的栈
     * 如果栈空抛异常NoSuchElementException("Stack underflow")
     */
    public Item pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack underflow");
        }
        Item item = a[n - 1];
        a[n - 1] = null;
        n--;
        if (n == a.length / 4 && n > 0) {
            resize(a.length / 2);
        }
        return item;
    }
    /**
     * 看一眼最顶层的栈然后不动
     * @return 最顶层的栈
     * 如果栈空抛异常NoSuchElementException("Stack underflow")
     */
    public Item peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack underflow");
        }
        return a[n - 1];
    }

    // 仅给 main 自测查看容量和搬运次数用（不用改）
    int capacity() {
        return a == null ? 0 : a.length;
    }

    int resizeCount() {
        return resizeCount;
    }

    // ========================================================================
    // 验证脚手架（不用改；直接运行 main 看 6 个场景是否全 PASS）
    // ========================================================================
    public static void main(String[] args) {
        int pass = 0;
        int total = 6;

        // 场景 1：基本 push / peek / pop / size / isEmpty 与 LIFO 顺序
        try {
            ResizingArrayStackBlind<String> s = new ResizingArrayStackBlind<>();
            boolean ok = s.isEmpty() && s.size() == 0 && s.capacity() == 8;
            s.push("A");
            s.push("B");
            s.push("C");
            ok = ok && !s.isEmpty() && s.size() == 3 && "C".equals(s.peek()) && s.size() == 3;
            ok = ok && "C".equals(s.pop()) && "B".equals(s.pop()) && "A".equals(s.pop());
            ok = ok && s.isEmpty() && s.size() == 0;
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景1: 基本 push/peek/pop/size/isEmpty");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景1 意外抛异常: " + e);
        }

        // 场景 2：空栈 pop / peek 抛 NoSuchElementException("Stack underflow")（含弹空后再弹）
        try {
            ResizingArrayStackBlind<String> s = new ResizingArrayStackBlind<>();
            boolean popThrew = false;
            try {
                s.pop();
            } catch (NoSuchElementException e) {
                popThrew = "Stack underflow".equals(e.getMessage());
            }
            boolean peekThrew = false;
            try {
                s.peek();
            } catch (NoSuchElementException e) {
                peekThrew = "Stack underflow".equals(e.getMessage());
            }
            s.push("X");
            boolean poppedX = "X".equals(s.pop());
            boolean secondEmptyPopThrew = false;
            try {
                s.pop();
            } catch (NoSuchElementException e) {
                secondEmptyPopThrew = "Stack underflow".equals(e.getMessage());
            }
            boolean ok = popThrew && peekThrew && poppedX && secondEmptyPopThrew && s.isEmpty() && s.size() == 0;
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景2: 空栈 pop/peek 抛 NoSuchElementException(\"Stack underflow\")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景2 意外抛异常: " + e);
        }

        // 场景 3：扩容翻倍（8->16）、1/4 缩容（16->8->4）、弹空后再复用
        try {
            ResizingArrayStackBlind<Integer> s = new ResizingArrayStackBlind<>();
            for (int i = 1; i <= 8; i++) s.push(i);
            boolean capAt8 = (s.capacity() == 8 && s.size() == 8);
            s.push(9);
            boolean capAt16 = (s.capacity() == 16 && s.size() == 9);
            for (int i = 0; i < 5; i++) s.pop();
            boolean shrunkTo8 = (s.size() == 4 && s.capacity() == 8);
            s.pop();
            s.pop();
            boolean shrunkTo4 = (s.size() == 2 && s.capacity() == 4);
            boolean tailOk = Integer.valueOf(2).equals(s.pop()) && Integer.valueOf(1).equals(s.pop());
            s.push(999);
            boolean reuseOk = !s.isEmpty() && s.size() == 1 && Integer.valueOf(999).equals(s.pop());
            boolean ok = capAt8 && capAt16 && shrunkTo8 && shrunkTo4 && tailOk && reuseOk;
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景3: 扩容翻倍 + 1/4 缩容 + 弹空复用"
                    + " (cap8=" + capAt8 + ", cap16=" + capAt16 + ", s8=" + shrunkTo8 + ", s4=" + shrunkTo4 + ", reuse=" + reuseOk + ")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景3 意外抛异常: " + e);
        }

        // 场景 4：边界交替 pop/push 10000 次不横跳
        try {
            ResizingArrayStackBlind<Integer> s = new ResizingArrayStackBlind<>();
            for (int i = 0; i < 5; i++) s.push(i);
            int before = s.resizeCount();
            for (int i = 0; i < 10000; i++) {
                s.pop();
                s.push(i);
            }
            int diff = s.resizeCount() - before;
            boolean ok = (s.size() == 5 && diff == 0);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景4: 边界交替 10000 次不横跳 (期间 resize 次数=" + diff + ")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景4 意外抛异常: " + e);
        }

        // 场景 5：algs4 1.3.2 官方输入测试
        try {
            String input = "it was - the best - of times - - - it was - the - -";
            String expected = "was best times of the was the it (1 left on stack)";
            ResizingArrayStackBlind<String> s = new ResizingArrayStackBlind<>();
            StringBuilder out = new StringBuilder();
            for (String token : input.split(" ")) {
                if ("-".equals(token)) {
                    out.append(s.pop()).append(" ");
                } else {
                    s.push(token);
                }
            }
            out.append("(").append(s.size()).append(" left on stack)");
            boolean ok = expected.equals(out.toString());
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景5: algs4 1.3.2 官方数据"
                    + (ok ? "" : " | 实际输出=" + out));
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景5 意外抛异常: " + e);
        }

        // 场景 6：泛型装 Integer 大数（超出 -128..127 缓存）
        try {
            ResizingArrayStackBlind<Integer> s = new ResizingArrayStackBlind<>();
            s.push(1000);
            s.push(2000);
            boolean ok = Integer.valueOf(2000).equals(s.pop()) && Integer.valueOf(1000).equals(s.pop()) && s.isEmpty();
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景6: 泛型 Integer 大数进出栈");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景6 意外抛异常: " + e);
        }

        System.out.println("总计：" + pass + " / " + total + " 通过");
    }
}

/*
===============================================================================
元信息与判据（供溯源与复盘，写题时不用看）：
  骨架来源：algs4 1.3 官方 ResizingArrayStack.java 【在线核到原文】
            https://algs4.cs.princeton.edu/13stacks/ResizingArrayStack.java.html
  适用教程：E:\dsh\java\数据结构\教程Correct\块1_复杂度与动态数组栈.md
  本套覆盖错点（错点台账）：A1(守卫顺序) A3(状态更新) A4(语句顺序) A5('='左边是位置)
    A6(a.length vs size()) A7(整数除法 a.length/4) A13(a/n 字段作用域) A14(unchecked 异常签名)
  【跟你以前的坑相反（A5）】数据结构里 '=' 左边经常是数组槽位（如 a[n++] = item、a[n - 1] = null），完全合法且必须会写。

【判据四行】
  - 正常路径考什么：无提示闭卷默写泛型动态数组栈五件套 + 翻倍扩容与 1/4 满缩容
  - 边界考什么：空栈 pop/peek 抛异常并写 Javadoc；容量边界 n == a.length 与 n > 0 && n == a.length / 4
  - 对象还能不能接着用：缩容到小容量甚至弹空后，同一个栈继续 push/pop 不能炸
  - 不考什么：iterator() 迭代器、java.util.Stack、均摊 O(1) 严格证明

出题自检（出题规矩 v5 §6）：
  [x] 骨架来源：algs4 1.3 官方 ResizingArrayStack.java（在线核到原文）
  [x] Tier 定位：Tier 1 块 1，本体禁 java.util
  [x] 改动项：仅改类名 ResizingArrayStackBlind 避免覆盖同目录已有 ResizingArrayStack.java，核心 API 形状与算法零改动
  [x] 四行判据齐全，无超纲
  [x] 题头只保留首行校验码标记 + 精简题干，来源/教程/错点/反坑说明/判据四行/自检均置于文件末尾
  [x] 校验码 0F08C7F0 对齐 E:\dsh\java\数据结构\教程Correct\出题规矩.md
  [x] 覆盖台账错点 8 条（>= 2 条）
  [x] 无多余日历/排期
===============================================================================
*/
