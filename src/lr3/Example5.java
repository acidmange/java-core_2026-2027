package lr3;

import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите два целых числа");

        int a = in.nextInt();
        int b = in.nextInt();

        int min = Math.min(a, b);
        int max = Math.max(a, b);

        printNumbersFor(min, max);

        in.close();
    }

    public static void printNumbersFor(int min, int max) {
        for (int i = min; i <= max; i++) {
            System.out.print(i + " ");
        }
    }

    public static void printNumbersWhile(int min, int max) {
        int i = min;

        while (i <= max) {
            System.out.print(i + " ");
            i++;
        }
    }
}