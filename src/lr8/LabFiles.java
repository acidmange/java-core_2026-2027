package lr8;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URLConnection;

public class LabFiles {

    static final File TEXT = new File("src/lr8/data/text.txt");
    static final File POEM = new File("src/lr8/data/poem.txt");

    static File output(String name) throws IOException {
        File directory = new File(System.getProperty("java.io.tmpdir"), "java-core-lr8");
        if (!directory.isDirectory() && !directory.mkdirs()) {
            throw new IOException("Не удалось создать " + directory);
        }
        return new File(directory, name);
    }

    static URLConnection page(String[] args) throws IOException {
        String address = args.length == 0 ? "https://example.com/" : args[0];
        URLConnection connection = URI.create(address).toURL().openConnection();
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        return connection;
    }
}
