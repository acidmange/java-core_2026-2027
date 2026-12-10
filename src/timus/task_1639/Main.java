package timus.task_1639;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner id = new Scanner(System.in);

        int m = id.nextInt();
        int n = id.nextInt();

        int moves = m * n - 1;

        if (moves % 2 != 0) {
            System.out.println("[:=[first]");
        } else {
            System.out.println("[second]=:]");
        }
    }
}
