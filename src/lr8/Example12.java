package lr8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class Example12 {

    public static void main(String[] args) throws IOException {
        String consonants = "бвгджзйклмнпрстфхцчшщ";

        try (BufferedReader in = Files.newBufferedReader(LabFiles.POEM.toPath());
             BufferedWriter out = Files.newBufferedWriter(
                     LabFiles.output("words.txt").toPath(), StandardCharsets.UTF_8)) {
            int lineNumber = 0;
            String line;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                int count = 0;
                StringBuilder words = new StringBuilder();
                for (String word : line.split("[^А-Яа-яЁё]+")) {
                    if (!word.isEmpty() && consonants.indexOf(
                            Character.toLowerCase(word.charAt(0))) >= 0) {
                        if (count > 0) {
                            words.append(" ");
                        }
                        words.append(word);
                        count++;
                    }
                }
                String result = lineNumber + " (" + count + "): " + words;
                out.write(result);
                out.newLine();
                System.out.println(result);
            }
        }
    }
}
