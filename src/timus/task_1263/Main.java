package timus.task_1263;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int m = in.nextInt();
        int[] votes = new int[n];
        for (int i = 0; i < m; i++) {
            int candidate = in.nextInt();
            votes[candidate - 1]++;
        }
        for (int i = 0; i < n; i++) {
            double percent = 100.0 * votes[i] / m;
            System.out.printf(java.util.Locale.US,
                    "%.2f%%%n", percent);
        }
    }
}
