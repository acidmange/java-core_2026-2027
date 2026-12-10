package lr7;

public class Example3 {

    public static void main(String[] args) {

        SuperClass obj1 = new SuperClass(10);
        SubClass obj2 = new SubClass(20, 'A');
        SubSubClass obj3 = new SubSubClass(30, 'B', "Java");

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);

        // Проверка работы методов
        obj1.setValues(100);
        obj2.setValues(200, 'C');
        obj3.setValues(300, 'D', "Hello");

        System.out.println(obj1);
        System.out.println(obj2);
        System.out.println(obj3);
    }

    static class SuperClass {

        public int number;

        SuperClass(int number) {
            this.number = number;
        }

        public void setValues(int number) {
            this.number = number;
        }

        @Override
        public String toString() {
            return getClass().getSimpleName() +
                    ": number = " + number;
        }
    }

    static class SubClass extends SuperClass {

        public char symbol;

        SubClass(int number, char symbol) {
            super(number);
            this.symbol = symbol;
        }

        public void setValues(int number, char symbol) {
            super.setValues(number);
            this.symbol = symbol;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", symbol = " + symbol;
        }
    }

    static class SubSubClass extends SubClass {

        public String text;

        SubSubClass(int number, char symbol, String text) {
            super(number, symbol);
            this.text = text;
        }

        public void setValues(int number, char symbol, String text) {
            super.setValues(number, symbol);
            this.text = text;
        }

        @Override
        public String toString() {
            return super.toString() +
                    ", text = " + text;
        }
    }
}