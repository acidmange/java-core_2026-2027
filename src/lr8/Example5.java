package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Example5 {

    public static void main(String[] args) throws IOException {
        Scanner id = new Scanner(System.in);
        System.out.println("Имя файла для записи:");
        String name = id.nextLine();
        if (name.isBlank() || !new File(name).getName().equals(name)
                || name.equals(".") || name.equals("..")) {
            throw new IOException("Введите имя файла без пути.");
        }
        File file = LabFiles.output(name);
        System.out.println("Количество строк:");
        int count = Integer.parseInt(id.nextLine());
        System.out.println("Введите строки:");
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(file))) {
            for (int i = 0; i < count; i++) {
                out.writeUTF(id.nextLine());
            }
        }
        try (DataInputStream in = new DataInputStream(new FileInputStream(file))) {
            for (int i = 0; i < count; i++) {
                System.out.println(in.readUTF());
            }
        }
    }
}
