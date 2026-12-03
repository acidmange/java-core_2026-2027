package lr3;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число от 1 до 7");

        int num = in.nextInt();

        if (num < 1 || num > 7) {
            System.out.println("Некорректный ввод данных");
            return;
        }

        String day = switch (num) {
            case 1 -> "Понедельник";
            case 2 -> "Вторник";
            case 3 -> "Среда";
            case 4 -> "Четверг";
            case 5 -> "Пятница";
            case 6 -> "Суббота";
            default -> "Воскресенье";
        };

        System.out.printf("%d-м днём недели является %s", num, day);
        in.close();
    }
}
