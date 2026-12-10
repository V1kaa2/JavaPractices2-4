package pract6.part2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("notes.txt")) {

            // Записываем текст в файл.
            writer.write(text);

            System.out.println("Text successfully saved");

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}