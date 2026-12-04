package lr5;

public class Example2 {
    public static void main(String[] args) {
        SymbolRange obj = new SymbolRange('A', 'D');

        obj.showSymbols();
    }

    static class SymbolRange {
        private char first;
        private char second;

        public SymbolRange(char first, char second) {
            this.first = first;
            this.second = second;
        }

        public String showSymbols() {
            int start = Math.min(first, second);
            int end = Math.max(first, second);

            String result = "";

            for (int i = start; i <= end; i++) {
                result += (char) i;
            }

            System.out.println(result);

            return result;
        }
    }
}