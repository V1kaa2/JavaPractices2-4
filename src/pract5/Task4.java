package pract5;

import java.util.Arrays;

public class Task4 implements Comparable<Task4> {

    private String name;
    private int score;

    public Task4(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Определяем правило сравнения объектов.
    @Override
    public int compareTo(Task4 other) {
        return Integer.compare(this.score, other.score);
    }

    @Override
    public String toString() {
        return name + ": " + score;
    }

    public static void main(String[] args) {

        Task4[] students = {
                new Task4("Anna", 85),
                new Task4("Victoria", 95),
                new Task4("Arina", 75),
                new Task4("Daria", 90)
        };

        System.out.println("Before sorting:");

        for (Task4 student : students) {
            System.out.println(student);
        }

        // Сортировка с использованием compareTo().
        Arrays.sort(students);

        System.out.println("\nAfter sorting:");

        for (Task4 student : students) {
            System.out.println(student);
        }
    }
}