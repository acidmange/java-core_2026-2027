package timus.task_2100;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int people = 2;
        for (int i = 0; i < n; i++) {
            String guest = in.next();
            people++;
            if (guest.endsWith("+one")) {
                people++;
            }
        }
        if (people == 13) {
            people++;
        }
        System.out.println(people * 100);
    }
}