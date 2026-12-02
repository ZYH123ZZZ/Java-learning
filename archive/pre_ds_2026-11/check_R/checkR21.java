// 题 checkR21（复习 #21 封装 / private，中档，约 25 分钟，闭卷）
//
// 出处：2026-11-19 我出的 checkE1（构造方法「先判后赋」）与 checkE2（Stock 类），
//       加教材第四周练习.md:148「父类属性写成 private → 子类看不见」那一条。
//
// 要你补完下面这个 Account 类，规矩很简单：外面只能通过方法动钱，动不到字段。
//
// 硬规则（5 条）：
//   1. 两个字段必须是 private（balance 存余额、owner 存名字）
//   2. 不许出现 setName / setBalance 这类"直接改"的方法
//   3. 构造方法里先判再赋：钱 < 0 就当 0（不是存负数）
//   4. deposit：加钱，钱 <= 0 不给加，返 false；成功返 true
//      withdraw：取钱，钱 <= 0 或不够取，返 false；成功返 true
//   5. 先填下面三行预测，再点运行
//
// 字段长什么样（这一行是语法示例，不是答案）：
//     private  int  money;
//     └修饰符┘ └类型┘ └名字┘   ← 顺序就是这个，private 放最前面
//
// 类里从上到下的顺序也是固定的：先两个字段，再构造方法，再四个方法。
//
public class checkR21 {

    // 你写：先写两个 private 字段，再补构造方法和四个方法
    static class Account {
        private String owner;
        private int money;

        Account(String owner, int money) {
            if (money <= 0) {
                money = 0;
            }
            this.owner = owner;
            this.money = money;

        }

         boolean deposit(int money) {
             if (money <= 0) {
                 return false;
             }
             this.money += money;
            return true;
        }

         boolean withdraw(int money) {
             if (money <= 0 || this.money < money) {
                 return false;
             }
             this.money -= money;
            return true;
        }

        int getBalance() {
            return money;
        }

        String getOwner() {
            return owner;
        }
    }

    // ===== 三问：在这三行「答：」后面各写一句（不用写代码）=====
    //
    // 问① 字段要是写成 public，外面能干什么、坏处在哪？
    // 答：外面能修改 坏处是能被随便修改
    //
    // 问② 「先判后赋」和「先赋再判」，写反了会出什么结果？
    // 答：写反了之后 如果不符合要求 会先执行之后再拦 和没写的效果一样
    //
    // 问③ 有人给这个类补一个 public void setBalance(int v)，等于把哪一层保护拆了？
    // 答：private money

    // ===== 下面不用改 =====
    public static void main(String[] args) {

        // 预测① new Account("张三", -50).getBalance() = 0
        // 预测② 余额 100 的账户 withdraw(150) 返回 = false
        // 预测③ 余额 100 的账户 deposit(-10) 之后 getBalance() = 100

        Account bad = new Account("张三", -50);
        System.out.println("判据1 负数开局:        " + bad.getBalance() + "       期望 0");

        Account a = new Account("张三", 100);
        System.out.println("判据2 加负数不给加:    " + a.deposit(-10) + "        期望 false");
        System.out.println("判据3 加负数后余额:    " + a.getBalance() + "      期望 100");

        System.out.println("判据4 钱不够取:        " + a.withdraw(150) + "        期望 false");
        System.out.println("判据5 钱不够时余额:    " + a.getBalance() + "      期望 100");

        System.out.println("判据6 正好取完:        " + a.withdraw(100) + "        期望 true");
        System.out.println("判据7 取完后余额:      " + a.getBalance() + "        期望 0");

        Account b = new Account("李四", 300);
        System.out.println("判据8 另一个账户独立:  " + b.getBalance() + "      期望 300");
        System.out.println("判据9 名字没串:        " + b.getOwner() + "    期望 李四");
    }
}
