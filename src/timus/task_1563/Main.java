package timus.task_1563;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.nextLine();
        String[] shops = new String[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            shops[i] = in.nextLine();
            for (int j = 0; j < i; j++) {
                if (shops[i].equals(shops[j])) {
                    count++;
                    break;
                }
            }
        }
        System.out.println(count);
    }
}
