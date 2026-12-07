package timus.task_1197;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int amount = in.nextInt();

        for (int i = 0; i < amount; i++) {
            Knight knight = new Knight(in.next());
            System.out.println(knight.countMoves());
        }
    }

    static class Knight {
        private int x;
        private int y;

        public Knight(String position) {
            String letters = "abcdefgh";

            x = letters.indexOf(position.charAt(0)) + 1;
            y = position.charAt(1) - '0';
        }

        public int countMoves() {
            int count = 0;

            for (int i = -2; i <= 2; i++) {
                for (int j = -2; j <= 2; j++) {
                    if (Math.abs(i * j) == 2) {
                        int newX = x + i;
                        int newY = y + j;

                        if (newX >= 1 && newX <= 8 &&
                                newY >= 1 && newY <= 8) {
                            count++;
                        }
                    }
                }
            }

            return count;
        }
    }
}