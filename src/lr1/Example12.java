package lr1;

import java.util.Scanner;
import java.time.LocalDate;

public class Example12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LocalDate now = LocalDate.now();

        System.out.println("Input your age");
        int age = in.nextInt();
        int birthyear = now.getYear() - age;

        if (now.getDayOfYear() == now.lengthOfYear()) {
            System.out.printf("You were born in %d", birthyear);
        } else {
            System.out.printf("You were born in %d or in %d", birthyear, birthyear - 1);
        }

        in.close();
    }
}
