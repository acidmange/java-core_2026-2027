package lr6;

import java.util.Arrays;

public class Example6 {
    static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        int[] result = Data.getArray(numbers, 3);
        int[] result2 = Data.getArray(numbers, 10);

        System.out.println(Arrays.toString(result));
        System.out.println(Arrays.toString(result2));
    }

    static class Data {
        static int[] getArray(int[] numbers, int n) {
            if (n > numbers.length) {
                n = numbers.length;
            }

            int[] result = new int[n];

            for (int i = 0; i < n; i++) {
                result[i] = numbers[i];
            }

            return result;
        }
    }
}