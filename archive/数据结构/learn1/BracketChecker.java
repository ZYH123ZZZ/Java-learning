// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
//
// 块 1 · 变式闭卷：代码括号定位器 BracketChecker.java
// 要求：扫描任意代码字符串，忽略 () [] {} 以外的字符，返回第一个不平衡位置的下标（0 起）；完全平衡返回 -1。
//       规则：1) 遇右括号时栈空或类型不匹配 -> 返回当前右括号下标（如 ")abc" -> 0，"a(b]c" -> 3）
//             2) 扫完串后栈里还剩左括号 -> 返回栈顶（最近未闭合）左括号的下标（如 "a(b[c" -> 3）
// 约束：1. 底层只允许用自己写的 ResizingArrayStack（严禁任何 java.util 容器）
//       2. 栈对象作为成员变量复用（不许在 firstErrorIndex 里 new 新栈），每次调用必须清干净上次残留

public class BracketChecker {
    private final ResizingArrayStack<Character> stack = new ResizingArrayStack<>();
    private final ResizingArrayStack<Integer> stackInt = new ResizingArrayStack<>();
    // 你自己决定怎么用 ResizingArrayStack 成员字段同时记住「括号字符」和「它出现的下标」（不能在方法里 new 新栈）

    public int firstErrorIndex(String code) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
        while (!stackInt.isEmpty()) {
            stackInt.pop();
        }
        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
                stackInt.push(i);
            } else {
                if (c == ')' || c == ']' || c == '}') {
                    if (stack.isEmpty()) {
                        return i;
                    }
                    char top = stack.peek();
                    boolean bol = (c == ')' && top == '(') || (c == ']' && top == '[') || (c == '}' && top == '{');
                    if (!bol) {
                        return i;
                    }
                    stackInt.pop();
                    stack.pop();
                }
            }
        }
        if (stack.isEmpty()) {
            return -1;
        } else {
            return stackInt.peek();
        }
    }

    // ========================================================================
    // 验证脚手架（不用改；直接运行 main 看 6 个场景是否全 PASS）
    // ========================================================================
    public static void main(String[] args) {
        int pass = 0;
        int total = 6;

        // 场景 1：混杂普通代码字符的合法串
        try {
            BracketChecker c = new BracketChecker();
            int r1 = c.firstErrorIndex("int x = a[0] + (b + c);");
            int r2 = c.firstErrorIndex("func({x}, [y])");
            boolean ok = (r1 == -1 && r2 == -1);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景1: 合法代码串 (r1=" + r1 + ", r2=" + r2 + "，期望 -1, -1)");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景1 意外抛异常: " + e);
        }

        // 场景 2：右括号类型不匹配，返回右括号所在下标
        try {
            BracketChecker c = new BracketChecker();
            int r1 = c.firstErrorIndex("a(b]c");
            int r2 = c.firstErrorIndex("((a) + [b)");
            boolean ok = (r1 == 3 && r2 == 9);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景2: 类型不匹配下标 (r1=" + r1 + ", r2=" + r2 + "，期望 3, 9)");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景2 意外抛异常: " + e);
        }

        // 场景 3：空栈遇右括号（下标 0 不能和合法返回值 -1 混淆，也不能抛异常）
        try {
            BracketChecker c1 = new BracketChecker();
            BracketChecker c2 = new BracketChecker();
            int r1 = c1.firstErrorIndex(")abc");
            int r2 = c2.firstErrorIndex("a(b))c");
            boolean ok = (r1 == 0 && r2 == 4);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景3: 多余右括号 (r1=" + r1 + ", r2=" + r2 + "，期望 0, 4)");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景3 意外抛异常: " + e);
        }

        // 场景 4：扫完后仍有未闭合左括号，返回栈顶（最近未闭合）左括号的下标
        try {
            BracketChecker c1 = new BracketChecker();
            BracketChecker c2 = new BracketChecker();
            int r1 = c1.firstErrorIndex("a(b[c");
            int r2 = c2.firstErrorIndex("(((a)");
            boolean ok = (r1 == 3 && r2 == 1);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景4: 未闭合左括号栈顶下标 (r1=" + r1 + ", r2=" + r2 + "，期望 3, 1)");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景4 意外抛异常: " + e);
        }

        // 场景 5：边界 —— 空串与不含任何括号的纯文本
        try {
            BracketChecker c = new BracketChecker();
            int r1 = c.firstErrorIndex("");
            int r2 = c.firstErrorIndex("hello world 123");
            boolean ok = (r1 == -1 && r2 == -1);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景5: 空串与无括号文本 (r1=" + r1 + ", r2=" + r2 + "，期望 -1, -1)");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景5 意外抛异常: " + e);
        }

        // 场景 6：同对象连续复用（重点：前一次残留 '(' 后，紧接着测 ")" 必须返回 0 而不能拿残留 '(' 错配）
        try {
            BracketChecker c = new BracketChecker();
            int a1 = c.firstErrorIndex("a(b[c");            // 3（残余 '(' '['）
            int a2 = c.firstErrorIndex("func({x}, [y])");   // -1
            int a3 = c.firstErrorIndex("(((");              // 2（残余 3 个 '('）
            int a4 = c.firstErrorIndex(")");                // 0（不清栈就会误配成 -1 或 1！）
            int a5 = c.firstErrorIndex("if (a[i] == {1})"); // -1
            boolean ok = (a1 == 3 && a2 == -1 && a3 == 2 && a4 == 0 && a5 == -1);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景6: 同对象连续复用 (a1=" + a1 + ", a2=" + a2
                    + ", a3=" + a3 + ", a4=" + a4 + ", a5=" + a5 + "，期望 3, -1, 2, 0, -1)");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景6 意外抛异常: " + e);
        }

        System.out.println("总计：" + pass + " / " + total + " 通过");
    }
}

/*
===============================================================================
元信息与判据（供溯源与复盘，写题时不用看）：
  骨架来源：自编题（无官方题号），基于 algs4 1.3 Exercises 1.3.4 做的定位增强变式
            参考原型：https://algs4.cs.princeton.edu/13stacks/ 【在线核到原型】
  适用教程：E:\dsh\java\数据结构\教程Correct\块1_复杂度与动态数组栈.md
  本套覆盖错点（错点台账）：A1(守卫顺序：空栈遇右括号先判空不抛异常)
    A9(查找/定位返回 -1 与合法下标 0 区分) B2(单引号字符比较) B9(&& 与 || 过滤非括号字符)
    错误点#8(循环清栈不能边 pop 边用 i < size())

【判据四行】
  - 正常路径考什么：在过滤普通代码字符的同时，用自写泛型栈同步维护「括号字符 + 原始下标」，定位首个出错下标
  - 边界考什么：下标 0 即遇右括号（0 不能与合法返回 -1 混淆）；扫完栈剩多个左括号返回栈顶下标；空串与无括号纯文本
  - 对象还能不能接着用：同一 BracketChecker 连测多组，尤其前组残留 '(' 后紧接测试 ")" 必须仍返回 0
  - 不考什么：字符串字面量/注释内部的括号转义、多线程、java.util 容器

出题自检（出题规矩 v5 §6）：
  [x] 来源标清：明确标注自编题（无官方题号）及 algs4 1.3.4 原型 URL
  [x] Tier 定位：Tier 1 块 1，本体禁 java.util，使用自写 ResizingArrayStack
  [x] 真变式非换皮：迫使栈保存位置信息 + 过滤杂字符 + 返回 -1/下标，无法直接照抄 Parentheses 模板
  [x] 四行判据齐全，无超纲
  [x] 题头只保留首行校验码标记 + 精简题干，来源/教程/错点/判据四行/自检均置于文件末尾
  [x] 校验码 0F08C7F0 对齐 E:\dsh\java\数据结构\教程Correct\出题规矩.md
  [x] 覆盖台账错点 A1 / A9 / B2 / B9 + 错误点#8（>= 2 条）
  [x] 无多余日历/排期
===============================================================================
*/
