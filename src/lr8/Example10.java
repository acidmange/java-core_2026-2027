package lr8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class Example10 {

    public static void main(String[] args) throws IOException {
        try (BufferedReader in = Files.newBufferedReader(LabFiles.TEXT.toPath());
             PrintWriter out = new PrintWriter(LabFiles.output("printed.txt"),
                     StandardCharsets.UTF_8)) {
            int lineNumber = 0;
            String line;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                out.println(lineNumber + ": " + line);
            }
            if (out.checkError()) {
                throw new IOException("Ошибка записи в printed.txt");
            }
        }
    }
}
