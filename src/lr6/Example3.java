package lr6;

public class Example3 {
    static void main (String[] args) {
        int[] values = new int[] {1, 3, 5, 10};

        System.out.printf("Max value of 1, 3, 5, 10: %d%n", Data.getMax(values));
        System.out.printf("Min value of 1, 3, 5, 10: %d%n", Data.getMin(values));
        System.out.printf("Average value of 1, 3, 5, 10: %.2f%n", Data.getAverage(values));
    }

    static class Data {
        static int getMax(int... numbers) {
            int max = numbers[0];
            for (int number : numbers) {
                if (max < number) {
                    max = number;
                }
            }
            return max;
        }

        static int getMin(int... numbers) {
            int min = numbers[0];
            for (int number : numbers) {
                if (min > number) {
                    min = number;
                }
            }
            return min;
        }

        static double getAverage(int... numbers) {
            int sum = 0;
            for (int number : numbers) {
                sum += number;
            }
            return (double) sum / numbers.length;
        }
    }
}
