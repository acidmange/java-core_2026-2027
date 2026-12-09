package lr7;

public class Example2 {

    public static void main(String[] args) {

        SuperClass obj1 = new SuperClass("Hello");

        System.out.println("Text length: " + obj1.getLength());

        SubClass obj2 = new SubClass(10, "Java");

        obj2.showInfo();

        obj2.setValues("Hello");
        obj2.showInfo();

        obj2.setValues(25);
        obj2.showInfo();

        obj2.setValues("World", 50);
        obj2.showInfo();

        obj2.setValues();
        obj2.showInfo();
    }

    static class SuperClass {

        private String text;

        SuperClass(String text) {
            this.text = text;
        }

        public void setValues(String text) {
            this.text = text;
        }

        public int getLength() {
            return text.length();
        }

        public String getText() {
            return text;
        }
    }

    static class SubClass extends SuperClass {

        public int number;

        SubClass(int number, String text) {
            super(text);
            this.number = number;
        }

        // Перегрузка: без параметров
        public void setValues() {
            super.setValues("");
            this.number = 0;
        }

        // Переопределение: текстовый параметр
        @Override
        public void setValues(String text) {
            super.setValues(text);
        }

        // Перегрузка: целочисленный параметр
        public void setValues(int number) {
            this.number = number;
        }

        // Перегрузка: два параметра
        public void setValues(String text, int number) {
            super.setValues(text);
            this.number = number;
        }

        public void showInfo() {
            System.out.printf(
                    "Text: \"%s\", Number: %d, Length: %d%n",
                    getText(), number, getLength()
            );
        }
    }
}