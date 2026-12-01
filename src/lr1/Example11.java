package lr1;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;

public class Example11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input your name");
        String name = in.nextLine();

        System.out.println("Input your birthday in format year-month-day");
        String birthday = in.nextLine();
        LocalDate birthdate = LocalDate.parse(birthday);
        LocalDate today = LocalDate.now();
        int age = Period.between(birthdate, today).getYears();

        System.out.printf("%s, your age is %d", name, age);

        in.close();
    }
}
