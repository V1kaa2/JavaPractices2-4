package pract3.part2;

public class TestDate {
    public static void main(String[] args) {

        java.util.Date[] dates = new java.util.Date[10];

        // Ошибка: элементы массива не инициализированы
        // и имеют значение null.
        // При вызове dates[0].toString() возникает
        // ошибка NullPointerException.

        // Исправление: создаем объект Date.
        dates[0] = new java.util.Date();

        System.out.println(dates[0]);
        System.out.println(dates[0].toString());
    }
}