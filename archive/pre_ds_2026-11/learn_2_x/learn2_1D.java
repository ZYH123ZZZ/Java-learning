// 题 2.1D —— 读代码猜答案（不用写代码，约 3 分钟）
// 这题一行都不用你写。只考一件事：你能不能看出两个变量指的是不是同一个盒子。
// 做法：先把三个预测写在注释里（填数字或 true/false），再跑，再对答案。
public class learn2_1D {

    public static void main(String[] args) {
        Slot<Integer> a = new Slot<>(1);
        Slot<Integer> b = a;          // 这一行没有 new
        b.set(9);

        // 预测1：a.get() 打印几？   我猜：9
        System.out.println("第一问实际： " + a.get());

        // 预测2：a == b 是？       我猜：true
        System.out.println("第二问实际： " + (a == b));

        // 预测3：b == c 是？       我猜：false
        Slot<Integer> c = new Slot<>(1);
        System.out.println("第三问实际： " + (b == c));
    }
}

// ===== 下面不用改，也不用你写 =====
class Slot<E> {
    private E v;

    Slot(E v) {
        this.v = v;
    }

    E get() {
        return v;
    }

    void set(E v) {
        this.v = v;
    }
}
