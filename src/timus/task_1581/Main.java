package timus.task_1581;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        int amount = id.nextInt() - 1;
        int current = id.nextInt();
        int counter = 1;

        for (int i = 0; i < amount; i++) {
            int newInt = id.nextInt();

            if (newInt == current) {
                counter++;
            } else {
                System.out.print(counter + " " + current + " ");
                current = newInt;
                counter = 1;
            }
        }

        System.out.println(counter + " " + current);

        id.close();
    }
}