package lr1;

import java.util.Scanner;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input today's day of the week");
        String day = in.nextLine();

        System.out.println("Input today's month");
        String month = in.nextLine();

        System.out.println("Input today's day of the month number");
        int datenum = in.nextInt();

        System.out.printf("Today is %d %s, %s\n", datenum, month, day);
        in.close();
    }
}
