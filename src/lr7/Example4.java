package lr7;

public class Example4 {

    public static void main(String[] args) {

        SuperClass obj1 = new SuperClass('A');
        SubClass obj2 = new SubClass('B', "Java");
        SubSubClass obj3 = new SubSubClass('C', "Hello", 100);

        // Создание копий объектов
        SuperClass copy1 = new SuperClass(obj1);
        SubClass copy2 = new SubClass(obj2);
        SubSubClass copy3 = new SubSubClass(obj3);

        System.out.println("Original: " + obj1);
        System.out.println("Copy: " + copy1);

        System.out.println("Original: " + obj2);
        System.out.println("Copy: " + copy2);

        System.out.println("Original: " + obj3);
        System.out.println("Copy: " + copy3);

        // Проверка независимости копии от оригинала
        copy3.number = 200;

        System.out.println("Original: " + obj3);
        System.out.println("Modified copy: " + copy3);
    }

    static class SuperClass {

        public char symbol;

        // Обычный конструктор
        SuperClass(char symbol) {
            this.symbol = symbol;
        }

        // Конструктор копирования
        SuperClass(SuperClass obj) {
            this.symbol = obj.symbol;
        }

        @Override
        public String toString() {
            return getClass().getSimpleName() +
                    ": symbol = " + symbol;
        }
    }

    static class SubClass extends SuperClass {

        public String text;

        // Обычный конструктор
        SubClass(char symbol, String text) {
            super(symbol);
            this.text = text;
        }

        // Конструктор копирования
        SubClass(SubClass obj) {
            super(obj);
            this.text = obj.text;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", text = " + text;
        }
    }

    static class SubSubClass extends SubClass {

        public int number;

        // Обычный конструктор
        SubSubClass(char symbol, String text, int number) {
            super(symbol, text);
            this.number = number;
        }

        // Конструктор копирования
        SubSubClass(SubSubClass obj) {
            super(obj);
            this.number = obj.number;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", number = " + number;
        }
    }
}