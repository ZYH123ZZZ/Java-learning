/*
【出题规矩 v2｜已读 E:\dsh\java\数据结构\教程\出题规矩.md 全文｜校验码：1DF1D6C6】

块 0 · 基础题（练手，不判档）：链表尾插 + 查找 + 打擂台求最大值
适用教程：E:\dsh\java\数据结构\教程\块0_前置Node.md
骨架来源：algs4 1.3 Exercises 1.3.21 find() + 1.3.27 max()（公开题解交叉核对：bu.edu 课程讲义；小形式改动：统一为 int 链表实例方法，max 允许负数，空链表返回 null 串接返回值三态）
本套覆盖错点（错点台账.md）：
  - A1 守卫在取值之前（空链表先判 head == null）
  - A2 擂主初值必须取真实首元素（不能写 0，数据含全负数）
  - A5 `=` 左边是位置（跟你以前的坑相反：`x.next = 新节点` 合法且必须会写）
  - A8 循环推进无条件（遍历指针 x = x.next 放循环推进处）
  - A10 参数收一堆不能只看第一个（find 结论在循环外）

硬约束：
  - 禁用 java.util 任何容器（ArrayList / LinkedList 等一律不许 import）
  - 不许改 main 测试脚手架，不许在 find / max 中修改链表结构（尤其是不能把 head 挪丢）

判据（方向性说明，隐藏用例批改时加测）：
  - 正常路径考什么：单向链表尾插（保顺序）、线性遍历查找、链表上打擂台找最大值
  - 边界考什么：空链表尾插/查找/求最值、单节点链表、目标在头/中/尾/不存在、全负数链表求最值
  - 对象还能不能接着用：调用 find 和 max 之后，原链表节点顺序、head 和 size 必须完好不变，还能继续 addLast
  - 不考什么：泛型、双指针、删除操作、递归

出题自检（出题规矩 v2 §6）：
  [x] 骨架来源：algs4 1.3.21 / 1.3.27（公开题解交叉核对）+ 块 0 NodeChain addLast
  [x] 仅改小形式：String -> int；静态入参 -> 实例方法维护 head/size；max 空链表返回 null 支持负数
  [x] 四行判据齐全，无超纲 API，无 java.util 容器
  [x] 与 test1.java（头插+删首个）骨架不同；覆盖 5 条台账错点（>=2）
  [x] 首行校验码 1DF1D6C6 与当前出题规矩.md 一致
*/

public class learn0_A {

    static class NodeChain {
        private class Node {
            int v;
            Node next;
        }

        private Node head;
        private int size;

        // 【1】尾插：把新值挂到链表最末尾，并同步更新 size
        // 提示方向：空链表和非空链表是两条路
        public void addLast(int v) {
            if (head == null) {
                Node n = new Node();
                head = n;
                n.v = v;
                size++;
                return;
            }
            for (Node x = head; x != null; x = x.next) {
                if (x.next == null) {
                    Node n = new Node();
                    x.next = n;
                    n.v = v;
                    size++;
                    return;
                }
            }
        }

        // 【2】查找：链表里存在值等于 target 的节点返回 true，否则返回 false
        // 要求：只读，不能破坏链表结构（head 不能变）
        public boolean find(int target) {
            for (Node x = head; x != null; x = x.next) {
                if (x.v == target) {
                    return true;
                }
            }
            return false;
        }

        // 【3】求最大值：返回链表中的最大整数；空链表返回 null
        // 要求：支持负数和 0；只读，不能破坏链表结构
        public Integer max() {
            if (head == null) {//在使用之前一定要先判定null
                return null;
            }
            int maxV = head.v;
            for (Node x = head; x != null; x = x.next) {
                if (maxV < x.v) {
                    maxV = x.v;
                }
            }
            return maxV;
        }

        public int size() {
            return size;
        }

        // 脚手架辅助方法：把链表转成字符串，方便观察结果（不要改）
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

    // 【必答两问】（做完代码后直接填在下面，批改一起看）
    // 问 1：同样遍历 n 个元素，为什么链表比数组慢？
    // 答：我不知道
    //
    // 问 2：在 find() 里如果直接写 while (head != null) { ... head = head.next; }，跑完之后链表会怎样？
    // 答：坏掉

    // ===== 测试脚手架（不要改，直接点运行看输出）=====
    public static void main(String[] args) {
        NodeChain c = new NodeChain();
        System.out.println("1. 空链表: " + c.dump()
                + " | size=" + c.size()
                + " | find(10)=" + c.find(10)
                + " | max=" + c.max());

        c.addLast(10);
        System.out.println("2. 单节点: " + c.dump()
                + " | size=" + c.size()
                + " | find(10)=" + c.find(10)
                + " | find(99)=" + c.find(99)
                + " | max=" + c.max());

        c.addLast(25);
        c.addLast(7);
        c.addLast(40);
        System.out.println("3. 多节点: " + c.dump()
                + " | size=" + c.size()
                + " | 头find(10)=" + c.find(10)
                + " | 中find(7)=" + c.find(7)
                + " | 尾find(40)=" + c.find(40)
                + " | 无find(8)=" + c.find(8)
                + " | max=" + c.max());

        // 验证只读后对象仍完好且可继续尾插
        c.addLast(15);
        System.out.println("4. 读后再尾插: " + c.dump() + " | size=" + c.size());

        // 全负数链表（专打擂主初值）
        NodeChain neg = new NodeChain();
        neg.addLast(-20);
        neg.addLast(-3);
        neg.addLast(-99);
        System.out.println("5. 全负数: " + neg.dump()
                + " | size=" + neg.size()
                + " | max=" + neg.max());
    }
}
