package timus.task_1068;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);
        int n = id.nextInt();
        int sum = 0;

        for (int i = Math.min(1, n); i <= Math.max(1, n); i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
