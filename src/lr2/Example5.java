package lr2;
import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input a number");

        int num = in.nextInt();
        int thousands = num / 1000 % 10;

        System.out.printf("The value of the thousands digit of this number is equal %d", thousands);
    }
}
