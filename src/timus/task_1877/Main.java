package timus.task_1877;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String firstLine = in.nextLine();
        String secondLine = in.nextLine();

        int firstNum = Integer.parseInt(firstLine);
        int secondNum = Integer.parseInt(secondLine);

        String answer = "no";

        if (isEven(firstNum) || !isEven(secondNum)) {
            answer = "yes";
        }

        System.out.println(answer);
        in.close();
    }

    static boolean isEven(int num) {
        return num % 10 % 2 == 0;
    }
}
