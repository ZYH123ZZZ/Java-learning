// 复查卷 R14（2026-12-05，第 2 次复查）· 多流 try(...) 套哪层
// 覆盖：#14
//
// 闭卷。不许翻 第五周练习 / 以前的 checkR14*。
// 时间：40 分钟。
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C

import java.io.*;
import java.nio.charset.StandardCharsets;

public class R14 {

    // ===== 1. 两个输入流合并成一个输出 =====
    // 先读 a 的全部行，再读 b 的全部行，按顺序写进 out。
    // 三个资源都用 try-with-resources，一个 try 里写完。
    public static void merge(String pathA, String pathB, String outPath) throws IOException {
        try (BufferedReader br1 = new BufferedReader(new InputStreamReader(new FileInputStream(pathA), StandardCharsets.UTF_8));
             BufferedReader br2 = new BufferedReader(new InputStreamReader(new FileInputStream(pathB), StandardCharsets.UTF_8));
             BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outPath), StandardCharsets.UTF_8))
        ) {
            String line1;
            while ((line1 = br1.readLine()) != null) {
                bw.write(line1);
                bw.newLine();
            }
            String line2;
            while ((line2 = br2.readLine()) != null) {
                bw.write(line2);
                bw.newLine();
            }
        } catch (IOException e) {
            throw new IOException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ===== 2. 死循环在哪 =====
    //   try (BufferedReader br = new BufferedReader(new FileReader(f))) {
    //       String line = br.readLine();
    //       while (line != null) {
    //           System.out.println(line);
    //       }
    //   }
    //
    // 一行说出问题：line永远不会变
    //   你的答案：String line = br.readLine();这个要放到while条件里面

    // ===== 3. 套哪层 =====
    // 读 a 写到 out，中途 out 建失败。
    //   A:  try (in) { try (out) { ... } }
    //   B:  try (in; out) { ... }
    //
    // 两种写法在"out 建失败时 in 关不关"上有什么区别？三行内。
    //   你的答案：第一种不关 第二种关

    // ===== 4. 关的先后 =====
    //   try (BufferedReader br = new BufferedReader(new FileReader(f))) { ... }
    // 退出时先关谁，再关谁？为什么是这个顺序？
    //   你的答案：先关Buff 然后FileR 因为try里面的顺序 不这样关会留下没有关上的流//

    public static void main(String[] args) throws IOException {
         merge("a.txt", "b.txt", "out.txt");
    }
}
