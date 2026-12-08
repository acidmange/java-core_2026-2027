package lr6;

import java.util.Arrays;

public class Example7 {
    static void main(String[] args) {
        char[] symbols = {'A', 'B', 'C', 'D'};

        int[] result = Data.getCodes(symbols);

        System.out.println(Arrays.toString(result));
    }

    static class Data {
        static int[] getCodes(char[] symbols) {
            int[] result = new int[symbols.length];

            for (int i = 0; i < symbols.length; i++) {
                result[i] = symbols[i];
            }

            return result;
        }
    }
}