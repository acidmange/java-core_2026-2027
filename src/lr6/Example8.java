package lr6;

public class Example8 {
    static void main(String[] args) {
        int[] numbers = {1, 3, 5, 10};

        System.out.printf("Average value: %.2f", Data.getAverage(numbers));
    }

    static class Data {
        static double getAverage(int[] numbers) {
            double sum = 0;

            for (int number : numbers) {
                sum += number;
            }

            return sum / numbers.length;
        }
    }
}