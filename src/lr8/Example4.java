package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Example4 {

    public static void main(String[] args) throws IOException {
        Scanner id = new Scanner(System.in).useLocale(Locale.US);
        File source = LabFiles.output("numIsh.txt");
        File result = LabFiles.output("numRez.txt");

        System.out.println("Сколько чисел записать?");
        int count = id.nextInt();
        System.out.println("Введите числа (дробная часть через точку):");
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(source))) {
            for (int i = 0; i < count; i++) {
                out.writeFloat(id.nextFloat());
            }
        }
        try (DataInputStream in = new DataInputStream(new FileInputStream(source));
             DataOutputStream out = new DataOutputStream(new FileOutputStream(result))) {
            for (int i = 0; i < count; i++) {
                float number = in.readFloat();
                out.writeFloat(number);
                System.out.println(number);
            }
        }
    }
}
