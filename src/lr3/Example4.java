package lr3;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел Фибоначчи");
        int count = in.nextInt();

        if (count < 1 || count > 92) {
            System.out.println("Некорректный ввод данных");
            in.close();
            return;
        }

        fibonacciFor(count);

        in.close();
    }

    public static void fibonacciFor(int count) {
        long a = 1;
        long b = 1;

        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");

            long next = a + b;
            a = b;
            b = next;
        }
    }

    public static void fibonacciWhile(int count) {
        long a = 1;
        long b = 1;
        int i = 0;

        while (i < count) {
            System.out.print(a + " ");

            long next = a + b;
            a = b;
            b = next;

            i++;
        }
    }
}