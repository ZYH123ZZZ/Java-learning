// 题 checkR5（#5 接口方法强转调用，约 25 分钟，闭卷、不许翻文档）
//
// 练什么：一个接口类型的变量，装着实现类的对象时
//   接口里有的方法 → 直接调
//   实现类自己独有的方法 → 直接调编译不过，得先强转
//   强转错了会怎样
//
// 上面三个类（Animal / Dog / Cat）已经写好了，不许改。
//
// 硬规则（5 条）：
//   1. 只改下面两个方法，别的不许动
//   2. talk 里判断"是不是狗"只许用 instanceof，不许用 getClass()
//   3. castWrong 里必须用 try/catch 接住异常，返回异常的类名
//   4. 先填下面三行预测，再点运行
//   5. 闭卷：不许翻笔记、不许问我
//
// 题面出处（都在这几行里学过）：
//   `第四周练习.md:355-381`  多态 + instanceof + 强转 + ClassCastException
//   `第四周练习.md:916`      编译报「找不到符号: 方法 wag()」的原因
//   `第四周练习.md:937`      interface 只规定能力
//
public class checkR5 {

    interface Animal {
        String name();
        void speak();
    }

    static class Dog implements Animal {
        private final String n;
        Dog(String n) { this.n = n; }
        public String name() { return n; }
        public void speak() { System.out.println(n + " 叫"); }
        void wag() { System.out.println(n + " 摇尾巴"); }   // 只有狗有，接口里没有
    }

    static class Cat implements Animal {
        private final String n;
        Cat(String n) { this.n = n; }
        public String name() { return n; }
        public void speak() { System.out.println(n + " 叫"); }
    }

    // 你写：先让动物叫（接口里有的方法，直接调）；
    //      如果它其实是狗，再让它摇尾巴（独有方法，先判断再强转）
    static void talk(Animal a) {
        a.speak();

        if (a instanceof Dog) {
            ((Dog) a).wag();
        }
        // 你写
    }

    // 你写：如果是狗，返回 "ok"；如果不是狗，强转它、把这个异常接住，返回异常类名
    static String castWrong(Animal a) {
        if (a instanceof Dog) {
            return "ok";
        }
        try {
            Dog d = (Dog) a;
        } catch (Exception e) {
            return e.getClass().getSimpleName();//不会
        }
        // 你写
        return null;
    }

    // ===== 下面不用改 =====
    public static void main(String[] args) {
        // 预测① talk(new Dog("旺财")) 会打印几行？分别是什么 两行 一行叫 一行摇尾巴
        // 预测② talk(new Cat("咪"))   会打印几行？分别是什么 一行 叫
        // 预测③ castWrong(new Cat("咪")) 返回什么 会返回异常 但是我不知道咋返回异常 因为getClass也不是String

        System.out.println("判据1 talk(new Dog(\"旺财\"))：下面是它打印的");
        talk(new Dog("旺财"));

        System.out.println("判据2 talk(new Cat(\"咪\"))：下面是它打印的");
        talk(new Cat("咪"));

        System.out.println("判据3 castWrong(new Cat(\"咪\"))：  " + castWrong(new Cat("咪")) + "    期望 ClassCastException");
        System.out.println("判据4 castWrong(new Dog(\"旺财\"))：" + castWrong(new Dog("旺财")) + "    期望 ok");

        // 判据5：把猫装进"狗"的变量，看 Java 什么时候才拦
        try {
            Dog d = (Dog) (Animal) new Cat("咪");
            System.out.println("判据5 没抛异常（不对）");
        } catch (ClassCastException e) {
            System.out.println("判据5 抛了 " + e.getClass().getSimpleName() + "    期望 ClassCastException");
        }
    }
}
