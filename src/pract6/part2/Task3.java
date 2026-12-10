package pract6.part2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter new text: ");
        String text = scanner.nextLine();

        try (FileWriter writer =
                     new FileWriter("notes.txt", false)) {

            // Полностью заменяем содержимое файла.
            writer.write(text);

            System.out.println("File successfully rewritten");

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}