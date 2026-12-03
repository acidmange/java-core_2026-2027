package lr4;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите размер треугольника");

        int size = in.nextInt();
        int[][] array = new int[size][size];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (j == 0 || j == i || i == size - 1) {
                    array[i][j] = 2;
                    System.out.print(array[i][j] + " ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        in.close();
    }
}