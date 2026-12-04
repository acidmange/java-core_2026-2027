package lr5;

public class Example3 {
    public static void main(String[] args) {
        Numbers obj1 = new Numbers();
        Numbers obj2 = new Numbers(10);
        Numbers obj3 = new Numbers(10, 20);

        obj1.showInfo();
        obj2.showInfo();
        obj3.showInfo();
    }

    static class Numbers {
        private int first;
        private int second;

        public Numbers() {
            first = 0;
            second = 0;
        }

        public Numbers(int first) {
            this.first = first;
            second = 0;
        }

        public Numbers(int first, int second) {
            this.first = first;
            this.second = second;
        }

        public void showInfo() {
            System.out.println(first + " " + second);
        }
    }
}