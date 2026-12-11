package lr8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Example7 {

    public static void main(String[] args) throws IOException {
        try (BufferedReader in = new BufferedReader(
                     new FileReader(LabFiles.TEXT, StandardCharsets.UTF_8), 1024);
             BufferedWriter out = new BufferedWriter(
                     new FileWriter(LabFiles.output("lines.txt"), StandardCharsets.UTF_8))) {
            int lineNumber = 0;
            String line;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                System.out.println(lineNumber + ": " + line);
                out.write(line);
                out.newLine();
            }
        }
    }
}
