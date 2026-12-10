package pract4.part2;

public class ThrowsDemo6 {

    public void printMessage(String key) {

        try {
            String message = getDetails(key);
            System.out.println(message);

        } catch (NullPointerException e) {

            // Обрабатываем исключение в вызывающем методе.
            System.out.println(e.getMessage());
        }
    }

    public String getDetails(String key) {

        if (key == null) {

            // Генерация исключения.
            throw new NullPointerException(
                    "null key in getDetails");
        }

        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo6 obj = new ThrowsDemo6();

        // Проверка с правильным значением.
        obj.printMessage("Java");

        // Проверка с нулевым значением.
        obj.printMessage(null);
    }
}