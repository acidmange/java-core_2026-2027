package lr6;

import java.util.Scanner;

public class Example5 {
    static void main(String[] args) {
        Scanner id = new Scanner(System.in);
        System.out.println("Enter the number:");

        int n = id.nextInt();
        System.out.println("The sum of squares is:");
        System.out.println(Squares.getResult(n));
    }

    static class Squares {
        static int getResult(int n) {
            int result = 0;
            while (n > 0) {
                result += n * n;
                n--;
            }
            return result;
        }
    }
}