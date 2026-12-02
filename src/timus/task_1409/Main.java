package timus.task_1409;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int Garry = in.nextInt();
        int Larry = in.nextInt();

        System.out.printf("%d %d", Larry - 1, Garry - 1);
    }
}
