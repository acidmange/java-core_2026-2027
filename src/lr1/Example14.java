package lr1;

import java.util.Scanner;

public class Example14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input number");
        double secondNum = in.nextDouble();
        double firstNum = secondNum - 1;
        double thirdNum = secondNum + 1;
        double sum = secondNum * 3;
        double fourthNum = sum * sum;

        System.out.printf("The numbers are: %s %s %s %s", format(firstNum), format(secondNum), format(thirdNum), format(fourthNum));
    }

    static String format(double number) {
        if (number % 1 == 0) {
            return String.format("%.0f", number);
        } else {
            return String.format("%s", number);
        }
    }
}
