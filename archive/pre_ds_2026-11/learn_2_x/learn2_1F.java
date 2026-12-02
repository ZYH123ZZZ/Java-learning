// 题 2.1F —— 泛型类里的"两套洞"（中档偏上，约 15 分钟）
// 2.1A~2.1E 你写的都是"类的洞"：class Box<E> 里的 E。
// 这道加一层：一个方法自己也能带洞，跟类上的洞不是一回事。
//
// 你只写一处：class Shelf 里那个 echo 方法。
// main 不用改。

public class learn2_1F {

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        Shelf<String> shelf = new Shelf<>("教材");

        System.out.println("第一问：" + shelf.get());

        System.out.println("第二问：" + shelf.echo(9));

        Shelf<Shelf<String>> nested = new Shelf<>(shelf);
        System.out.println("第三问：" + nested.get().get());
    }
}

class Shelf<E> {
    private E v;

    public Shelf(E v) {
        this.v = v;
    }

    public E get() {
        return v;
    }


    public <T> T echo(T x) {
        return x;
    }
    // ===== 你写这里 =====
    // 一个方法，把传进来的东西原样返回，不管 Shelf 自己装的是什么。
    //
    // 硬要求：
    //   1. 方法头（修饰符 返回类型 方法名 参数）完整写出来
    //   2. 方法体里只要一行 return
    //   3. 不许出现强转 (E)，也不许出现 String / Integer 这种写死的类型
    //
    // 提示：类上的 E 在这是用不了的 —— 这个方法要对"任何类型"都成立，
    //       所以它得自带一个洞，写在方法头上。

}

// 三问③：第三问里 nested.get().get() 为什么能连取两层？nested 里到底装的是什么？
// 我的答案：nested里面装着一个shelf shelf里面装着一个String
