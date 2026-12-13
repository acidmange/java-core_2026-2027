package timus.task_1496;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String[] teams = new String[n];
        for (int i = 0; i < n; i++) {
            teams[i] = in.next();
            int count = 0;
            for (int j = 0; j < i; j++) {
                if (teams[i].equals(teams[j])) count++;
            }
            if (count == 1) {
                System.out.println(teams[i]);
            }
        }
    }
}
