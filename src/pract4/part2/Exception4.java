package pract4.part2;

import java.util.Scanner;

public class Exception4 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);

        } catch (NumberFormatException e) {
            System.out.println("Invalid integer");

        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");

        } finally {
            // Блок выполняется независимо от наличия исключения.
            System.out.println("Finally block executed");
        }
    }

    public static void main(String[] args) {
        Exception4 obj = new Exception4();
        obj.exceptionDemo();
    }
}