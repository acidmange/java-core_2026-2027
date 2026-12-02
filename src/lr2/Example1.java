package lr2;
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input a number");

        String prefix;
        int num = in.nextInt();
        if (num % 3 == 0) {
            prefix = "";
        } else {
            prefix = "not ";
        }
        System.out.printf("Your number is %sdividible by 3", prefix);
    }
}
