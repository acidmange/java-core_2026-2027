package timus.task_1567;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
        int cost = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                cost += (c - 'a') % 3 + 1;
            } else if (c == ',') {
                cost += 2;
            } else if (c == '!') {
                cost += 3;
            } else {
                cost++;
            }
        }
        System.out.println(cost);
    }
}
