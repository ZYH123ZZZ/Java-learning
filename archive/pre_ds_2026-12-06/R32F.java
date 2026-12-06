// 复查卷 R32F（2026-12-03，第 1 次复查）· 泛型类
// 覆盖：#32 泛型类
//
// 闭卷。不许翻 规划\知识文件\数据结构前_大白话版_2026-11-23.md 的 2.1 节。40 分钟。
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C
//
// 一个文件里可以写多个类，只有 public 那个要和文件名一致，叫 R32F。

// ===== 1. Box<E> =====
class Box<E> {
    E v;

    Box(E v) {
        this.v = v;
    }

    E get() {
        return v;
    }

    void set(E v) {
        this.v = v;
    }
    // TODO 字段 v、构造方法、E get()、void set(E v)
}

// ===== 2. Pair<A,B> =====
class Pair<A, B> {
    A a;
    B b;

    Pair(A a, B b) {
        this.a = a;
        this.b = b;
    }

    A getA() {
        return a;
    }

    B getB() {
        return b;
    }

    Pair<B,A>  swap() {
        A a1 = this.a;
        B b1 = this.b;
        return new Pair(b1, a1);
    }
    // TODO 字段 a、b，A getA()、B getB()
    // TODO Pair<B,A> swap()：返回一个新的 Pair，把 a、b 换位
}

// ===== 3. Holder<E> =====
class Holder<E> {
    E v;
    int setCount = 0;//因为这样一次都没改过 改正一次就是1

    Holder(E v) {
        this.v = v;
    }

    E get() {
        return v;
    }

    void set(E v) {
        this.v = v;
        setCount++;
    }


    // TODO 字段 v、int setCount、构造方法、E get()、void set(E v)（set 里 setCount++）
    // 构造的时候 setCount 是多少，你自己定 —— 在旁边写一行注释说明为什么
}

public class R32F {

    public static void main(String[] args) {
        // 1) Box<String> s = new Box<>("hi");   Box<Integer> n = new Box<>(7);
        //    两个各打印一次 get()。同一个 Box 类，一个字都不用改。
        Box<String> s = new Box<>("hi");
        Box<Integer> n = new Box<>(7);
        System.out.println(s.get());
        System.out.println(n.get());
        // 2) Pair<String,Integer> p = new Pair<>("张三", 90);
        //    Pair<Integer,String> q = p.swap();
        //    打印 q.getA() 和 q.getB()，期望 90 和 张三。
        Pair<String,Integer> p = new Pair<>("张三", 90);
        Pair<Integer,String> q = p.swap();
        System.out.println(q.getA());
        System.out.println(q.getB());

        // 3) Holder set 两次以后打印 setCount。
        Holder<Integer> h = new Holder<>(123);
        System.out.println(h.v);
        h.set(234);
        System.out.println(h.v);
        h.set(345);
        System.out.println(h.v);
        System.out.println(h.setCount);
        // ===== 4. 判断编译过不过 =====
        // 每行写「过」或「不过」，不过的再写一句为什么。答案写在下面：
        //   1. Box<int> b = new Box<>(5);不 因为int不是类
        //   2. class K<E> { E make() { return new E(); } }过
        //   3. class K<E> { static E get() { return null; } }过
        //   4. class K<E> { E[] arr = new E[10]; }过
        //   5. Box<String> b = new Box<>(7);不过 7不是String
        //
        //
    }
}
