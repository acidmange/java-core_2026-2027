package lr8;

import java.io.File;
import java.io.IOException;

public class Example1 {

    public static void main(String[] args) throws IOException {
        File first = LabFiles.output("MyFile1.txt");
        first.createNewFile();
        System.out.println(first.getAbsolutePath());

        File directory = LabFiles.output("Papka1/Papka2/Papka3");
        if (!directory.isDirectory() && !directory.mkdirs()) {
            throw new IOException("Не удалось создать " + directory);
        }
        File second = new File(directory, "MyFile2.txt");
        second.createNewFile();
        System.out.println(second.getAbsolutePath());
        System.out.println(directory.getAbsolutePath());
    }
}
