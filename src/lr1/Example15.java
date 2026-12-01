package lr1;

import java.util.Scanner;

public class Example15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input first number");
        double firstNum = in.nextDouble();

        System.out.println("Input second number");
        double secondNum = in.nextDouble();

        double sum = firstNum + secondNum;
        double dif = firstNum - secondNum;

        System.out.printf("The sum is %s and the difference is %s", format(sum), format(dif));
    }

    static String format(double number) {
        if (number % 1 == 0) {
            return String.format("%.0f", number);
        } else {
            return String.format("%s", number);
        }
    }
}
