package timus.task_2023;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        int position = 0;
        int steps = 0;
        for (int i = 0; i < n; i++) {
            char letter = in.nextLine().charAt(0);
            int next;
            if ("APOR".indexOf(letter) >= 0) {
                next = 0;
            } else if ("BMS".indexOf(letter) >= 0) {
                next = 1;
            } else {
                next = 2;
            }
            steps += Math.abs(next - position);
            position = next;
        }
        System.out.println(steps);
    }
}
