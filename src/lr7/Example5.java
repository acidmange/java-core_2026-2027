package lr7;

public class Example5 {

    public static void main(String[] args) {

        SuperClass obj1 = new SuperClass("Hello");
        SubClass1 obj2 = new SubClass1("Java", 10);
        SubClass2 obj3 = new SubClass2("World", 'A');

        // Проверка методов каждого класса
        obj1.showInfo();
        obj2.showInfo();
        obj3.showInfo();

        // Проверка полиморфизма
        SuperClass ref;

        ref = obj2;
        ref.showInfo();

        ref = obj3;
        ref.showInfo();
    }

    static class SuperClass {

        private String text;

        SuperClass(String text) {
            this.text = text;
        }

        public void showInfo() {
            System.out.println("Class: " +
                    getClass().getSimpleName());
            System.out.println("Text: " + text);
        }
    }

    static class SubClass1 extends SuperClass {

        protected int number;

        SubClass1(String text, int number) {
            super(text);
            this.number = number;
        }

        @Override
        public void showInfo() {
            super.showInfo();
            System.out.println("Number: " + number);
        }
    }

    static class SubClass2 extends SuperClass {

        protected char symbol;

        SubClass2(String text, char symbol) {
            super(text);
            this.symbol = symbol;
        }

        @Override
        public void showInfo() {
            super.showInfo();
            System.out.println("Symbol: " + symbol);
        }
    }
}