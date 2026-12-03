package timus.task_1025;

import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        int k = id.nextInt();
        int[] array = new int[k];

        for (int i = 0; i < array.length; i++) {
            array[i] = id.nextInt();
        }

        Arrays.sort(array);

        int result = 0;

        for (int i = 0; i < k / 2 + 1; i++) {
            result += array[i] / 2 + 1;
        }

        System.out.println(result);

        id.close();
    }
}