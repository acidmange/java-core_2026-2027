package timus.task_1787;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        int k = id.nextInt();
        int n = id.nextInt();
        int result = 0;

        for (int i = 0; i < n; i++) {
            result += id.nextInt();
            result -= k;

            if (result < 0) {
                result = 0;
            }
        }

        System.out.println(result);

        id.close();
    }
}