package pract4.part2;

import java.util.Scanner;

public class Exception3 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);

            // Ошибка: если поставить catch (Exception e)
            // первым, остальные обработчики станут недоступны.
            // Общий Exception перехватывает и их исключения.

        } catch (NumberFormatException e) {
            System.out.println("Invalid integer");

        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");

        } catch (Exception e) {
            // Исправление: общий обработчик ставим последним.
            System.out.println("General exception");
        }
    }

    public static void main(String[] args) {
        Exception3 obj = new Exception3();
        obj.exceptionDemo();
    }
}