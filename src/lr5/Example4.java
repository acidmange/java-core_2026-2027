package lr5;

public class Example4 {
    public static void main(String[] args) {
        Data obj1 = new Data(12, 'A');
        Data obj2 = new Data(65.1267);

        obj1.showInfo();
        obj2.showInfo();
    }

    static class Data {
        private char symbol;
        private int number;

        public Data(int number, char symbol) {
            this.number = number;
            this.symbol = symbol;
        }

        public Data(double value) {
            symbol = (char) (int) value;
            number = (int) (value * 100) % 100;
        }

        public void showInfo() {
            System.out.println(symbol + " " + number);
        }
    }
}