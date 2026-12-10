package pract6.part1;

import java.util.LinkedList;

public class Task2 {

    public static void main(String[] args) {

        LinkedList<String> states = new LinkedList<>();

        // Добавляем элементы.
        states.add("Germany");
        states.add("France");
        states.addLast("Great Britain");
        states.addFirst("Spain");
        states.add(1, "Italy");

        System.out.println("Size: " + states.size());

        // Получаем и заменяем элемент.
        System.out.println(states.get(1));
        states.set(1, "Denmark");

        // Выводим список.
        for (String state : states) {
            System.out.println(state);
        }

        // Проверяем наличие элемента.
        if (states.contains("Germany")) {
            System.out.println("Germany is in the list");
        }

        // Удаляем элементы.
        states.remove("Germany");
        states.removeFirst();
        states.removeLast();

        System.out.println("Final list: " + states);

        // Создаём список объектов Person.
        LinkedList<Person> people = new LinkedList<>();

        people.add(new Person("Mike"));
        people.addFirst(new Person("Tom"));
        people.addLast(new Person("Nick"));

        people.remove(1);

        for (Person person : people) {
            System.out.println(person.getName());
        }

        System.out.println("First person: "
                + people.getFirst().getName());
    }
}

class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}