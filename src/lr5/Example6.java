package lr5;

public class Example6 {
    public static void main(String[] args) {
        Numbers obj = new Numbers(5, 2);

        obj.setValues(9);
        obj.printNumbers();

        obj.setValues(0, 20);
        obj.printNumbers();

        Numbers obj2 = new Numbers(5);
        obj2.printNumbers();
    }

    static class Numbers {
        private int max;
        private int min;

        public Numbers(int num) {
            max = num;
            min = num;
        }

        public Numbers(int num1, int num2) {
            max = Math.max(num1, num2);
            min = Math.min(num1, num2);
        }

        public void setValues(int num) {
            max = Math.max(max, num);
            min = Math.min(min, num);
        }

        public void setValues(int a, int b) {
            setValues(a);
            setValues(b);
        }

        public void printNumbers() {
            System.out.println(min + " " + max);
        }
    }
}
