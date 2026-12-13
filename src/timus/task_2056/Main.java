package timus.task_2056;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int sum = 0;
        int threes = 0;
        for (int i = 0; i < n; i++) {
            int grade = in.nextInt();
            sum += grade;
            if (grade == 3) threes++;
        }
        double average = (double) sum / n;
        if (threes > 0) {
            System.out.println("None");
        } else if (average == 5) {
            System.out.println("Named");
        } else if (average >= 4.5) {
            System.out.println("High");
        } else {
            System.out.println("Common");
        }
    }
}
