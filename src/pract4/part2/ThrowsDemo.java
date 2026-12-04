package pract4.part2;

public class ThrowsDemo {

    public void getDetails(String key) {

        try {
            if (key == null) {

                // Генерируем исключение при неверном параметре.
                throw new NullPointerException(
                        "null key in getDetails");
            }

        } catch (NullPointerException e) {

            // Перехватываем исключение внутри метода.
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThrowsDemo obj = new ThrowsDemo();
        obj.getDetails(null);
    }
}