// 【出题规矩 v5｜已读 E:\dsh\java\数据结构\教程Correct\出题规矩.md 全文｜校验码：0F08C7F0】
//
// 块 1 · 第 1 套 · 题 2：括号匹配 Parentheses.java
// 要求：判断只含 () [] {} 的字符串是否平衡（类型与嵌套顺序都匹配）。
//       例："[()]{}{[()()]()}" -> true；"[(])" -> false
// 约束：1. 必须用自己写的 ResizingArrayStack<Character>（禁 java.util 容器）
//       2. 必须复用下面同一个 stack 对象（不许在 isBalanced 里 new 新栈），上次失败残留的左括号要清干净


public class Parentheses {
    // 复用这同一个栈对象（不许重新 new 替换）
    private final ResizingArrayStack<Character> stack = new ResizingArrayStack<>();

    /**
     * 判断括号序列 s 是否平衡。
     * 提示：用 s.charAt(i) 逐个取字符（char 类型用单引号，比如 '('、')'）。
     *
     * @param s 只含 ()[]{} 的字符串（可能为空串 ""）
     * @return 平衡返回 true，否则返回 false
     */
    public boolean isBalanced(String s) {
        int sizeStack = stack.size();
            for (int i = 0; i < sizeStack; i++) {
                stack.pop();
            }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (!((c == ')' && top == '(') || (c == ']' && top == '[') || (c == '}' && top == '{'))) {
                    return false;
                }
            }
        }
        if (stack.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    // ========================================================================
    // 以下是验证脚手架，你不用改；直接运行 main 看 6 个场景是否全 PASS
    // ========================================================================
    public static void main(String[] args) {
        int pass = 0;
        int total = 6;

        // 场景 1：algs4 1.3.4 官方数据 1
        try {
            Parentheses p = new Parentheses();
            boolean r = p.isBalanced("[()]{}{[()()]()}");
            boolean ok = (r == true);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景1: 官方数据 [()]{}{[()()]()} -> 期望 true，实际 " + r);
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景1 意外抛异常: " + e);
        }

        // 场景 2：algs4 1.3.4 官方数据 2
        try {
            Parentheses p = new Parentheses();
            boolean r = p.isBalanced("[(])");
            boolean ok = (r == false);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景2: 官方数据 [(]) -> 期望 false，实际 " + r);
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景2 意外抛异常: " + e);
        }

        // 场景 3：边界 —— 右括号多于左括号（空栈遇右括号，打 A1 守卫顺序：不能抛异常）
        try {
            Parentheses p1 = new Parentheses();
            Parentheses p2 = new Parentheses();
            boolean r1 = p1.isBalanced(")");
            boolean r2 = p2.isBalanced("()]");
            boolean ok = (!r1 && !r2);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景3: 右括号多余 (\")\"=" + r1 + ", \"()]\"=" + r2 + ")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景3 意外抛异常（空栈 pop 前忘判空？）: " + e);
        }

        // 场景 4：边界 —— 遍历结束时栈里还有未闭合左括号
        try {
            Parentheses p1 = new Parentheses();
            Parentheses p2 = new Parentheses();
            Parentheses p3 = new Parentheses();
            boolean r1 = p1.isBalanced("(");
            boolean r2 = p2.isBalanced("([{");
            boolean r3 = p3.isBalanced("[()](");
            boolean ok = (!r1 && !r2 && !r3);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景4: 残留左括号 (\"(\"=" + r1 + ", \"([{\"=" + r2 + ", \"[()](\"=" + r3 + ")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景4 意外抛异常: " + e);
        }

        // 场景 5：边界 —— 空串与多层合法嵌套
        try {
            Parentheses p1 = new Parentheses();
            Parentheses p2 = new Parentheses();
            boolean r1 = p1.isBalanced("");
            boolean r2 = p2.isBalanced("{[()]}");
            boolean ok = (r1 && r2);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景5: 空串与多层嵌套 (\"\"=" + r1 + ", \"{[()]}\"=" + r2 + ")");
            if (ok) pass++;
        } catch (Exception e) {
            System.out.println("[FAIL] 场景5 意外抛异常: " + e);
        }

        // 场景 6：对象复用 —— 同一个 Parentheses 实例连判多组（前一组失败留了左括号，下一组必须不受污染）
        try {
            Parentheses p = new Parentheses();
            boolean a1 = p.isBalanced("(((");                 // false，栈里可能残余 3 个 '('
            boolean a2 = p.isBalanced("[()]{}{[()()]()}");    // 必须仍为 true
            boolean a3 = p.isBalanced("[(]");                 // false，中途类型不匹配，栈里残余 '('
            boolean a4 = p.isBalanced("{}()[]");              // 必须仍为 true
            boolean ok = (!a1 && a2 && !a3 && a4);
            System.out.println((ok ? "[PASS]" : "[FAIL]") + " 场景6: 同对象连续复用 (a1=" + a1 + ", a2=" + a2 + ", a3=" + a3 + ", a4=" + a4 + ")");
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
  骨架来源：algs4 1.3 Exercises 1.3.4（锚点 Ex1.3.4）【在线核到原文】
            https://algs4.cs.princeton.edu/13stacks/
  适用教程：E:\dsh\java\数据结构\教程Correct\块1_复杂度与动态数组栈.md
  本套覆盖错点（错点台账）：A1(守卫顺序：先判空栈再 pop) B2(字符用单引号)
    B9(&& 与 || 组合判断) A15/A16(边界四格，不写死答案)

【判据四行】
  - 正常路径考什么：把你自己的栈当 LIFO（后进先出）匹配器真正用起来
  - 边界考什么：右括号多于左括号（空栈遇右括号，不能抛异常！）、类型不匹配、遍历结束栈里还剩左括号、空串
  - 对象还能不能接着用：同一个 Parentheses 对象连判多组（尤其前一组失败残留左括号后，下一组合法串必须仍返回 true）
  - 不考什么：三种括号之外的字符、嵌套深度统计、非法字符报错

出题自检（出题规矩 v5 §6）：
  [x] 骨架来源：algs4 1.3 Exercises 1.3.4（在线核到原文）
  [x] Tier 定位：Tier 1 块 1，本体禁 java.util，使用自写 ResizingArrayStack
  [x] 改动项：封装为 isBalanced(String) 便于 main 自动化测多组与对象复用，官方两组数据与底层自写栈零改动
  [x] 四行判据齐全，无超纲，未用任何禁用 java.util 容器
  [x] 题头只保留首行校验码标记 + 精简题干，来源/教程/错点/判据四行/自检均已置于文件末尾
  [x] 校验码 0F08C7F0 对齐 E:\dsh\java\数据结构\教程Correct\出题规矩.md
  [x] 覆盖台账错点 A1 / B2 / B9 / A15 / A16（>= 2 条）
  [x] 同骨架不连出（题 1 实现栈，题 2 为栈客户端匹配器，骨架不同）
===============================================================================
*/
