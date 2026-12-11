/*
【出题规矩 v2｜已读 E:\dsh\java\数据结构\教程\出题规矩.md 全文｜校验码：1DF1D6C6】

块 0 · 中高档题（可判档）：全量按值删 removeAll + 按序号删 deleteAt
适用教程：E:\dsh\java\数据结构\教程\块0_前置Node.md
骨架来源：algs4 1.3 Exercises 1.3.26 remove()（删掉所有等于 key 的节点）+ 1.3.20 delete(k)（删掉第 k 个节点）
  （公开题解交叉核对：bu.edu 课程讲义；小形式改动：统一为 int 链表实例方法，removeAll 返回删除个数，deleteAt 从 1 开始计数并返回被删值或 null）
本套覆盖错点（错点台账.md）：
  - A1 守卫在取值之前（空链表、k <= 0、越界先挡住）
  - A3 状态同步更新（每次真正删除节点时，size 和返回值必须同步更新）
  - A4 语句顺序倒（保存被删值 / 接好 next 指针的顺序不能反）
  - A5 `=` 左边是位置（跟你以前的坑相反：`x.next = x.next.next` 合法且必须会写）
  - A8 死循环 / 推进时机（连续命中多个相同节点时，删了节点和没删节点的指针推进不同）
  - A9 查找/越界返回 null（deleteAt 越界返回 null 且绝不改动链表和 size）

硬约束：
  - 禁用 java.util 任何容器（ArrayList / LinkedList 等一律不许 import）
  - 不许改 main 测试脚手架，不许在 deleteAt / removeAll 里新建数组拷贝重造链表（必须原地改指针）

判据（方向性说明，隐藏用例批改时加测）：
  - 正常路径考什么：原地改 next 指针完成「删除全部匹配节点」和「按 1-based 位置删除」
  - 边界考什么：连续多个头节点命中、中间连续命中、尾部命中、全链删空；deleteAt 遇空链 / k<=0 / k=1 / k=尾 / k>size
  - 对象还能不能接着用：全删光变空链表后，同一个对象继续 addFirst / deleteAt / removeAll 仍完全正确，size 严格一致
  - 不考什么：泛型、双向链表、哨兵头节点以外的高级结构、递归

出题自检（出题规矩 v2 §6）：
  [x] 骨架来源：algs4 1.3.26 + 1.3.20（公开题解交叉核对）
  [x] 仅改小形式：String -> int；实例方法维护 head/size；补返回删除个数与被删值便于验边界
  [x] 四行判据齐全，无超纲 API，无 java.util 容器
  [x] 与 learn0_A（尾插/只读查找/打擂台）和 test1.java（只删首个）骨架不同；覆盖 6 条台账错点（>=2）
  [x] 首行校验码 1DF1D6C6 与当前出题规矩.md 一致
*/

public class learn0_B {

    static class NodeChain {
        private class Node {
            int v;
            Node next;
        }

        private Node head;
        private int size;

        // 脚手架提供头插（不要改）
        public void addFirst(int v) {
            Node n = new Node();
            n.v = v;
            n.next = head;
            head = n;
            size++;
        }

        // 【1】删除链表中【所有】值等于 target 的节点，返回实际删除的节点个数
        // 要求：原地修改指针，同步维护 head 和 size；找不到返回 0
        public int removeAll(int target) {
            int countD = 0;
            Node x = head;
            Node prev = null;//这里填x和newNode有区别吗
            while (x != null) {
                if (x.v == target) {
                    if (prev == null) {
                        head = x.next;//要真正改头
                    } else {
                        prev.next = x.next;
                    }
                    size--;
                    countD++;
                    x = x.next;
                } else {
                    prev = x;
                    x = x.next;
                }

            }
            return countD;
        }

        // 【2】删除第 k 个节点（k 从 1 开始计数：k=1 是头节点），返回被删节点的值
        // 要求：空链表、k <= 0、k > size 时什么都不删，返回 null；删除成功要同步更新 head 和 size
        public Integer deleteAt(int k) {
            if (k <= 0) {
                return null;
            }
            int countToK = 0;
            int nodeK = 0;
            Node x = head;
            Node prev = null;
            while (true) {
                if (x == null) {
                    return null;
                }
                countToK++;
                if (k == countToK) {
                    if (prev == null) {
                        head = head.next;
                        nodeK = x.v;
                        size--;
                        return nodeK;
                    } else {
                        nodeK = x.v;
                        prev.next = x.next;
                        size--;
                        return nodeK;
                    }
                }
                prev = x;
                x = x.next;
            }
        }

        public int size() {
            return size;
        }

        // 脚手架辅助方法：打印链表（不要改）
        public String dump() {
            if (head == null) {
                return "[]";
            }
            StringBuilder sb = new StringBuilder("[");
            for (Node x = head; x != null; x = x.next) {
                sb.append(x.v);
                if (x.next != null) {
                    sb.append(" -> ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    // 【必答三问】（写完代码后关掉思路草稿自己填，用于判档）
    // 问 1：为什么 removeAll 处理头节点命中时，用 if (head.v == target) 不够，必须用 while？
    // 答：
    //
    // 问 2：链表是 [1 -> 5 -> 5 -> 2]，删掉第一个 5 后，如果当前指针无条件往后挪一格，会发生什么？
    // 答：
    //
    // 问 3：deleteAt(1) 删掉单节点链表里唯一的节点后，head 和 size 分别是什么？这时再调 addFirst(9) 会不会出问题？
    // 答：

    // ===== 测试脚手架（不要改，直接点运行看输出）=====
    public static void main(String[] args) {
        // 场景 1：头、中连续、尾全都有目标值 5
        // 头插顺序反过来，最终链表：[5 -> 5 -> 2 -> 5 -> 5 -> 8 -> 5]
        NodeChain c1 = new NodeChain();
        int[] init1 = {5, 8, 5, 5, 2, 5, 5};
        for (int v : init1) {
            c1.addFirst(v);
        }
        System.out.println("1. 初始 c1: " + c1.dump() + " | size=" + c1.size());
        System.out.println("   removeAll(5) 删除数=" + c1.removeAll(5)
                + " | 剩余=" + c1.dump() + " | size=" + c1.size());
        System.out.println("   removeAll(99) 删除数=" + c1.removeAll(99)
                + " | 剩余=" + c1.dump() + " | size=" + c1.size());

        // 场景 2：整条链全删空 + 删空后复用同一个对象
        NodeChain c2 = new NodeChain();
        c2.addFirst(3);
        c2.addFirst(3);
        c2.addFirst(3);
        System.out.println("2. 全删空前: " + c2.dump() + " | size=" + c2.size());
        System.out.println("   removeAll(3) 删除数=" + c2.removeAll(3)
                + " | 剩余=" + c2.dump() + " | size=" + c2.size());
        c2.addFirst(100);
        c2.addFirst(200);
        System.out.println("   清空后复用 addFirst: " + c2.dump() + " | size=" + c2.size());

        // 场景 3：deleteAt 正常与边界（初始 [10 -> 20 -> 30 -> 40]）
        NodeChain c3 = new NodeChain();
        c3.addFirst(40);
        c3.addFirst(30);
        c3.addFirst(20);
        c3.addFirst(10);
        System.out.println("3. 初始 c3: " + c3.dump() + " | size=" + c3.size());
        System.out.println("   deleteAt(0)=" + c3.deleteAt(0) + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   deleteAt(5)=" + c3.deleteAt(5) + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   deleteAt(2)=" + c3.deleteAt(2) + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   deleteAt(1)=" + c3.deleteAt(1) + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   deleteAt(2)=" + c3.deleteAt(2) + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   deleteAt(1)=" + c3.deleteAt(1) + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   空链deleteAt(1)=" + c3.deleteAt(1) + " | " + c3.dump() + " | size=" + c3.size());
    }
}
