package lr4;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите длину равнобедренной стороны треугольника");

        int size = in.nextInt();
        char symbol = '\u25A0';

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (j == 0 || j == i || i == size - 1) {
                    System.out.print(symbol + " ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}