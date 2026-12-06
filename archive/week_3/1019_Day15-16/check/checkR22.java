// 题 checkR22（复习 #22 static 变量 / static 方法，中档，约 25 分钟，闭卷）
//
// 出处：2026-11-19 我出的 checkS1（Order），教材只讲到 static 方法
//       （第二周练习.md:105-128、第三周练习.md:250「对象方法是属于某个对象的」），
//       static 字段（类变量）那部分是我当时讲的，不在教材里。
//
// 场景：发工单号。每 new 一张工单，自动领一个号，号从 1 开始往上加；
//       任何时候都能问一句「到今天一共发出几张」。
//
// 硬规则（5 条）：
//   1. 字段就用现成的两个，别加新的：id 是这一张的号，next 是下一个该发的号
//   2. 构造方法里：先把 next 的值给 id，再让 next 加 1
//   3. issued() 返回"已经发出几张"，它得能被 Ticket.issued() 这样直接用类名调到
//   4. 三个方法里只改方法体，签名别动
//   5. 先填下面三行预测，再点运行
//
// 两个字段的类型和修饰符已经写好了，你只补方法体。看清楚 next 前面多了什么。
//
public class checkR22 {

    static class Ticket {
        private int id;
        private static int next = 1;

        // 你写：这里补号 + 计数
        Ticket() {
            id = next;
            next++;
        }

        int getId() {
            return this.id;
        }

        static int issued() {
            return next - 1;
        }
    }

    // ===== 三问：在这三行「答：」后面各写一句（不用写代码）=====
    //
    // 问① `private int id` 和 `private static int next` 差在哪？两个人各 new 一张，谁的号会互相影响？
    // 答：差在static 是否公用 next会影响id
    //
    // 问② 要是把 next 前面那个 static 删掉，会发生什么？（上次你答的是"调用受限"，这次说准）
    // 答：会发生不能 任何时候都能问一句：已经发了几张
    //
    // 问③ 为什么 issued() 能写成 static，getId() 不能？
    // 答：因为issued需要任何时候都能调 getId不能随便被调用

    // ===== 下面不用改 =====
    public static void main(String[] args) {

        // 预测① 第一张工单 getId() = 1
        // 预测② 发完三张后 Ticket.issued() = 3
        // 预测③ 第四张工单 getId() = 4

        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        Ticket t3 = new Ticket();

        System.out.println("判据1 第一张的号:      " + t1.getId() + "       期望 1");
        System.out.println("判据2 第二张的号:      " + t2.getId() + "       期望 2");
        System.out.println("判据3 第三张的号:      " + t3.getId() + "       期望 3");
        System.out.println("判据4 已发几张(类名调): " + Ticket.issued() + "       期望 3");
        System.out.println("判据5 三张号不重复:    " + (t1.getId() != t2.getId() && t2.getId() != t3.getId()) + "    期望 true");

        Ticket t4 = new Ticket();
        System.out.println("判据6 第四张的号:      " + t4.getId() + "       期望 4");
        System.out.println("判据7 发完四张已发几张:" + Ticket.issued() + "       期望 4");
        System.out.println("判据8 老工单的号不变:  " + t1.getId() + "       期望 1");
    }
}
