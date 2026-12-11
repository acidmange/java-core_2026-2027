package lr8;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Example6 {

    public static void main(String[] args) throws IOException {
        try (FileReader in = new FileReader(LabFiles.TEXT, StandardCharsets.UTF_8);
             FileWriter out = new FileWriter(LabFiles.output("chars.txt"),
                     StandardCharsets.UTF_8, true)) {
            int symbol;
            while ((symbol = in.read()) != -1) {
                out.append((char) symbol);
                System.out.print((char) symbol);
            }
        }
    }
}
