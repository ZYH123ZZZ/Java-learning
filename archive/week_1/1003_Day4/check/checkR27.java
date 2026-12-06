// 复查卷 R27（2026-12-02，第 2 次复查）
// 覆盖：#1 switch 语法（主）＋ #3 嵌套循环（次）
//
// 闭卷。不许翻 checkR*.java / 教材 / 之前的练习文件。
// 时间：40 分钟。写不出来的地方留注释，别空着交。
//
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C

import java.util.ArrayList;
import java.util.Arrays;

public class checkR27 {

    public static void main(String[] args) {

        int[] scores = {0, 59, 60, 69, 89, 90, 99, 100};

        for (int i : scores) {

            switch (i / 10) {
                case 10:
                case 9:
                    System.out.println(i + " " + "A");
                    break;
                case 8:
                    System.out.println(i + " " + "B");
                    break;
                case 7:
                    System.out.println(i + " " + "C");
                    break;
                case 6:
                    System.out.println(i + " " + "D");
                    break;
                case 5:
                case 4:
                case 3:
                case 2:
                case 1:
                case 0:
                    System.out.println(i + " " + "F");
                    break;
            }
        }

        // ===== 第一段：每行一个「分数 等级」=====
        // 1. 等级只有 A/B/C/D/F 五个，区间（这是题面给的，不是我漏了要你猜）：
        //      90 ~ 100 → A
        //      80 ~ 89  → B
        //      70 ~ 79  → C
        //      60 ~ 69  → D
        //       0 ~ 59  → F
        // 2. 必须用 switch 判等级。用 if-else if 链判区间的不算过这一段。
        //    switch 括号里放什么，你自己定。
        // 3. 输出格式：<分数><一个空格><等级>，例如 "90 A"。
        //    按 scores 的原始顺序输出，8 行。

        // ===== 第二段：等级分布表 =====
        // 4. 统计每个等级各有几个人，最后输出一行：
        //    分布：A=? B=? C=? D=? F=? 合计=?
        //    （? 换成真实数字，等级顺序必须是 A B C D F）
        //
        // 5. 硬要求：必须用【两层循环】——
        //    外层遍历五个等级，内层遍历 scores 数这个等级有几个。
        //    写五段独立的 for、或者五个变量手工累加，不算过这一段。
        //
        // 6. 自检（自己核，我不替你核）：
        //    - 合计必须等于 8
        //    - A+B+C+D+F 五级加起来也必须等于 8
        //    - 「完成」那一句不许提前打印，也不许在第二段里再判一次等级
        //      （判等级的地方全卷只该有一个 switch）

        int[] arr1 = new int[5];
        for (int i = 0; i < 5; i++) {
            if (i == 0) {
                for (int j = 0; j < scores.length; j++) {
                    if (scores[j] >= 90) {
                        arr1[i]++;
                    }
                }
            }
            if (i == 1) {
                for (int j = 0; j < scores.length; j++) {
                    if (scores[j] >= 80 && scores[j] < 90) {
                        arr1[i]++;
                    }
                }
            }
            if (i == 2) {
                for (int j = 0; j < scores.length; j++) {
                    if (scores[j] >= 70 && scores[j] < 80) {
                        arr1[i]++;
                    }
                }
            }
            if (i == 3) {
                for (int j = 0; j < scores.length; j++) {
                    if (scores[j] >= 60 && scores[j] < 70) {
                        arr1[i]++;
                    }
                }
            }
            if (i == 4) {
                for (int j = 0; j < scores.length; j++) {
                    if (scores[j] < 60) {
                        arr1[i]++;
                    }
                }
            }

        }
        System.out.println(Arrays.toString(arr1));
    }
}
