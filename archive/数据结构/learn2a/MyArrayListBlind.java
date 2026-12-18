// 【块 2A §2.1 盲写验收｜沿用原题 MyArrayList.java（出题规矩 v5 校验码：0F08C7F0）】
/*
 * 题目：块 2A §2.1 盲写验收 MyArrayListBlind<Item>（无步骤提示）
 *
 * 要求：不看 MyArrayList.java，独立完成以下全部方法：
 *   - 无参构造器 MyArrayListBlind()（初始容量 4）、size()、isEmpty()、private resize(int max)
 *   - get(int index)、set(int index, Item item)（越界抛 IndexOutOfBoundsException）
 *   - add(Item item)、add(int index, Item item)、remove(int index)
 *     （满容倍增；删后置 null 防游离；降到 1/4 且缩半后 >= 4 时减半；越界抛 IndexOutOfBoundsException）
 *   - 拷贝构造器 MyArrayListBlind(MyArrayListBlind<Item> other)（独立数组深拷贝；other 为 null 抛 IllegalArgumentException）
 *   - iterator()（0..n-1 正序遍历；耗尽后调 next() 抛 NoSuchElementException）
 *
 * 硬约束：
 * 1. 严禁引入 java.util 容器类（仅允许保留 Iterator、NoSuchElementException）。
 * 2. 不要改动类名、字段名（a、n）、已有方法签名及 main 脚手架。
 *
 * 建议用时：20 分钟（到点就停；卡在哪一行直接在旁边写注释标出来）。
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class MyArrayListBlind<Item> implements Iterable<Item> {
    private static final int INIT_CAPACITY = 4;
    private Item[] a;
    private int n;

    @SuppressWarnings("unchecked")
    public MyArrayListBlind() {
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
        Item[] aNew;
        aNew = (Item[]) new Object[max];
        for (int i = 0; i < n; i++) {
            aNew[i] = a[i];
        }
        a = aNew;
    }

    public Item get(int index) {
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException();
        }
        return a[index];
    }

    public Item set(int index, Item item) {
        if (index < 0 || index >= n) {
            throw new IndexOutOfBoundsException();
        }
        Item oldItem = a[index];
        a[index] = item;
        return oldItem;
    }

    public void add(Item item) {
        add(n,item);
    }

    public void add(int index, Item item) {
        if (index < 0 || index > n) {
            throw new IndexOutOfBoundsException();
        }
        if (n == a.length) {//ERROR empty
            resize(a.length * 2);//
        }//
        for (int i = n - 1; i >= index; i--) {
            a[i + 1] = a[i];//ERROR reverse
        }
        a[index] = item;
        n++;//ERROR empty
    }

    public Item remove(int index) {
        if (isEmpty() || index < 0 || index >= n) {//ERROR empty
            throw new IndexOutOfBoundsException();//
        }//
        Item oldItem = a[index];
        for (int i = index; i < n - 1; i++) {
            a[i] = a[i + 1];
        }
        a[n - 1] = null;
        n--;//ERROR empty
        // 删除和判断缩容的顺序错误
        if (a.length / 4 == n && n > 0 && a.length > 4) {//ERROR empty ERROR (n > INIT_CAPACITY)没有分清a.length和n的区别
            resize(a.length / 2);//
        }//
        return oldItem;
    }

    @SuppressWarnings("unchecked")
    public MyArrayListBlind(MyArrayListBlind<Item> other) {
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
    }

    @Override
    public Iterator<Item> iterator() {
        Iterator<Item> it;
        it = new Iterator<Item>() {
            int index = 0;

            @Override
            public boolean hasNext() {
                if (index < n) {//这里不知道为啥是index而不是index+1//如果index=n-1不应该后面没有了吗
                    //因为你把 index 当成了“刚刚已经拿过的那一格”；其实它代表的是“下一格准备要拿的（还没拿！）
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
                return a[indexTo];//这里忘记让index++
            }
        };
        return it;
    }

    // ==================== 以下为盲写自测脚手架（不要改动） ====================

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

    private static int capacityOf(MyArrayListBlind<?> list) {
        Object[] raw = list.a;
        return raw == null ? -1 : raw.length;
    }

    private static boolean sameBackingArray(MyArrayListBlind<?> x, MyArrayListBlind<?> y) {
        Object[] rx = x.a;
        Object[] ry = y.a;
        return rx == ry;
    }

    private static boolean noLoitering(MyArrayListBlind<?> list) {
        Object[] raw = list.a;
        if (raw == null || list.n < 0 || list.n > raw.length) return false;
        for (int i = list.n; i < raw.length; i++) {
            if (raw[i] != null) return false;
        }
        return true;
    }

    private static String dump(MyArrayListBlind<?> list) {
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
        System.out.println("=== 盲写验收：MyArrayListBlind ===");
        try {
            // 1. 初始化与空表边界
            MyArrayListBlind<Integer> list = new MyArrayListBlind<>();
            check("B1 初始容量 4、size==0、isEmpty==true",
                    capacityOf(list) == 4 && list.size() == 0 && list.isEmpty());
            checkException("B2 空表 get(0) 抛 IndexOutOfBoundsException",
                    IndexOutOfBoundsException.class, () -> list.get(0));
            checkException("B3 空表 remove(0) 抛 IndexOutOfBoundsException",
                    IndexOutOfBoundsException.class, () -> list.remove(0));

            // 2. 尾插、中间插、头插、满容扩容与 get/set
            list.add(100);
            list.add(300);
            list.add(1, 200);
            list.add(0, 50);
            list.add(list.size(), 400); // 触发 4 -> 8 扩容
            check("B4 混合插入并扩容到 8 -> [50, 100, 200, 300, 400]",
                    "[50, 100, 200, 300, 400]".equals(dump(list)) && list.size() == 5 && capacityOf(list) == 8);

            Integer oldVal = list.set(2, 250);
            check("B5 get/set 读写正确",
                    Integer.valueOf(200).equals(oldVal) && Integer.valueOf(250).equals(list.get(2)));
            checkException("B6 add(-1, 1) 越界", IndexOutOfBoundsException.class, () -> list.add(-1, 1));
            checkException("B7 add(n+1, 1) 越界", IndexOutOfBoundsException.class, () -> list.add(list.size() + 1, 1));
            checkException("B8 set(n, 1) 越界", IndexOutOfBoundsException.class, () -> list.set(list.size(), 1));

            // 3. 中间删、防游离、缩容与下限 4、删空复用
            Integer r1 = list.remove(1); // 删 100 -> [50, 250, 300, 400], n=4
            check("B9 remove(1) 返回 100 且末尾置 null",
                    Integer.valueOf(100).equals(r1) && "[50, 250, 300, 400]".equals(dump(list)) && noLoitering(list));

            list.remove(0); // n=3
            list.remove(0); // n=2 -> 触发缩容 8 -> 4
            check("B10 删至 n=2 缩容到 4 -> [300, 400]",
                    capacityOf(list) == 4 && "[300, 400]".equals(dump(list)) && noLoitering(list));

            list.remove(1); // n=1 -> 保持下限 4
            check("B11 删至 n=1 保持缩容下限 4 -> [300]",
                    capacityOf(list) == 4 && "[300]".equals(dump(list)) && noLoitering(list));

            list.remove(0); // n=0
            list.add(7);
            list.add(0, 3);
            check("B12 删空后再复用 -> [3, 7]",
                    "[3, 7]".equals(dump(list)) && list.size() == 2 && noLoitering(list));

            // 4. 拷贝构造器（含 null 守卫与独立性）
            checkException("B13 拷贝 null 抛 IllegalArgumentException",
                    IllegalArgumentException.class, () -> new MyArrayListBlind<>(null));

            MyArrayListBlind<String> src = new MyArrayListBlind<>();
            src.add("red");
            src.add("green");
            src.add("blue");
            MyArrayListBlind<String> copy = new MyArrayListBlind<>(src);
            copy.set(0, "black");
            copy.add("white");
            check("B14 拷贝副本独立，改副本不影响原表",
                    !sameBackingArray(src, copy) && "[red, green, blue]".equals(dump(src)) && src.size() == 3
                            && "[black, green, blue, white]".equals(dump(copy)));

            MyArrayListBlind<String> empty = new MyArrayListBlind<>();
            MyArrayListBlind<String> emptyCopy = new MyArrayListBlind<>(empty);
            emptyCopy.add("ok");
            check("B15 拷贝空表并追加，原空表不受影响",
                    empty.isEmpty() && empty.size() == 0 && "[ok]".equals(dump(emptyCopy)));

            // 5. 正序迭代器与耗尽异常
            StringBuilder sb = new StringBuilder();
            for (String s : src) {
                if (sb.length() > 0) sb.append("-");
                sb.append(s);
            }
            check("B16 for-each 正序遍历 0..n-1 得到 red-green-blue",
                    "red-green-blue".equals(sb.toString()));

            Iterator<String> it = empty.iterator();
            checkException("B17 空表 iterator().next() 抛 NoSuchElementException",
                    NoSuchElementException.class, () -> {
                        if (it == null) throw new NullPointerException("iterator() 返回了 null");
                        it.next();
                    });
        } catch (Throwable t) {
            failCount++;
            System.out.println("[FAIL] 运行中途异常：" + t);
        }

        System.out.println("\n=== 盲写总结：PASS=" + passCount + ", FAIL=" + failCount + " ===");
    }
}

/*
 * ==================== 盲写溯源与自检（学员可忽略） ====================
 * 适用教程：E:\dsh\java\数据结构\教程Correct\块2A_顺序表哨兵双链表与链表指针.md §2.1（判据 1 盲写复核）
 * 覆盖范围：与 MyArrayList.java 一致（初始化/扩缩容/越界守卫/搬移/防 loitering/独立拷贝构造 + null 守卫/正序迭代器）。
 * 原件保护：原 C:\Users\Administrator\Desktop\test\src\MyArrayList.java 一字未动。
 */
