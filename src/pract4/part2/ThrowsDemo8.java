package pract4.part2;

import java.util.Scanner;

public class ThrowsDemo8 {

    // Убираем throws Exception из метода getKey().
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);

        // Цикл для повторного ввода ключа.
        while (true) {

            System.out.print("Enter key: ");
            String key = myScanner.nextLine();

            try {
                printDetails(key);

                // Завершаем цикл при правильном вводе.
                break;

            } catch (Exception e) {

                // Обрабатываем ошибку и повторяем ввод.
                System.out.println(e.getMessage());
                System.out.println("Try again");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {

        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }

        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo8 obj = new ThrowsDemo8();
        obj.getKey();
    }
}