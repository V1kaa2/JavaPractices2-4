package pract6.part1;

public class Task3 {

    public static void main(String[] args) {

        MyArrayList<String> list = new MyArrayList<>();

        // Добавляем элементы.
        list.add("Germany");
        list.add("France");
        list.add("Italy");
        list.add("Spain");

        System.out.println("List: " + list);

        // Получаем элемент.
        System.out.println("Element: " + list.get(1));

        // Заменяем элемент.
        list.set(1, "Denmark");
        System.out.println("After set: " + list);

        // Удаляем элемент.
        list.remove(0);
        System.out.println("After remove: " + list);

        // Проверяем наличие элемента.
        System.out.println("Contains Italy: "
                + list.contains("Italy"));

        // Выводим размер.
        System.out.println("Size: " + list.size());

        // Проверяем увеличение массива.
        MyArrayList<Integer> numbers = new MyArrayList<>();

        for (int i = 1; i <= 15; i++) {
            numbers.add(i);
        }

        System.out.println("Numbers: " + numbers);
        System.out.println("Size: " + numbers.size());
    }
}