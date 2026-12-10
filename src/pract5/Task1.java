package pract5;

import java.util.Arrays;

public class Task1 {

    public static void insertionSort(Student[] students) {

        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;

            // Сдвигаем элементы с большим ID.
            while (j >= 0 &&
                    students[j].getIDNumber() > current.getIDNumber()) {

                students[j + 1] = students[j];
                j--;
            }

            // Вставляем студента на нужное место.
            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {

        Student[] students = {
                new Student(105, "Anna", 4.5),
                new Student(102, "Maria", 4.8),
                new Student(104, "Daria", 4.2),
                new Student(101, "Victoria", 4.9),
                new Student(103, "Arina", 4.6)
        };

        System.out.println("Before sorting:");
        System.out.println(Arrays.toString(students));

        insertionSort(students);

        System.out.println("\nAfter sorting:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}