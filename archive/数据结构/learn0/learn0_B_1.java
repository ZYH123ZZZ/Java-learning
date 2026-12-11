/*
【出题规矩 v2｜已读 E:\dsh\java\数据结构\教程\出题规矩.md 全文｜校验码：1DF1D6C6】

块 0 · 变式巩固题（中高档，可判档）：条件全量删 removeLessThan + 删尾节点 removeLast
适用教程：E:\dsh\java\数据结构\教程\块0_前置Node.md
骨架来源：
  - 【1】removeLessThan：algs4 1.3 Exercises 1.3.26 remove() 变式（公开题解交叉核对：bu.edu 课程讲义；小形式改动：等值匹配改为 `< limit` 区间条件，统一为 int 链表实例方法，返回删除个数）
  - 【2】removeLast：algs4 1.3 Exercises 1.3.19（公开题解交叉核对：usp.br / cnblogs 题解；小形式改动：封装为 int 链表实例方法，同步维护 head/size，返回被删值或 null）
本套覆盖错点（错点台账.md）：
  - A1 守卫在取值之前（空链表调用 removeLessThan / removeLast 必须先挡住）
  - A3 状态同步更新（每次真正删掉节点时，size 和返回值必须同步更新）
  - A4 语句顺序倒（removeLast 必须先存下被删节点的值，再断链/置空）
  - A5 `=` 左边是位置（这条跟你以前的坑相反：断链时给某节点的 `.next` 赋值合法且必须会写）
  - A8 死循环 / 推进时机（连续删头、连续删中间时，每轮遍历指针只能推进一次，删节点时前驱指针不能往前移）
  - A9 空结构返回 null（removeLast 遇空链表返回 null 且不能改动 size）
  - 高频边界：`<` 与 `<=` 区分（恰好等于 limit 的节点必须保留）

硬约束：
  - 禁用 java.util 任何容器（ArrayList / LinkedList 等一律不许 import）
  - 不许改 main 测试脚手架，必须原地改指针，不许新建数组或重造整条链表

判据（方向性说明，隐藏用例批改时加测）：
  - 正常路径考什么：单向链表按条件原地删全部命中节点（同步维护入口、前驱与 size）；定位并摘除单向链表最后一个节点
  - 边界考什么：连续多个头节点命中、值恰好等于 limit（不删）、中间连续命中、尾部命中、整链全删空；removeLast 遇空链表、单节点链表、多节点逐个删空
  - 对象还能不能接着用：全删空后，同一个 NodeChain 继续 addFirst / removeLessThan / removeLast 仍完全正确，size 与实际节点数严格一致
  - 不考什么：泛型、双向链表、哨兵节点、递归

出题自检（出题规矩 v2 §6）：
  [x] 骨架来源：algs4 1.3.26（条件变式）+ algs4 1.3.19（公开题解交叉核对）
  [x] 仅改小形式：String -> int；等值条件 -> 严格小于条件；封装为实例方法维护 head/size 并返回删除数/被删值
  [x] 四行判据齐全，无超纲 API，无 java.util 容器
  [x] 在满足用户要求巩固 removeAll 变式的前提下，第 2 题换用 1.3.19 删尾骨架避免两题重复；覆盖 6 条台账错点（>=2）
  [x] 首行校验码 1DF1D6C6 与当前出题规矩.md 一致；无多余时间排期
*/

public class learn0_B_1 {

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

        // 【1】删除链表中【所有】值严格小于 limit（v < limit）的节点，返回实际删除的节点个数
        // 要求：恰好等于 limit 的节点不能删；原地改指针，同步维护 head 和 size；没有命中返回 0
        public int removeLessThan(int limit) {
            int countDelete = 0;
            Node prev = null;
            for (Node x = head; x != null; x = x.next) {
                if (head == null) {
                    return 0;
                }
                if (x.v < limit) {
                    if (x == head) {
                        head = head.next;
                    } else {
                        prev.next = x.next;
                    }
                    countDelete++;
                    size--;
                } else {
                    prev = x;
                }
            }
            return countDelete;
        }

        // 【2】删除链表的最后一个节点，返回被删节点的值
        // 要求：空链表什么都不做并返回 null；单节点链表删完后链表变空；同步维护 head 和 size
        public Integer removeLast() {
            if (head == null) {
                return null;
            }
            int lastV = 0;
            Node prev = null;
            for (Node x = head; x != null; x = x.next) {
                if (x.next == null) {
                    lastV = x.v;
                    if (x == head) {
                        head = null;
                    } else {
                        prev.next = x.next;
                    }
                    size--;
                } else {
                    prev = x;
                }
            }
            return lastV;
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

    // 【必答两问】（写完代码后填在下面，批改一起看）
    // 问 1：removeLessThan(10) 跑在 [3 -> 5 -> 10 -> 2] 上，删掉第 1 个节点 3 之后：
    //       head 应该指向谁？前驱指针应该是什么？为什么删头分支里不能把遍历指针挪两次？
    // 答：
    //
    // 问 2：removeLast() 遇到只有一个节点的链表时，为什么必须单独处理，不能直接走多节点删尾的循环？
    // 答：

    // ===== 测试脚手架（不要改，直接点运行看输出）=====
    public static void main(String[] args) {
        // 场景 1：头连续命中 + 恰好等于 limit(10) + 中间连续命中 + 尾命中
        // 头插反序，最终链表：[3 -> 5 -> 10 -> 2 -> 9 -> 20 -> 1]
        NodeChain c1 = new NodeChain();
        int[] init1 = {1, 20, 9, 2, 10, 5, 3};
        for (int v : init1) {
            c1.addFirst(v);
        }
        System.out.println("1. 初始 c1: " + c1.dump() + " | size=" + c1.size());
        System.out.println("   removeLessThan(10) 删除数=" + c1.removeLessThan(10)
                + " | 剩余=" + c1.dump() + " | size=" + c1.size());
        System.out.println("   再调 removeLessThan(10) 删除数=" + c1.removeLessThan(10)
                + " | 剩余=" + c1.dump() + " | size=" + c1.size());

        // 场景 2：整条链全删空 + 删空后复用同一个对象
        NodeChain c2 = new NodeChain();
        c2.addFirst(8);
        c2.addFirst(-5);
        c2.addFirst(0);
        System.out.println("2. 全删空前: " + c2.dump() + " | size=" + c2.size());
        System.out.println("   removeLessThan(50) 删除数=" + c2.removeLessThan(50)
                + " | 剩余=" + c2.dump() + " | size=" + c2.size());
        c2.addFirst(100);
        c2.addFirst(4);
        System.out.println("   清空后复用 addFirst: " + c2.dump() + " | size=" + c2.size());
        System.out.println("   复用后再 removeLessThan(10) 删除数=" + c2.removeLessThan(10)
                + " | 剩余=" + c2.dump() + " | size=" + c2.size());

        // 场景 3：removeLast 空链 / 单节点 / 多节点逐个删空 + 复用
        NodeChain c3 = new NodeChain();
        System.out.println("3. 空链 removeLast=" + c3.removeLast()
                + " | " + c3.dump() + " | size=" + c3.size());
        c3.addFirst(30);
        c3.addFirst(20);
        c3.addFirst(10);
        System.out.println("   初始 c3: " + c3.dump() + " | size=" + c3.size());
        System.out.println("   删尾1=" + c3.removeLast() + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   删尾2=" + c3.removeLast() + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   删尾3=" + c3.removeLast() + " | " + c3.dump() + " | size=" + c3.size());
        System.out.println("   空后再删=" + c3.removeLast() + " | " + c3.dump() + " | size=" + c3.size());
        c3.addFirst(77);
        System.out.println("   空后复用=" + c3.dump() + " | size=" + c3.size());
    }
}
