package lr4;

public class Example1 {
    public static void main(String[] args) {
        int width = 23;
        int height = 11;
        char symbol = '\u25A0'; // символ для отрисовки границ

        for (int i = 0; i < height; i++) { // строка
            for (int j = 0; j < width; j++) { // столбец
                if (i == 0 || i == height - 1 ||
                        j == 0 || j == width - 1) { // если символ находится на грани прямоугольника
                    System.out.print(symbol + " ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}