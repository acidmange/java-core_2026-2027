package lr3;

public class Example9 {
    public static void main(String[] args) {
        int size = 10;
        char[] array = new char[size];

        int count = 0;

        for (char letter = 'A'; count < array.length; letter++) {
            if (letter != 'A' && letter != 'E' && letter != 'I') {
                array[count] = letter;
                count++;
            }
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
    }
}