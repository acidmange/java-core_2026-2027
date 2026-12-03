package lr4;

import java.util.Scanner;
import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Введите количество строк и столбцов массива");

        int rows = in.nextInt();
        int columns = in.nextInt();

        int[][] array = new int[rows][columns];
        int[][] resultArr = new int[columns][rows];

        System.out.println("Исходный массив:");

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = random.nextInt(10);
                System.out.print(array[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("Итоговый массив:");

        for (int i = 0; i < resultArr.length; i++) {
            for (int j = 0; j < resultArr[i].length; j++) {
                resultArr[i][j] = array[j][i];
                System.out.print(resultArr[i][j] + " ");
            }

            System.out.println();
        }

        in.close();
    }
}