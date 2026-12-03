package lr3;

import java.util.Scanner;
import java.util.Random;

public class Example1 {
    public static void main(String[] args) {
        Scanner id = new Scanner(System.in);

        System.out.println("Введите размер массива");
        int size = id.nextInt();

        if (size <= 0) {
            System.out.println("Размер массива должен быть больше нуля");
            return;
        }

        System.out.println("Размер массива равен " + size);

        int[] nums = new int[size];
        Random random = new Random();

        for (int i = 0; i < nums.length; i++) {
            nums[i] = random.nextInt(200);
            System.out.println("Элемент массива [" + i + "] = " + nums[i]);
        }

        int min = nums[0];
        int[] mins = new int[size];
        int count = 1;
        mins[0] = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
                count = 0;
            }

            if (nums[i] == min) {
                mins[count] = i;
                count++;
            }
        }

        System.out.println("Минимальное значение: " + min);
        System.out.print("Индексы минимальных элементов: ");

        for (int i = 0; i < count; i++) {
            System.out.print(mins[i]);

            if (i < count - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
        id.close();
    }
}