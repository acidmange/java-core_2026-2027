package lr8;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class Example2 {

    static void printBytes(InputStream input) throws IOException {
        int value;
        while ((value = input.read()) != -1) {
            System.out.print((char) value);
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Файл:");
        try (InputStream input = new FileInputStream(LabFiles.TEXT)) {
            printBytes(input);
        }
        System.out.println("Страница:");
        try (InputStream input = LabFiles.page(args).getInputStream()) {
            printBytes(input);
        } catch (IOException e) {
            System.out.println("Ошибка чтения страницы: " + e.getMessage());
        }
        System.out.println("Массив:");
        byte[] bytes = "Ява".getBytes(StandardCharsets.UTF_8);
        try (InputStream input = new ByteArrayInputStream(bytes)) {
            printBytes(input);
        }
    }
}
