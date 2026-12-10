package pract6.part1;

import java.util.ArrayList;

public class Task1 {

    public static void main(String[] args) {

        ArrayList<String> states = new ArrayList<>();

        // Добавляем элементы.
        states.add("Germany");
        states.add("France");
        states.add("Great Britain");
        states.add("Spain");
        states.add(1, "Italy");

        // Получаем элемент по индексу.
        System.out.println(states.get(1));

        // Заменяем элемент.
        states.set(1, "Denmark");

        // Выводим количество элементов.
        System.out.println("Size: " + states.size());

        // Выводим все элементы.
        for (String state : states) {
            System.out.println(state);
        }

        // Проверяем наличие элемента.
        if (states.contains("Germany")) {
            System.out.println("Germany is in the list");
        }

        // Удаляем элементы.
        states.remove("Germany");
        states.remove(0);

        // Преобразуем список в массив.
        Object[] countries = states.toArray();

        System.out.println("Final list:");

        for (Object country : countries) {
            System.out.println(country);
        }
    }
}