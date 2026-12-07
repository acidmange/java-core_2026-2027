package lr6;

public class Example2 {
    static void main(String[] args) {
        Data.show();
        Data.show();
    }

    static class Data {
        private static int value = 0;

        static void show() {
            System.out.println(value);
            value++;
        }
    }
}