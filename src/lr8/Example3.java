package lr8;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.nio.charset.StandardCharsets;

public class Example3 {

    public static void main(String[] args) throws IOException {
        File file = new File("src/lr8/data/bytes.txt");
        byte[] buffer = new byte[5];
        try (FileInputStream input = new FileInputStream(file)) {
            int count;
            while ((count = input.read(buffer)) != -1) {
                byte[] bytes = Arrays.copyOf(buffer, count);
                String text = new String(bytes, StandardCharsets.US_ASCII);
                System.out.println(count + " байт: " + Arrays.toString(bytes)
                        + " | " + text);
            }
        }
    }
}
