// 复查卷 R15（2026-12-06，第 3 次复查）· 字符流语义
// 覆盖：#15 字符流语义 —— 三问：①正常路径 ②边界 ③对象/变量还能不能用
// 定级：中档半综合（每题都是 读或写 → 判 → 算）；串接 #14 try-with-resources（并列 vs 嵌套）
// 闭卷。不许翻 第五周练习 / 第五周补漏 / 以前的 checkR15*。
// 时间：60 分钟。写不出来的地方留注释，别空着交。
// 禁用：Files.* / Files.readAllLines / readAllBytes / 用 String.split 数行。
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C
// 教材：E:\dsh\java\第五周练习.md —— read() 返回 int、-1 结束 :554、:564-565；readLine() 用 null 结束 :688、:705；
//       FileWriter 默认覆盖 / 第二个参数 true 追加 :728-729；newLine() :714、:721；不 close 数据可能丢 :569-575；
//       try-with-resources :579-595、并列声明 :603-604；字节流读中文乱码、字符流不乱 :653-673
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class R15 {

    // ===== 1. 数某个字符出现了几次 =====
    // 用 Reader 的 read() 逐字符读，不许用 readLine()。
    //   int c = r.read();   // 读一个字符；读到末尾返回 -1
    // 文件是 UTF-8。文件不存在 → 抛 RuntimeException("文件不存在")
    //
    //   内容 "a\nb\nc\n"       target 'b'  → 1
    //   内容 "aaa"             target 'a'  → 3
    //   内容 ""（空文件）       target 'a'  → 0
    //   内容 "第一行\n第二行\n"  target '行' → 2
    //
    // 判据：四行全对；不存在时抛出的 message 正好是「文件不存在」；全文没有 readLine()。
    static int countChar(String path, char target) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            int c;
            while ((c = br.read()) != -1) {
                if (c == target) {
                    count++;
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException("文件不存在");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return count;
    }

    // ===== 2. 有几行比平均行长 =====
    // 返回「长度严格大于平均行长」的行数；平均行长 = 所有行的长度之和 ÷ 行数。
    // 不许把读到的行存进 List / StringBuilder / 数组；必须读两遍文件，每遍各建一次流。
    // 空文件 → 0
    //
    //   内容 "ab\nabcd\nabcdef\n"（行长 2、4、6） → 1
    //   内容 "ab\ncd\n"（行长 2、2）             → 0
    //   内容 "abc\n"（行长 3）                   → 0
    //   内容 "a\nb\nc\n"（行长 1、1、1）          → 0
    //   内容 ""（空文件）                         → 0
    //
    // 判据：五行全对；空文件不许抛异常；方法里出现了两次建流。
    static int countLongerThanAverage(String path) {
        return 0;
    }

    // ===== 3. 写进去再读回来 =====
    // 把 content 写进 path（覆盖：path 里原来的内容必须全部消失），
    // 然后把 path 读回来，返回它现在有几行（一行 = readLine() 读到的一个 String）。
    //
    //   path 原来不存在，content "a\nb\nc"          → 3
    //   path 原来 4 行，content "z"                 → 1
    //   任意，content ""                            → 0
    //   任意，content "第一行\n第二行\n"             → 2
    //
    // 判据：四行全对；path 里不许残留旧内容；返回的行数跟 content 一致。
    static int writeAndCount(String path, String content) {
        return 0;
    }

    // ===== 下面是测试脚手架，不要改 =====

    // 用 UTF-8 写一个文件，内容原样存（覆盖）
    static void putRaw(String path, String content) {
        try (BufferedWriter w = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(path), StandardCharsets.UTF_8))) {
            w.write(content);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // 把文件按行读成 List（用 UTF-8），用来核对结果
    static List<String> readLines(String path) {
        List<String> lines = new ArrayList<>();
        if (!new File(path).exists()) {
            return lines;
        }
        try (BufferedReader r = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return lines;
    }

    static String show(List<String> lines) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                sb.append(" | ");
            }
            sb.append(lines.get(i));
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) throws IOException {
        String base = System.getProperty("java.io.tmpdir") + "r15";
        new File(base).mkdirs();

        String f1 = base + "\\f1.txt";
        putRaw(f1, "a\nb\nc\n");
        String f2 = base + "\\f2.txt";
        putRaw(f2, "aaa");
        String empty = base + "\\empty.txt";
        putRaw(empty, "");
        String cn = base + "\\cn.txt";
        putRaw(cn, "第一行\n第二行\n");

        // 判据 1：数字符
        System.out.println("判据1  countChar(a\\nb\\nc\\n, 'b')   → " + countChar(f1, 'b') + "   期望 1");
        System.out.println("判据2  countChar(aaa, 'a')         → " + countChar(f2, 'a') + "   期望 3");
        System.out.println("判据3  countChar(空文件, 'a')       → " + countChar(empty, 'a') + "   期望 0");
        System.out.println("判据4  countChar(中文两行, '行')    → " + countChar(cn, '行') + "   期望 2");

        // 判据 5：不存在要抛 RuntimeException("文件不存在")
        String msg;
        try {
            countChar(base + "\\nothing.txt", 'a');
            msg = "没抛异常";
        } catch (RuntimeException e) {
            msg = e.getMessage();
        }
        System.out.println("判据5  countChar(不存在)          → " + msg + "   期望 文件不存在");

        // 判据 6-10：比平均行长
        String g1 = base + "\\g1.txt";
        putRaw(g1, "ab\nabcd\nabcdef\n");
        String g2 = base + "\\g2.txt";
        putRaw(g2, "ab\ncd\n");
        String g3 = base + "\\g3.txt";
        putRaw(g3, "abc\n");
        String g4 = base + "\\g4.txt";
        putRaw(g4, "a\nb\nc\n");

        System.out.println("判据6  平均以上(2/4/6)            → " + countLongerThanAverage(g1) + "   期望 1");
        System.out.println("判据7  平均以上(2/2)              → " + countLongerThanAverage(g2) + "   期望 0");
        System.out.println("判据8  平均以上(3)                → " + countLongerThanAverage(g3) + "   期望 0");
        System.out.println("判据9  平均以上(1/1/1)            → " + countLongerThanAverage(g4) + "   期望 0");
        System.out.println("判据10 平均以上(空文件)           → " + countLongerThanAverage(empty) + "   期望 0");

        // 判据 11-14：写进去再读回来
        String h1 = base + "\\h1.txt";
        new File(h1).delete();
        System.out.println("判据11 写 \"a\\nb\\nc\"（原来不存在） → " + writeAndCount(h1, "a\nb\nc") + "   期望 3");

        String h2 = base + "\\h2.txt";
        putRaw(h2, "x\ny\nz\nw\n");
        System.out.println("判据12 写 \"z\"（原来 4 行）       → " + writeAndCount(h2, "z") + "   期望 1   文件 " + show(readLines(h2)));

        String h3 = base + "\\h3.txt";
        putRaw(h3, "x\ny\n");
        System.out.println("判据13 写 \"\"（空串）             → " + writeAndCount(h3, "") + "   期望 0   文件 " + show(readLines(h3)));

        String h4 = base + "\\h4.txt";
        putRaw(h4, "旧内容\n");
        System.out.println("判据14 写中文两行                 → " + writeAndCount(h4, "第一行\n第二行\n") + "   期望 2   文件 " + show(readLines(h4)));
    }
}
