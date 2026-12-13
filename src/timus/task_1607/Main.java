package timus.task_1607;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt(), b = in.nextInt();
        int c = in.nextInt(), d = in.nextInt();
        while (a < c) {
            a = Math.min(c, a + b);
            if (a == c) break;
            c = Math.max(a, c - d);
        }
        System.out.println(a);
    }
}
