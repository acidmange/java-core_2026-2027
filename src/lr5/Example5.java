package lr5;

public class Example5 {
    public static void main(String[] args) {
        Number num = new Number(150);

        System.out.println(num.getNumber());

        num.setNumber(50);
        System.out.println(num.getNumber());

        num.setNumber();
        System.out.println(num.getNumber());
    }

    static class Number {
        private int number;

        public Number() {
            setNumber();
        }

        public Number(int number) {
            setNumber(number);
        }

        public void setNumber() {
            this.number = 0;
        }

        public void setNumber(int number) {
            if (number > 100) {
                this.number = 100;
            } else {
                this.number = number;
            }
        }

        public int getNumber() {
            return number;
        }
    }
}