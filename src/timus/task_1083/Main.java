package timus.task_1083;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        int n = id.nextInt();
        String line = id.next();
        int amount = line.length();
        int result = 1;

        while (n > 0) {
            result *= n;
            n -= amount;
        }

        System.out.println(result);
    }
}
