package lr6;

import java.util.Scanner;

public class Example4 {
    static void main(String[] args) {
        Scanner id = new Scanner(System.in);
        System.out.println("Enter the number");

        int n = id.nextInt();
        System.out.println("The double factorial is:");
        System.out.println(Factorial.getResult(n));
    }

    static class Factorial {
        static int getResult(int n) {
            int result = 1;
            while (n > 0) {
                result *= n;
                n -= 2;
            }
            return result;
        }
    }
}
