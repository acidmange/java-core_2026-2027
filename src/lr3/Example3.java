package lr3;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите название дня недели");

        String day = in.nextLine().trim().toLowerCase();

        int num = findDaySwitch(day);

        if (num == -1) {
            System.out.println("Некорректный ввод дня недели");
        } else {
            System.out.printf("Порядковый номер дня недели: %d%n", num);
        }

        in.close();
    }

    static int findDaySwitch(String day) {
        return switch (day) {
            case "понедельник" -> 1;
            case "вторник" -> 2;
            case "среда" -> 3;
            case "четверг" -> 4;
            case "пятница" -> 5;
            case "суббота" -> 6;
            case "воскресенье" -> 7;
            default -> -1;
        };
    }

    static int findDayIf(String day) {
        if (day.equals("понедельник")) {
            return 1;
        } else if (day.equals("вторник")) {
            return 2;
        } else if (day.equals("среда")) {
            return 3;
        } else if (day.equals("четверг")) {
            return 4;
        } else if (day.equals("пятница")) {
            return 5;
        } else if (day.equals("суббота")) {
            return 6;
        } else if (day.equals("воскресенье")) {
            return 7;
        } else {
            return -1;
        }
    }
}