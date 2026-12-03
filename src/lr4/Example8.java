package lr4;

import java.util.Scanner;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст для шифрования");
        String text = in.nextLine();

        System.out.println("Введите ключ");
        int shift = in.nextInt();
        in.nextLine();

        String encrypted = encrypt(text, shift);

        System.out.println("Текст после преобразования: " + encrypted);
        System.out.println("Выполнить обратное преобразование? (y/n)");

        String answer = in.nextLine();

        switch (answer) {
            case "y" -> System.out.println(
                    "Текст после обратного преобразования: " +
                            encrypt(encrypted, -shift));
            case "n" -> System.out.println("До свидания!");
            default -> System.out.println("Введите корректный ответ");
        }

        in.close();
    }

    static String encrypt(String text, int shift) {
        char[] array = text.toCharArray();

        for (int i = 0; i < array.length; i++) {
            array[i] = (char) (array[i] + shift);
        }

        return new String(array);
    }
}