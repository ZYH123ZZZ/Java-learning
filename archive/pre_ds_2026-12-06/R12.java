// 复查卷 R12（2026-12-05，第 2 次复查）· 字节流 copy
// 覆盖：#12
//
// 闭卷。不许翻 第五周练习 文件IO / 以前的 checkR12*。
// 时间：40 分钟。
// 判档：零提示全卷过 = A；有错、提示一次后改对 = B；主线写不出 = C

import java.io.*;
import java.nio.charset.StandardCharsets;

import static java.lang.System.out;

public class R12 {

    // ===== 1. 写一个 copy =====
    // 把 src 的字节全部写到 dst。用 FileInputStream / FileOutputStream，带 buffer。
    // 方法签名不许改。
    public static void copy(File src, File dst) throws IOException {
        try (FileInputStream in = new FileInputStream(src);
                FileOutputStream out = new FileOutputStream(dst)) {

            int n;
            byte[] buf = new byte[1024];
            while ((n = in.read(buf)) != -1) {
                if (n == 1024) {
                    for (byte b : buf) {
                        out.write(b);
                    }
                } else {
                    for (int i = 0; i < n; i++) {
                        out.write(buf[i]);
                    }
                }
            }
        }
    }

    // ===== 2. read 的返回值 =====
    // 下面三句，各自有问题吗？不对的在后面写一行改法。
    //
    //   a. int n = in.read();                读到文件末尾时返回什么？
    //   b. byte[] b = new byte[1024];
    //      in.read(b);
    //      out.write(b);                     有问题吗？
    //   c. while (in.read() != -1) { }        这段在做什么？会漏字节吗？
    //
    //   你的答案：
    //     a)返回-1
    //     b)有 应该遍历写入 具体问题我不太清楚
    //     c)这是在给读取设限 读完自动出循环 不会

    // ===== 3. 找错 =====
    //   FileInputStream in = new FileInputStream(src);
    //   FileOutputStream out = new FileOutputStream(dst);
    //   byte[] buf = new byte[1024];
    //   while (in.read(buf) != -1) {
    //       out.write(buf);
    //   }
    //   in.close();
    //   out.close();
    //
    // 至少两处问题，一条一行写出来：
    //   1)out直接写buf 如果文件在1024中间已经读完了 后面全是0 会一并写入
    //   2)没有接住in.read 没法解决问题1

    // ===== 4. 边界 =====
    // src 是空文件，走一遍 copy 会不会出事？写出判断和理由，两行以内。
    //   你的答案：按照我的写法会清空 dst 文件

    public static void main(String[] args) throws IOException {
        // copy(new File("a.bin"), new File("b.bin"));
    }
}
