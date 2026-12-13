package timus.task_1585;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        String[] names = {"Emperor Penguin", "Little Penguin",
                "Macaroni Penguin"};
        int[] count = new int[3];
        for (int i = 0; i < n; i++) {
            String name = in.nextLine();
            for (int j = 0; j < names.length; j++) {
                if (name.equals(names[j])) count[j]++;
            }
        }
        int max = 0;
        for (int i = 1; i < count.length; i++) {
            if (count[i] > count[max]) max = i;
        }
        System.out.println(names[max]);
    }
}
