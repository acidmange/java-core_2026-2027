package lr8;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Example8 {

    static void printText(InputStream input) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
            int symbol;
            while ((symbol = reader.read()) != -1) {
                System.out.print((char) symbol);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Файл:");
        printText(new FileInputStream(LabFiles.TEXT));
        System.out.println("Страница:");
        try {
            printText(LabFiles.page(args).getInputStream());
        } catch (IOException e) {
            System.out.println("Ошибка чтения страницы: " + e.getMessage());
        }
        System.out.println("Массив:");
        byte[] bytes = "Ява".getBytes(StandardCharsets.UTF_8);
        printText(new ByteArrayInputStream(bytes));
    }
}
