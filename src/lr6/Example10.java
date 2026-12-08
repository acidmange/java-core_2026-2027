package lr6;

import java.util.Arrays;

public class Example10 {
    static void main(String[] args) {
        int[] result = Data.getMaxMin(5, 3, 10, 2, 7);

        System.out.println(Arrays.toString(result));
    }

    static class Data {
        static int[] getMaxMin(int... numbers) {
            int max = numbers[0];
            int min = numbers[0];

            for (int number : numbers) {
                if (number > max) {
                    max = number;
                }

                if (number < min) {
                    min = number;
                }
            }

            return new int[]{max, min};
        }
    }
}