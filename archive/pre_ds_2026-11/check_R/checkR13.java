// 题 R13 —— 复习账 #13 第 2 次（到期 2026-11-28）
// 逐块比较两个文件
//
// 要求
//   1. 一次只读一块，块大小固定 BLOCK = 8192，不许把整个文件一次读进内存
//   2. 两个文件都要读到末尾才能返回 true；任何一处不同立刻返回 false
//   3. 只改 sameFile 的方法体，别的都不许动
//
// 禁
//   Files.*、readAllBytes、Arrays.equals、Arrays.copyOf、skip()、Stream
//   只能自己一个字节一个字节地比
//
// 允许
//   FileInputStream / FileOutputStream / byte[] / read() / close()
//
// ==================================================================
// 三问（写完再答，写在文件末尾的答格里）
//   ① bufA.equals(bufB) 得到的结果永远是 false —— 就算两个文件内容
//      一模一样。为什么？
//   ② 如果 while 的条件只看 A（while ((nA = inA.read(bufA)) != -1)），
//      判据 3（"hello" 和 "hello world" 比）会返回什么？为什么？
//   ③ 一个 FileInputStream 调过 close() 以后，再调它的 read(buf) 会怎样？
//  因为equals不能用来比数组 细节什么的我就不知道了
//  会返回true 因为判据是A与B一起决定的 这个while只让A决定 A跑完之后B后面剩下的没有比 直接扔了（其实也没法比 因为A没那么长）
//  炸
// ==================================================================

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class checkR13 {

    static final int BLOCK = 8192;

    // ---------------------------------------------------------------
    // 把 a 和 b 逐块比。完全一样返回 true，任何一处不同返回 false。
    // ---------------------------------------------------------------
    static boolean sameFile(File a, File b) throws IOException {

        try (FileInputStream ina = new FileInputStream(a);
             FileInputStream inb = new FileInputStream(b)){
            byte[] bufa = new byte[BLOCK];
            byte[] bufb = new byte[BLOCK];
            while (true) {
                int ia = ina.read(bufa);
                int ib = inb.read(bufb);
                if (ia == -1 && ib == -1) {
                    break;
                } else if (ia != ib) {
                    return false;
                }

                for (int i = 0; i < ia; i++) {
                    if (bufa[i] != bufb[i]) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }


        return true;
    }

    // ---------------------------------------------------------------
    // 下面全部是判据和造数据，不许动
    // ---------------------------------------------------------------

    static File make(File dir, String name, byte[] data) throws IOException {
        File f = new File(dir, name);
        try (FileOutputStream out = new FileOutputStream(f)) {
            out.write(data);
        }
        return f;
    }

    static byte[] bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] longData(int n, int markPos, byte markValue) {
        byte[] d = new byte[n];
        for (int i = 0; i < n; i++) {
            d[i] = (byte) ('a' + i % 26);
        }
        if (markPos >= 0 && markPos < n) {
            d[markPos] = markValue;
        }
        return d;
    }

    public static void main(String[] args) throws IOException {
        File dir = new File(System.getProperty("java.io.tmpdir"), "r13test");
        dir.mkdirs();

        int pass = 0;
        int total = 0;

        // 判据 1：内容相同的小文件
        total++;
        File a1 = make(dir, "a1.txt", bytes("hello"));
        File b1 = make(dir, "b1.txt", bytes("hello"));
        boolean r1 = sameFile(a1, b1);
        print(1, "hello vs hello", r1, true);
        if (r1 == true) pass++;

        // 判据 2：长度相同、内容不同
        total++;
        File a2 = make(dir, "a2.txt", bytes("hello"));
        File b2 = make(dir, "b2.txt", bytes("hellp"));
        boolean r2 = sameFile(a2, b2);
        print(2, "hello vs hellp", r2, false);
        if (r2 == false) pass++;

        // 判据 3：前缀相同、长度不同
        total++;
        File a3 = make(dir, "a3.txt", bytes("hello"));
        File b3 = make(dir, "b3.txt", bytes("hello world"));
        boolean r3 = sameFile(a3, b3);
        print(3, "hello vs hello world", r3, false);
        if (r3 == false) pass++;

        // 判据 4：两个空文件
        total++;
        File a4 = make(dir, "a4.txt", new byte[0]);
        File b4 = make(dir, "b4.txt", new byte[0]);
        boolean r4 = sameFile(a4, b4);
        print(4, "空 vs 空", r4, true);
        if (r4 == true) pass++;

        // 判据 5：空 vs 非空
        total++;
        File a5 = make(dir, "a5.txt", new byte[0]);
        File b5 = make(dir, "b5.txt", bytes("x"));
        boolean r5 = sameFile(a5, b5);
        print(5, "空 vs x", r5, false);
        if (r5 == false) pass++;

        // 判据 6：跨块，最后一块里有一个字节不同
        total++;
        byte[] big = longData(10000, -1, (byte) 0);
        byte[] bigBad = longData(10000, 9999, (byte) 'Z');
        File a6 = make(dir, "a6.bin", big);
        File b6 = make(dir, "b6.bin", bigBad);
        boolean r6 = sameFile(a6, b6);
        print(6, "10000字节 vs 同长度末尾改1字节", r6, false);
        if (r6 == false) pass++;

        // 判据 7：跨块、内容全同
        total++;
        File a7 = make(dir, "a7.bin", big);
        File b7 = make(dir, "b7.bin", big);
        boolean r7 = sameFile(a7, b7);
        print(7, "10000字节 vs 10000字节（全同）", r7, true);
        if (r7 == true) pass++;

        // 判据 8：跨块、前 10000 字节全同，B 多 1 字节
        total++;
        byte[] bigPlus = longData(10001, -1, (byte) 0);
        File a8 = make(dir, "a8.bin", big);
        File b8 = make(dir, "b8.bin", bigPlus);
        boolean r8 = sameFile(a8, b8);
        print(8, "10000字节 vs 10001字节（前10000全同）", r8, false);
        if (r8 == false) pass++;

        System.out.println();
        System.out.println("你过了 " + pass + " / " + total + " 条");

        // 清掉这次造的数据
        File[] fs = dir.listFiles();
        if (fs != null) {
            for (File f : fs) {
                f.delete();
            }
        }
        dir.delete();
    }

    static void print(int no, String name, boolean got, boolean want) {
        System.out.println("判据" + no + " " + name + "  → 你得到 [" + got + "]  期望 [" + want + "]"
                + (got == want ? "   ✓" : "   ✗"));
    }
}

// ==================================================================
// 三问答案
//
// ①
//
// ②
//
// ③
//
// ==================================================================
