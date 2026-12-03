package lr4;

import java.util.Scanner;
import java.util.Random;

public class Example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Введите количество строк и столбцов массива");

        int rows = in.nextInt();
        int columns = in.nextInt();

        int[][] array = new int[rows][columns];
        int[][] newArray = new int[rows - 1][columns - 1];

        System.out.println("Исходный массив:");

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = random.nextInt(10);
                System.out.print(array[i][j] + " ");
            }

            System.out.println();
        }

        int deletedRow = random.nextInt(rows);
        int deletedColumn = random.nextInt(columns);

        System.out.println("Индекс удаляемой строки: " + deletedRow);
        System.out.println("Индекс удаляемого столбца: " + deletedColumn);
        System.out.println("Массив после удаления:");

        int newRow = 0;

        for (int i = 0; i < array.length; i++) {
            if (i == deletedRow) {
                continue;
            }

            int newColumn = 0;

            for (int j = 0; j < array[i].length; j++) {
                if (j == deletedColumn) {
                    continue;
                }

                newArray[newRow][newColumn] = array[i][j];
                System.out.print(newArray[newRow][newColumn] + " ");

                newColumn++;
            }

            newRow++;
            System.out.println();
        }

        in.close();
    }
}