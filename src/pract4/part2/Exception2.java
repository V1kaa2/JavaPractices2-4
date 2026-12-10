package pract4.part2;

import java.util.Scanner;

public class Exception2 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);

        } catch (NumberFormatException e) {

            // Ошибка при вводе Qwerty или 1.2.
            System.out.println("Invalid integer");

        } catch (ArithmeticException e) {

            // Ошибка при вводе 0.
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        Exception2 obj = new Exception2();
        obj.exceptionDemo();
    }
}