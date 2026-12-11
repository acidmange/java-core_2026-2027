package timus.task_1820;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);
        int n = id.nextInt();
        int k = id.nextInt();

        int minutes = (2 * n + k - 1) / k;
        System.out.println(Math.max(2, minutes));
    }
}
