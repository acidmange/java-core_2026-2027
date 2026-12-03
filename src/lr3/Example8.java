package lr3;

public class Example8 {
    public static void main(String[] args) {
        int size = 10;
        char[] array = new char[size];

        for (int i = 0; i < array.length; i++) {
            array[i] = (char) ('a' + i * 2);
        }

        System.out.println("Массив в прямом порядке:");

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
        System.out.println("Массив в обратном порядке:");

        for (int i = array.length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
    }
}