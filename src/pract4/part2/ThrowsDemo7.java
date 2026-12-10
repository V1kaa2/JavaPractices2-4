package pract4.part2;

import java.util.Scanner;

public class ThrowsDemo7 {

    // Исправление: добавляем throws Exception.
    public void getKey() throws Exception {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter key: ");
        String key = myScanner.nextLine();

        printDetails(key);
    }

    // Исправление: объявляем передаваемое исключение.
    public void printDetails(String key) throws Exception {

        try {
            String message = getDetails(key);
            System.out.println(message);

        } catch (Exception e) {

            // Ошибка исходной программы:
            // исключение throw e не было объявлено.
            throw e;
        }
    }

    // Исправление: добавляем throws Exception.
    private String getDetails(String key) throws Exception {

        // Для сравнения строк используем equals вместо ==.
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }

        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo7 obj = new ThrowsDemo7();

        try {
            obj.getKey();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
