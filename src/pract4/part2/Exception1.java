package pract4.part2;

public class Exception1 {

    public void exceptionDemo() {

        // Шаг 1.
        // System.out.println(2 / 0);
        // Ошибка ArithmeticException: деление целого числа на ноль.

        // Шаг 2.
        // При делении вещественных чисел получаем Infinity.
        System.out.println(2.0 / 0.0);

        // Шаг 3. Обрабатываем исключение через try-catch.
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        Exception1 obj = new Exception1();
        obj.exceptionDemo();
    }
}