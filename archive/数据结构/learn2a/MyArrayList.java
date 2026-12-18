// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
/*
 * 题目：块 2A §2.1 动态顺序表 MyArrayList<Item>
 *
 * 硬约束：
 * 1. 严禁引入 java.util 容器类（仅保留已写好的 Iterator、NoSuchElementException）。
 * 2. 不要改动类名、字段名（a、n）以及已有公开方法的签名。
 * 3. 核心不变式：0..n-1 存有效元素，n..a.length-1 全为 null；初始容量与缩容下限均为 4。
 *
 * 分步完成顺序（每写完一步即可运行 main，看对应 [PASS]）：
 * - 第 1 步：MyArrayList()、size()、isEmpty()、resize(int max)
 * - 第 2 步：get(int index)、set(int index, Item item)
 * - 第 3 步：add(Item item)、add(int index, Item item)、remove(int index)
 * - 第 4 步：MyArrayList(MyArrayList<Item> other)、iterator()
 *
 * 建议用时：45 分钟（分块做，到点就停）。
 */

import javax.swing.text.html.HTMLDocument;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyArrayList<Item> implements Iterable<Item> {
    private Item[] a;
    private int n;
    private final int INIT_CAPACITY = 4;
    // ==================== 第 1 步：打地基 ====================

    @SuppressWarnings("unchecked")
    public MyArrayList() {
        n = 0;
        a = (Item[]) new Object[INIT_CAPACITY];
    }

    public int size() {
        return n;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    @SuppressWarnings("unchecked")
    private void resize(int max) {
        Item[] temp;
        temp = (Item[]) new Object[max];
        for (int i = 0; i < n; i++) {
            temp[i] = a[i];
        }
        a = temp;//Java 里的 = 永远是从右往左塞
    }

    // ==================== 第 2 步：按位置读写 ====================

    /**
     *
     * @param index
     * @return 查找值
     * 下标小于0或者大于index：throw new IndexOutOfBoundsException();
     */
    public Item get(int index) {
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException();
        }
        return a[index];
    }

    /**
     *
     * @param index
     * @param item
     * @return 旧Item
     * 下标小于0或者大于index：throw new IndexOutOfBoundsException();
     */
    public Item set(int index, Item item) {
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException();
        }
        Item oldItem = a[index];
        a[index] = item;
        return oldItem;
    }

    // ==================== 第 3 步：核心增删搬移 ====================

    public void add(Item item) {
        add(n, item);
    }

    public void add(int index, Item item) {
        if (index < 0 || index > n) {
            throw new IndexOutOfBoundsException();
        }
        if (a.length == n) {
            resize(a.length * 2);
        }
        for (int i = n - 1; i >= index; i--) {
            a[i + 1] = a[i];
        }
        a[index] = item;
        n++;
        // TODO 第 3 步：
        // 1. 校验 0 <= index <= n（越界抛 IndexOutOfBoundsException）
        // 2. 满则倍增扩容
        // 3. 从右往左搬移（i 从 n 到 index + 1）
        // 4. 写入 item 并更新 n
    }

    public Item remove(int index) {
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException();
        }
        Item oldItem = a[index];
        for (int i = index; i < n - 1; i++) {
            a[i] = a[i + 1];
        }
        a[--n] = null;
        if (n == a.length / 4 && a.length > 4 && n > 0) {
            resize(a.length / 2);

        }
        // TODO 第 3 步：
        // 1. 校验 0 <= index < n（越界抛 IndexOutOfBoundsException）
        // 2. 暂存旧值
        // 3. 从左往右搬移（i 从 index 到 n - 2）
        // 4. 末尾置 null 并更新 n（防 loitering）
        // 5. 元素降到容量 1/4 且缩半后 >= 4 时缩容
        // 6. 返回旧值
        return oldItem;
    }

    // ==================== 第 4 步：拷贝与遍历 ====================

    @SuppressWarnings("unchecked")
    public MyArrayList(MyArrayList<Item> other) {
        if (other == null) {
            throw new IllegalArgumentException();
        }
        Item[] copy;
        copy = (Item[]) new Object[other.a.length];
        this.a = copy;
        for (int i = 0; i < other.n; i++) {
            this.a[i] = other.a[i];
        }
        this.n = other.n;
        // TODO 第 4 步：深拷贝 other（新建独立数组，拷出 0..other.n-1，并复制 n；other 为 null 时抛 IllegalArgumentException）
    }

    @Override
    public Iterator<Item> iterator() {

        Iterator<Item> it;
        it = new Iterator<Item>() {
            int index = 0;

            @Override
            public boolean hasNext() {
                if (index < n) {
                    return true;
                } else {
                    return false;
                }
            }

            @Override
            public Item next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int indexTo = index;
                index++;
                return a[indexTo];
            }
        };
        // TODO 第 4 步：返回从 0 到 n-1 顺序遍历的迭代器（耗尽后再调 next() 抛 NoSuchElementException）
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

    private static void checkOOB(String name, Runnable action) {
        try {
            action.run();
            failCount++;
            System.out.println("[FAIL] " + name + "（未抛 IndexOutOfBoundsException）");
        } catch (IndexOutOfBoundsException e) {
            passCount++;
            System.out.println("[PASS] " + name);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] " + name + "（抛了错误异常：" + t.getClass().getSimpleName() + "）");
        }
    }

    private static int capacityOf(MyArrayList<?> list) {
        Object[] raw = list.a;
        return raw == null ? -1 : raw.length;
    }

    private static Object rawAt(MyArrayList<?> list, int idx) {
        Object[] raw = list.a;
        return raw[idx];
    }

    private static <T> void seedSlot(MyArrayList<T> list, int idx, T val) {
        Object[] raw = list.a;
        raw[idx] = val;
    }

    private static boolean sameBackingArray(MyArrayList<?> x, MyArrayList<?> y) {
        Object[] rx = x.a;
        Object[] ry = y.a;
        return rx == ry;
    }

    private static boolean noLoitering(MyArrayList<?> list) {
        Object[] raw = list.a;
        if (raw == null || list.n < 0 || list.n > raw.length) return false;
        for (int i = list.n; i < raw.length; i++) {
            if (raw[i] != null) return false;
        }
        return true;
    }

    private static String dump(MyArrayList<?> list) {
        Object[] raw = list.a;
        if (raw == null || list.n < 0 || list.n > raw.length) return "<invalid>";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.n; i++) {
            if (i > 0) sb.append(", ");
            sb.append(raw[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("=== 第 1 步测试：构造器 / size / isEmpty / resize ===");
        try {
            MyArrayList<Integer> s1 = new MyArrayList<>();
            check("S1-1 初始数组非空且容量为 4", capacityOf(s1) == 4);
            check("S1-2 初始 size()==0 且 isEmpty()==true", s1.size() == 0 && s1.isEmpty());
            if (capacityOf(s1) >= 1) {
                seedSlot(s1, 0, 42);
                s1.n = 1;
                s1.resize(8);
                check("S1-3 resize(8) 后容量为 8 且保留已有元素 42",
                        capacityOf(s1) == 8 && Integer.valueOf(42).equals(rawAt(s1, 0)) && s1.size() == 1);
            } else {
                check("S1-3 resize(8) 后容量为 8 且保留已有元素 42", false);
            }
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 1 步运行异常：" + t);
        }

        System.out.println("\n=== 第 2 步测试：get / set 与越界守卫 ===");
        try {
            MyArrayList<String> s2 = new MyArrayList<>();
            if (capacityOf(s2) >= 2) {
                checkOOB("S2-1 空表 get(0) 越界", () -> s2.get(0));
                seedSlot(s2, 0, "A");
                seedSlot(s2, 1, "B");
                s2.n = 2;
                check("S2-2 get(0) 与 get(1) 正确", "A".equals(s2.get(0)) && "B".equals(s2.get(1)));
                String old = s2.set(1, "BB");
                check("S2-3 set(1, \"BB\") 返回旧值 \"B\" 且更新为 \"BB\"", "B".equals(old) && "BB".equals(s2.get(1)));
                checkOOB("S2-4 get(-1) 越界", () -> s2.get(-1));
                checkOOB("S2-5 get(n) 越界（区分容量与 n）", () -> s2.get(2));
                checkOOB("S2-6 set(-1, \"X\") 越界", () -> s2.set(-1, "X"));
                checkOOB("S2-7 set(n, \"X\") 越界", () -> s2.set(2, "X"));
            } else {
                check("S2 前置：请先完成第 1 步构造器", false);
            }
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 2 步运行异常：" + t);
        }

        System.out.println("\n=== 第 3 步测试：add / remove / 扩缩容 / 防 loitering / 删空复用 ===");
        try {
            MyArrayList<Integer> list = new MyArrayList<>();
            list.add(10);
            list.add(20);
            list.add(30);
            list.add(1, 15);
            check("S3-1 尾插 10,20,30 再下标 1 插 15 -> [10, 15, 20, 30]",
                    "[10, 15, 20, 30]".equals(dump(list)) && list.size() == 4);

            list.add(0, 5);
            list.add(list.size(), 40);
            check("S3-2 头部插 5 + 末尾插 40（含扩容到 8）-> [5, 10, 15, 20, 30, 40]",
                    "[5, 10, 15, 20, 30, 40]".equals(dump(list)) && list.size() == 6 && capacityOf(list) == 8);

            Integer removed = list.remove(2);
            check("S3-3 删下标 2 返回 15，表为 [5, 10, 20, 30, 40]",
                    Integer.valueOf(15).equals(removed) && "[5, 10, 20, 30, 40]".equals(dump(list)) && list.size() == 5);
            check("S3-4 删除后 n..a.length-1 全为 null（防 loitering）", noLoitering(list));

            checkOOB("S3-5 add(-1, 1) 越界", () -> list.add(-1, 1));
            checkOOB("S3-6 add(n + 1, 1) 越界", () -> list.add(list.size() + 1, 1));
            checkOOB("S3-7 remove(-1) 越界", () -> list.remove(-1));
            checkOOB("S3-8 remove(n) 越界", () -> list.remove(list.size()));

            // 连续删除触发缩容（容量 8 -> 4）并删空，验证缩容下限 4 与防 loitering
            list.remove(0); // 4
            list.remove(0); // 3
            list.remove(0); // 2 -> 触发缩容 8 -> 4
            check("S3-9 删至 n=2 触发缩容到 4 且数据为 [30, 40]",
                    capacityOf(list) == 4 && "[30, 40]".equals(dump(list)) && noLoitering(list));
            list.remove(1); // 1 -> 不得缩成 2
            check("S3-10 删至 n=1 保持缩容下限 4（不缩成 2）",
                    capacityOf(list) == 4 && "[30]".equals(dump(list)) && noLoitering(list));
            list.remove(0); // 0
            check("S3-11 删空后 size()==0、isEmpty()==true、全槽 null",
                    list.size() == 0 && list.isEmpty() && noLoitering(list));

            // 删空后继续复用
            list.add(77);
            list.add(0, 66);
            check("S3-12 删空后再插 77 与头插 66 -> [66, 77]",
                    "[66, 77]".equals(dump(list)) && list.size() == 2 && noLoitering(list));

            // 第二组不同数据类型验证（字符串中间插删）
            MyArrayList<String> words = new MyArrayList<>();
            words.add("alpha");
            words.add("gamma");
            words.add(1, "beta");
            String mid = words.remove(1);
            check("S3-13 第二组字符串插删正确",
                    "beta".equals(mid) && "[alpha, gamma]".equals(dump(words)) && noLoitering(words));
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 3 步运行异常：" + t);
        }

        System.out.println("\n=== 第 4 步测试：拷贝构造器 / iterator ===");
        try {
            MyArrayList<Integer> src = new MyArrayList<>();
            src.add(5);
            src.add(10);
            src.add(20);
            src.add(30);
            src.add(40);
            MyArrayList<Integer> copy = new MyArrayList<>(src);
            check("S4-1 拷贝副本内容一致且底层数组独立",
                    "[5, 10, 20, 30, 40]".equals(dump(copy)) && copy.size() == 5 && !sameBackingArray(copy, src));
            copy.set(0, 999);
            copy.add(500);
            check("S4-2 修改副本后原表不受影响",
                    "[5, 10, 20, 30, 40]".equals(dump(src)) && src.size() == 5 && Integer.valueOf(5).equals(src.get(0)));

            MyArrayList<Integer> empty = new MyArrayList<>();
            MyArrayList<Integer> emptyCopy = new MyArrayList<>(empty);
            emptyCopy.add(1);
            check("S4-3 拷贝空表后再改副本，原空表仍为空",
                    empty.isEmpty() && empty.size() == 0 && emptyCopy.size() == 1);

            StringBuilder iterOut = new StringBuilder();
            for (Integer x : src) {
                if (iterOut.length() > 0) iterOut.append(",");
                iterOut.append(x);
            }
            check("S4-4 for-each 只遍历 0..n-1 得到 5,10,20,30,40",
                    "5,10,20,30,40".equals(iterOut.toString()));

            Iterator<Integer> it = empty.iterator();
            boolean threwNse = false;
            try {
                if (it != null) it.next();
            } catch (NoSuchElementException e) {
                threwNse = true;
            }
            check("S4-5 空表 iterator().next() 抛 NoSuchElementException", it != null && threwNse);
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 第 4 步运行异常：" + t);
        }

        System.out.println("\n=== 总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 口头 / 短答（代码全过后再答） ====================
 * 1. 为什么按索引 get(index) 是 O(1)，而在中间 add(index, x) / remove(index) 是 O(n)？
 * 2. remove 后为什么必须写 a[--n] = null？拷贝构造器为什么不能直接写 this.a = other.a？
 *
 * ==================== 以下为出题溯源与自检（学员可忽略） ====================
 * 骨架来源：自编题（无官方题号）；动态数组扩缩容与泛型数组机制对齐 algs4 1.3
 *   （https://algs4.cs.princeton.edu/13stacks/ResizingArrayStack.java.html ），
 *   按索引插删搬移与拷贝构造对齐严蔚敏《数据结构（C 语言版）》第 2 章顺序表模型，
 *   验收用例以本教程 §3 判据 1 为准。
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md §2.1（判据 1）
 * 本套覆盖错点：
 *   - A1（守卫在取值之后 / 条件顺序写反）→ 判据 S2-1/S2-4/S2-5/S3-5..S3-8（越界守卫先于读写搬移）
 *   - A3（状态接住不用 / 忘更新 n 或 a）→ 判据 S1-3、S3-1..S3-3、S3-11（size 与内部数组同步）
 *   - A4（语句顺序倒）→ 判据 S3-2（先扩容再右移）、S3-3/S3-4（先存旧值、左移、置 null、再缩容）
 *   - A5（= 左边不是变量）→ 判据 S3-1..S3-4（数组位置赋值 a[i] = a[i-1]、a[i] = a[i+1]、a[--n] = null）
 *   - A6（a.length 容量 vs n 个数混淆）→ 判据 S2-5、S3-8、S3-9、S4-4
 *   - A13（成员变量作用域与跨对象独立性）→ 判据 S4-1..S4-3
 * 反坑说明（这条跟你以前的坑相反 · 对应 A5）：
 *   在顺序表搬移和置空里，`a[i] = a[i - 1]`、`a[i] = a[i + 1]`、`a[--n] = null` 的 `=` 左边是数组槽位而不是普通变量名，
 *   这里必须这样写才能把元素真正搬进目标格子或清空旧引用。
 *
 * 判据四行：
 * - 正常路径考什么：按索引 get/set、右移插入 add(i, x)、左移删除 remove(i) + 末尾置 null、倍增扩容与 1/4 缩容（下限 4）、独立数组深拷贝构造器与 0..n-1 顺序迭代器。
 * - 边界考什么：空表 get(0)；index == -1 / index == n / index == n + 1 越界；满容时头插触发扩容；尾插 index == n；删至 n == a.length/4 触发缩容与下限 4 拦截；拷贝空表。
 * - 对象还能不能接着用：删除与缩容至空后，n..a.length-1 全为 null 且可继续尾插/头插；拷贝后修改副本，原表内容与 size 完全不变。
 * - 不考什么：不考双向链表哨兵（§2.2）、不考链表双指针（§2.3）、不使用 java.util 容器类、不考 fail-fast 并发修改检测。
 *
 * 出题自检（出题规矩 v5 §6）：
 * - [x] 来源标清了吗？（已标自编题 + algs4 URL + 教程 §2.1 对照，无未核付费书必做题）
 * - [x] 是否严格遵守本块 Tier 定位？（Tier 1 本体禁 java.util 容器，仅白名单 Iterator/NoSuchElementException）
 * - [x] 只改了小形式/参数，未动第 2 节不可变项？（保留 MyArrayList 类名、a/n 字段及全部核心方法）
 * - [x] 判据四行都填齐且没有超纲、没有同骨架连出第二道？（四行齐全，无超纲）
 * - [x] 题头是否只保留了「首行校验码标记 + 精简题干」，且元信息全部放在文件末尾？（已遵守）
 * - [x] 首行标记里的校验码是否等于本文件当前校验码？（实算 SHA256 前 8 位 = 0F08C7F0）
 * - [x] 本套是否覆盖了 >=2 条台账错点并写明映射？（覆盖 A1 A3 A4 A5 A6 A13 共 6 条）
 * - [x] 除"建议用时 45 分钟，到点就停"外，题目里是否不含其他日历/排期？（已确认）
 */
