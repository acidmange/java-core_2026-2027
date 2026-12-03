package lr3;

import java.util.Scanner;

public class Example7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите количество чисел");

        int amount;

        if (!in.hasNextInt() || (amount = in.nextInt()) <= 0) {
            System.out.println("Некорректный ввод данных");
            in.close();
            return;
        }

        int[] array = createArrayFor(amount);

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
        in.close();
    }

    static int[] createArrayFor(int num) {
        int[] array = new int[num];

        for (int i = 0; i < array.length; i++) {
            array[i] = i * 5 + 2;
        }

        return array;
    }

    static int[] createArrayWhile(int num) {
        int[] array = new int[num];
        int i = 0;

        while (i < array.length) {
            array[i] = i * 5 + 2;
            i++;
        }

        return array;
    }
}