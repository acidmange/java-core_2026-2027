package timus.task_2001;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        int a1 = id.nextInt();
        int b1 = id.nextInt();

        int a2 = id.nextInt();
        int b2 = id.nextInt();

        int a3 = id.nextInt();
        int b3 = id.nextInt();

        int[] result = getResult(a1, b1, a3, b2);

        System.out.println(result[0] + " " + result[1]);
    }

    static int[] getResult(int a1, int b1, int a3, int b2) {
        return new int[]{a1 - a3, b1 - b2};
    }
}
