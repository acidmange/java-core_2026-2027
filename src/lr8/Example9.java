package lr8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Example9 {

    public static void main(String[] args) throws IOException {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(
                     new FileInputStream(LabFiles.TEXT), StandardCharsets.UTF_8));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(
                     new FileOutputStream(LabFiles.output("numbered.txt")), StandardCharsets.UTF_8))) {
            int lineNumber = 0;
            String line;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                String numbered = lineNumber + ": " + line;
                out.write(numbered);
                out.newLine();
                System.out.println(numbered);
            }
        }
    }
}
