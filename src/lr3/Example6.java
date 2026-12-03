package lr3;

import java.util.Scanner;

public class Example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел");
        int count = in.nextInt();

        if (count < 1) {
            System.out.println("Некорректный ввод данных");
            in.close();
            return;
        }

        sumFor(count);

        in.close();
    }

    public static void sumFor(int count) {
        int sum = 0;
        int ind = 0;

        for (int num = 1; ind < count; num++) {
            if (num % 5 == 2 || num % 3 == 1) {
                System.out.print(num + " ");
                sum += num;
                ind++;
            }
        }

        System.out.println("\nСумма чисел: " + sum);
    }

    public static void sumWhile(int count) {
        int sum = 0;
        int num = 1;
        int ind = 0;

        while (ind < count) {
            if (num % 5 == 2 || num % 3 == 1) {
                System.out.print(num + " ");
                sum += num;
                ind++;
            }

            num++;
        }

        System.out.println("\nСумма чисел: " + sum);
    }
}