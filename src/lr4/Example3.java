package lr4;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите ширину и высоту прямоугольника");

        int width = in.nextInt();
        int height = in.nextInt();

        int[][] array = new int[height][width];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i == 0 || i == height - 1 ||
                        j == 0 || j == width - 1) {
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