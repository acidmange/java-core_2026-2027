package lr5;

public class Example1 {
    public static void main(String[] args) {
        Symbol obj = new Symbol(); // создание экземпляра класса Symbol

        obj.setSymbol('A'); // использование сеттера
        obj.showInfo(); // использование геттера
    }

    static class Symbol {
        private char symbol;

        public void setSymbol(char symbol) {
            this.symbol = symbol;
        }

        public int getSymbolCode() {
            return symbol;
        }

        public void showInfo() {
            System.out.println(symbol + " " + getSymbolCode());
        }
    }
}