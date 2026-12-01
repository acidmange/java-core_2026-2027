package lr1;

import java.util.Scanner;

public class Example13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter first number");
        double firstNum = in.nextDouble();

        System.out.println("Enter second number");
        double secondNum = in.nextDouble();

        double sum = firstNum + secondNum;

        if (sum % 1 == 0) {
            System.out.printf("The sum is %.0f", sum);
        } else {
            System.out.printf("The sum is %s", sum);
        }
    }
}
