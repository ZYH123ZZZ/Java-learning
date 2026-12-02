// 题 2.1E —— 传进去的盒子，改了外面看得见吗（约 8 分钟）
// D 你丢的那格就在这：两个名字指着同一个盒子时，改一个另一个也变。
// 这题不让你猜，让你自己写个方法，跑出来自己看。
//
// 你要写的：static void addOne(Bucket<Integer> box) —— 把盒子里的数加 1
public class learn2_1E {

    public static void main(String[] args) {
        Bucket<Integer> h = new Bucket<>(1);
        System.out.println("调用前： " + h.get());
        addOne(h);
        System.out.println("调用后： " + h.get());

        Bucket<Integer> k = new Bucket<>(1);
        Bucket<Integer> copy = new Bucket<>(k.get());
        addOne(copy);
        System.out.println("k 没进过方法： " + k.get());

        System.out.println("期望： 1 / 2 / 1");

        // 三问③：addOne 跑完返回以后，原来的 h 还能不能接着用？为什么？
        // 我的答案：能 因为addOne只是改了值
    }

    static void addOne(Bucket<Integer> box) {
        box.set(box.get() + 1);
        // 你写
    }
}

// ===== 下面不用改 =====
class Bucket<E> {
    private E v;

    Bucket(E v) {
        this.v = v;
    }

    E get() {
        return v;
    }

    void set(E v) {
        this.v = v;
    }
}
