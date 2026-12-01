package lr1;

import java.util.Scanner;

public class Example9 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input today's month name");
        String monthname = in.nextLine();

        System.out.println("Input amount of days in this month");
        int days = in.nextInt();

        System.out.printf("There are %d days in %s\n", days, monthname);
        in.close();
    }
}
