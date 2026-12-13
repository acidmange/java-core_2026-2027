package timus.task_1991;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        int unused = 0;
        int survived = 0;
        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            if (a > k) {
                unused += a - k;
            } else {
                survived += k - a;
            }
        }
        System.out.println(unused + " " + survived);
    }
}