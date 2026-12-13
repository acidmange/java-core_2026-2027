package timus.task_1893;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String seat = in.next();
        int row = Integer.parseInt(seat.substring(0, seat.length() - 1));
        char letter = seat.charAt(seat.length() - 1);
        String windows;
        String aisles;
        if (row <= 2) {
            windows = "AD";
            aisles = "BC";
        } else if (row <= 20) {
            windows = "AF";
            aisles = "BCDE";
        } else {
            windows = "AK";
            aisles = "CDGH";
        }
        if (windows.indexOf(letter) >= 0) {
            System.out.println("window");
        } else if (aisles.indexOf(letter) >= 0) {
            System.out.println("aisle");
        } else {
            System.out.println("neither");
        }
    }
}
