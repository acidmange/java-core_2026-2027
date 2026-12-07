package timus.task_1493;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int value = in.nextInt();

        Ticket prev = new Ticket(value - 1);
        Ticket next = new Ticket(value + 1);
        if (prev.checkSum() || next.checkSum()) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    static class Ticket {
        private int ticket;

        public Ticket(int ticketNum) {
            ticket = ticketNum;
        }

        public boolean checkSum() {
            int num = ticket;
            int i = 0;
            int sum1 = 0, sum2 = 0;

            while (i < 6) {
                int value = num % 10;
                num /= 10;

                if (i < 3) {
                    sum1 += value;
                } else {
                    sum2 += value;
                }

                i++;
            }

            return sum1 == sum2;
        }
    }
}
