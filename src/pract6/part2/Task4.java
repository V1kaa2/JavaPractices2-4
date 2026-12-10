package pract6.part2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter additional text: ");
        String text = scanner.nextLine();

        try (FileWriter writer =
                     new FileWriter("notes.txt", true)) {

            // Добавляем текст в конец файла.
            writer.write("\n" + text);

            System.out.println("Text successfully added");

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}