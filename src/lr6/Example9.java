package lr6;

import java.util.Arrays;

public class Example9 {
    static void main(String[] args) {
        char[] symbols = {'A', 'B', 'C', 'D', 'E'};

        System.out.println(Arrays.toString(symbols));

        Data.reverseArray(symbols);

        System.out.println(Arrays.toString(symbols));
    }

    static class Data {
        static void reverseArray(char[] symbols) {
            for (int i = 0; i < symbols.length / 2; i++) {
                char temp = symbols[i];
                symbols[i] = symbols[symbols.length - 1 - i];
                symbols[symbols.length - 1 - i] = temp;
            }
        }
    }
}