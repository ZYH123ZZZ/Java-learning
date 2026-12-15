// 【出题规矩 v2｜已读 E:\dsh\java\数据结构\教程\出题规矩.md 全文｜校验码：1DF1D6C6】
//
// ============================================================================
// 块 1 · 第 1 套 · 题 1：手写泛型动态数组栈 ResizingArrayStack<Item>
// ============================================================================
// 骨架来源：algs4 1.3 官方 ResizingArrayStack.java 【在线核到原文】
//           https://algs4.cs.princeton.edu/13stacks/ResizingArrayStack.java.html
// 适用教程：E:\dsh\java\数据结构\教程\块1_复杂度与动态数组栈.md
// 本套覆盖错点（错点台账）：A1(守卫顺序) A3(状态接住不用) A4(语句顺序)
//   A5('='左边是位置) A6(a.length vs size()) A7(整数除法 a.length/4)
//   A13(a/n 字段作用域) A14(NoSuchElementException unchecked 不写 throws)
//
// 【跟你以前的坑相反（A5）】
//   数据结构里 '=' 左边经常是位置（如 a[n++] = item、a[n - 1] = null），
//   这在数组/链表里完全合法且必须会写；「左边只能是变量名」的老规矩这里不适用。
//
// 【不可变要求】
//   1. 类名 ResizingArrayStack<Item>，无参构造器，INIT_CAPACITY = 8
//   2. 五个公开方法：push / pop / peek / isEmpty / size（外加内部 private void resize(int capacity)）
//   3. 扩容：满时（n == a.length）容量翻倍；缩容：1/4 满时（n > 0 && n == a.length / 4）容量减半
//   4. pop 后必须把刚空出来的槽位置 null（防 loitering / 对象游离）
//   5. 空栈 pop / peek 抛 NoSuchElementException("Stack underflow")，并把行为写进 Javadoc 注释
//   6. import 白名单：只允许 java.util.NoSuchElementException（可选 java.util.Iterator），严禁任何 java.util 容器
//
// 【判据四行】
//   - 正常路径考什么：泛型数组栈的 push/pop/peek/isEmpty/size 五件套 + 翻倍扩容与 1/4 满缩容
//   - 边界考什么：空栈 pop/peek 抛异常并写进 Javadoc；容量边界 n == a.length 与 n > 0 && n == a.length / 4
//   - 对象还能不能接着用：pop 缩容到小容量甚至弹空后，同一个栈对象继续 push/pop 不能炸
//   - 不考什么：iterator() 迭代器、java.util.Stack、均摊 O(1) 的严格形式证明
// ============================================================================

import java.util.NoSuchElementException;

public class ResizingArrayStack<Item> {
    private static final int INIT_CAPACITY = 8;

    private Item[] a;          // 存元素的底层数组（注意：不能直接 new Item[...]）
    private int n;             // 栈里当前有效元素个数
    private int resizeCount;   // 仅用于 main 统计 resize 次数（不算对外 API）

    // TODO: 无参构造器 —— 用 INIT_CAPACITY 初始化底层数组 a，并把 n 设为 0
    public ResizingArrayStack() {
        n = 0;
        a = (Item[]) new Object[INIT_CAPACITY];
    }

    // TODO: 判断栈是否为空
    public boolean isEmpty() {
        return n == 0;
    }

    // TODO: 返回栈中当前元素个数
    public int size() {
        return n;
    }

    // TODO: 内部扩缩容方法 —— 新建长度为 capacity 的数组，把前 n 个元素搬过去，再把 a 指向新数组
    // 提示：在方法开头加上 resizeCount++; 方便下面 main 统计你到底搬了几次家
    private void resize(int capacity) {
        resizeCount++;
        Item[] aNew;
        aNew = (Item[]) new Object[capacity];
        for (int i = 0; i < n; i++) {
            aNew[i] = a[i];
        }
        a = aNew;
    }

    // TODO: 入栈 —— 满时先扩容翻倍，再放入 item 并更新 n
    public void push(Item item) {
        int aLengthOld = a.length;
        if (aLengthOld == n) {
            resize(a.length * 2);
            a[aLengthOld] = item;
        } else {
            a[n] = item;
        }
        n++;
    }

    /**
     * 弹出栈顶并返回栈元素 如果栈空会抛异常NoSuchElementException("Stack underflow")
     */
    public Item pop() {
        int aLengthOld = a.length;
        if (isEmpty()) {
            throw new NoSuchElementException("Stack underflow");
        }
        Item item = a[n - 1];
        a[n - 1] = null;
        n--;
        if (n == aLengthOld / 4 && n > 0) {
            resize(aLengthOld / 2);
        }
        // 你写（注意：先判空守卫 -> 取出栈顶 -> 置 null 防 loitering -> 更新 n -> 判断 1/4 缩容 -> 返回）
        return item;
    }

    /**
     * 查看栈顶的元素 如果栈空会抛异常NoSuchElementException("Stack underflow")
     */
    public Item peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack underflow");
        }
        return a[n - 1];
    }

    // 仅给 main 自测查看容量和搬运次数用（不算对外 API，不用改）
    int capacity() {
        return a == null ? 0 : a.length;
    }

    int resizeCount() {
        return resizeCount;
    }

    // ========================================================================
    // 以下是验证脚手架，你不用改；直接运行 main 看 6 个场景是否全 PASS
    // ========================================================================
    public static void main(String[] args) {
        int pass = 0;
        int total = 6;

        // 场景 1：基本 push / peek / pop / size / isEmpty 与后进先出顺序
        try {
            ResizingArrayStack<String> s = new ResizingArrayStack<>();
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
            ResizingArrayStack<String> s = new ResizingArrayStack<>();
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
            // 放一个再弹空，再弹一次仍要抛异常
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

        // 场景 3：扩容翻倍（8->16）、1/4 满缩容（16->8->4），以及缩容后继续 push/pop
        try {
            ResizingArrayStack<Integer> s = new ResizingArrayStack<>();
            for (int i = 1; i <= 8; i++) s.push(i);
            boolean capAt8 = (s.capacity() == 8 && s.size() == 8);
            s.push(9); // 第 9 个触发 8 -> 16
            boolean capAt16 = (s.capacity() == 16 && s.size() == 9);
            // 弹 5 个，剩 4 个（4 == 16/4 -> 缩成 8）
            for (int i = 0; i < 5; i++) s.pop();
            boolean shrunkTo8 = (s.size() == 4 && s.capacity() == 8);
            // 再弹 2 个，剩 2 个（2 == 8/4 -> 缩成 4）
            s.pop();
            s.pop();
            boolean shrunkTo4 = (s.size() == 2 && s.capacity() == 4);
            // 缩完继续用：再弹空，再 push 新元素
            boolean tailOk = Integer.valueOf(2).equals(s.pop()) && Integer.valueOf(1).equals(s.pop());
            s.push(999);
            boolean reuseOk = !s.isEmpty() && s.size() == 1 && Integer.valueOf(999).equals(s.pop());
            boolean ok = capAt8 && capAt16 && shrunkTo8 && shrunkTo4 && tailOk && reuseOk;
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景3: 扩容翻倍 + 1/4 缩容 + 缩容/弹空后继续可用"
                    + " (cap8=" + capAt8 + ", cap16=" + capAt16 + ", s8=" + shrunkTo8 + ", s4=" + shrunkTo4 + ", reuse=" + reuseOk + ")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景3 意外抛异常: " + e);
        }

        // 场景 4：边界交替 pop/push 一万次不横跳（初始 cap=8，push 5 个，然后 pop/push 交替 10000 次）
        try {
            ResizingArrayStack<Integer> s = new ResizingArrayStack<>();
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
            ResizingArrayStack<String> s = new ResizingArrayStack<>();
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

        // 场景 6：泛型装 Integer（超过 -128..127 缓存区间的大数）
        try {
            ResizingArrayStack<Integer> s = new ResizingArrayStack<>();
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
写完并跑通上面 6 个场景后，直接在下面填这 3 个短答（不用长篇大论，说清人话就行）：

问题 1（判据 3 / 题 1(a)）：
  pop 里如果不把刚空出来的那一格置 null，被弹出的对象为什么还占着内存？
答：因为箭头还指着 还没有真正断联系 导致GC垃圾回收不会回收这个对象 内存清不掉

问题 2（判据 1）：
  扩容时一次要搬 n 个元素，为什么平均下来每次 push 还是 O(1)？
答：因为扩容只在马上满的时候扩两倍 平均下来重新写入的次数很少 只会在2的次方上进行扩容 而且扩容后不带元素本身复制的元素次数不会超过2n

问题 3（题 1(c) · Web 第 68 项小实验，做完记得改回官方写法）：
  把 pop 里的缩容行临时改成：if (n == a.length / 4) resize(2 * n);
  先写你的预测，再跑「push 8 个 -> pop 8 个 -> 再 push 1 个」，写下实际结果和预测差在哪：
预测：因为会有0的存在 最后永远停不下来
实际：会炸

===============================================================================
出题自检（出题规矩 v2 §6）：
  [x] 骨架来源：algs4 1.3 官方 ResizingArrayStack.java（在线核到原文）
  [x] 改动项：仅中文注释 + 自测辅助方法 capacity()/resizeCount()，不可变项零改动
  [x] 四行判据齐全，无超纲，未用任何禁用 java.util 容器
  [x] 校验码 1DF1D6C6 对齐 E:\dsh\java\数据结构\教程\出题规矩.md
  [x] 覆盖台账错点 8 条（A1/A3/A4/A5/A6/A7/A13/A14，>= 2 条），A5 已在头部专门点破
===============================================================================
*/
