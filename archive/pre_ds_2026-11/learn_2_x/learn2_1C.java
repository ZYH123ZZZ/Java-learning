// 题 2.1C —— 能换东西的盒子（约 10 分钟）
// Y2 的盒子只能读。这题多一个 set()，把盒子里的东西换掉。
// 注意 set 的返回值是 void —— 换东西不需要还给你什么。
//
// 你要写的（在 class Holder 里）：
//   1. private E v;
//   2. 构造方法 Holder(E v)
//   3. E get()
//   4. void set(E v)
//
// 硬规则：类里只许出现 E，不许出现 String 或 Integer。
public class learn2_1C {

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        Holder<String> h = new Holder<>("A");
        System.out.println("换之前： " + h.get());
        h.set("B");
        System.out.println("换之后： " + h.get());

        Holder<Integer> n = new Holder<>(1);
        n.set(9);
        System.out.println("换之后的数字： " + n.get());

        System.out.println("期望：       A / B / 9");
    }
}

class Holder<E> {
    private E v;

    Holder(E v) {
        this.v = v;
    }

    E get() {
        return v;
    }

    void set(E a) {
        v = a;
    }
    // 你写在这里
}
