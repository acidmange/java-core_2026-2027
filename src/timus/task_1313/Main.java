package timus.task_1313;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner id = new Scanner(System.in);

        int n = id.nextInt();

        int[][] matrix = new int[n][n];

        // Заполнение массива
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = id.nextInt();
            }
        }

        StringBuilder result = new StringBuilder();

        // Перебор диагоналей
        for (int d = 0; d < 2 * n - 1; d++) {

            // Перебор строк снизу вверх
            for (int i = n - 1; i >= 0; i--) {

                int j = d - i;

                // Проверка границ массива
                if (j >= 0 && j < n) {
                    result.append(matrix[i][j]).append(" ");
                }
            }
        }

        System.out.println(result.toString().trim());
    }
}