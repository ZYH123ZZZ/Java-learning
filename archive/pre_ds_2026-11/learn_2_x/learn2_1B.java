// 题 2.1B —— 两个洞的盒子（约 10 分钟）
// Y2 的 Box<E> 只有一个洞。这题要两个洞：Pair<A, B>，一个装名字、一个装值。
// 这就是 HashMap<String, Integer> 里面的那套东西，只是你自己写一遍。
//
// 你要写的（在 class Pair 里）：
//   1. 两个 private 字段，一个 A 类型，一个 B 类型
//   2. 构造方法 Pair(A 第一个, B 第二个)
//   3. 两个方法：A first()  和  B second()
//
// 硬规则：类里只许出现 A 和 B，不许出现 String 或 Integer。
public class learn2_1B {

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("age", 18);
        System.out.println("你写出来的： " + p.first() + " = " + p.second());
        System.out.println("期望：       age = 18");

        Pair<Integer, String> q = new Pair<>(95, "score");
        System.out.println("你写出来的： " + q.second() + " = " + q.first());
        System.out.println("期望：       score = 95");
    }
}

class Pair<A, B> {
    private A a;
    private B b;

    public Pair(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public A first() {
        return a;
    }

    public B second() {
        return b;
    }
    // 你写在这里
}
