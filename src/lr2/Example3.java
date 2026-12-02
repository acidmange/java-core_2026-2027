package lr2;
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Input a number");

        String prefix = "not ";
        int num = in.nextInt();

        if (num % 4 == 0 && num >= 10) {
            prefix = "";
        }
        System.out.printf("Your number does %smeet the specified criteria", prefix);
    }
}
