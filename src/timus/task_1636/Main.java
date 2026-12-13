package timus.task_1636;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t1 = in.nextInt();
        int t2 = in.nextInt();
        int attempts = 0;
        for (int i = 0; i < 10; i++) {
            attempts += in.nextInt();
        }
        if (t2 - attempts * 20 < t1) {
            System.out.println("Dirty debug :(");
        } else {
            System.out.println("No chance.");
        }
    }
}
