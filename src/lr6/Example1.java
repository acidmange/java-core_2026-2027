package lr6;

public class Example1 {
    static void main(String[] args) {
        Data obj = new Data();

        obj.setValues('a');
        obj.setValues("Haha");
        obj.showInfo();

        obj.setValues(new char[]{'b'});
        obj.showInfo();

        obj.setValues(new char[]{'c', 'd'});
        obj.showInfo();
    }

    static class Data {
        private char symb;
        private String str;

        public void setValues(char value) {
            symb = value;
        }

        public void setValues(String value) {
            str = value;
        }

        public void setValues(char[] symbValues) {
            if (symbValues.length == 1) {
                setValues(symbValues[0]);
            } else if (symbValues.length > 1) {
                setValues(new String(symbValues));
            }
        }

        public void showInfo() {
            System.out.println("Symbol: " + symb);
            System.out.println("Text: " + str);
        }
    }
}