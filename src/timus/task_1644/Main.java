package timus.task_1644;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int hungry = 2, satisfied = 10;
        for (int i = 0; i < n; i++) {
            int nuts = in.nextInt();
            String state = in.next();
            if (state.equals("hungry")) hungry = Math.max(hungry, nuts);
            else satisfied = Math.min(satisfied, nuts);
        }
        if (hungry >= satisfied) System.out.println("Inconsistent");
        else System.out.println(satisfied);
    }
}
