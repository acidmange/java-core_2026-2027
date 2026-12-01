package lr1;

import java.util.Scanner;

public class Example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input Surname");
        String surname = in.nextLine();

        System.out.println("Input Name");
        String name = in.nextLine();

        System.out.println("Input Middle Name");
        String midname = in.nextLine();
        in.close();

        System.out.printf("Hello %s %s %s\n", surname, name, midname);
    }
}
