package pract6.part2;

import java.io.FileReader;
import java.io.IOException;

public class Task2 {

    public static void main(String[] args) {

        try (FileReader reader = new FileReader("notes.txt")) {

            int c;

            // Читаем файл посимвольно.
            while ((c = reader.read()) != -1) {

                System.out.print((char) c);
            }

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}