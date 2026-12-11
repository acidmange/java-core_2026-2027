package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Example11 {

    public static void main(String[] args) throws IOException {
        File source = LabFiles.output("mixed.dat");
        File result = LabFiles.output("positive.dat");
        double[] numbers = {-4.5, 0.0, 3.25, -1.0, 7.5};

        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(source))) {
            out.writeUTF("Первая строка");
            out.writeUTF("Вторая строка");
            for (double number : numbers) {
                out.writeDouble(number);
            }
        }
        try (DataInputStream in = new DataInputStream(new FileInputStream(source));
             DataOutputStream out = new DataOutputStream(new FileOutputStream(result))) {
            in.readUTF();
            String second = in.readUTF();
            out.writeUTF(second);
            System.out.println(second);
            for (int i = 0; i < numbers.length; i++) {
                double number = in.readDouble();
                if (number > 0) {
                    out.writeDouble(number);
                    System.out.println(number);
                }
            }
        }
    }
}
