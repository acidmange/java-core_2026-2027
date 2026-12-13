package timus.task_1545;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = in.next();
        }
        char letter = in.next().charAt(0);
        for (String word : words) {
            if (word.charAt(0) == letter) {
                System.out.println(word);
            }
        }
    }
}
