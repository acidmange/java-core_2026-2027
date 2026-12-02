package timus.task_2012;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int amount = in.nextInt();
        int minutes = 45 * (12 - amount);

        String answer = "YES";

        if (minutes > 240) {
            answer = "NO";
        }
        System.out.println(answer);
    }
}
