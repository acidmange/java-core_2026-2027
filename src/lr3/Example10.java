package lr3;

import java.util.Arrays;
import java.util.Random;

public class Example10 {
    public static void main(String[] args) {
        int size = 10;
        int[] array = new int[size];
        Random random = new Random();

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(200);
        }

        System.out.println("Исходный массив:");
        System.out.println(Arrays.toString(array));

        Arrays.sort(array);

        for (int i = 0; i < array.length / 2; i++) {
            int j = array.length - 1 - i;

            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }

        System.out.println("Отсортированный массив:");
        System.out.println(Arrays.toString(array));
    }
}