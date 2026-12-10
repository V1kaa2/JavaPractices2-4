package pract5;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGpa(), s1.getGpa());
    }

    public void quickSort(Student[] students, int low, int high) {

        if (low < high) {
            int pivotIndex = partition(students, low, high);

            quickSort(students, low, pivotIndex - 1);
            quickSort(students, pivotIndex + 1, high);
        }
    }

    private int partition(Student[] students, int low, int high) {

        // Выбираем последний элемент как опорный.
        Student pivot = students[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (compare(students[j], pivot) <= 0) {
                i++;

                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
            }
        }

        // Устанавливаем опорный элемент на нужное место.
        Student temp = students[i + 1];
        students[i + 1] = students[high];
        students[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        Student[] students = {
                new Student(105, "Anna", 4.5),
                new Student(102, "Maria", 4.8),
                new Student(104, "Daria", 4.2),
                new Student(101, "Victoria", 4.9),
                new Student(103, "Arina", 4.6)
        };

        SortingStudentsByGPA sorter = new SortingStudentsByGPA();

        System.out.println("Before sorting:");

        for (Student student : students) {
            System.out.println(student);
        }

        sorter.quickSort(students, 0, students.length - 1);

        System.out.println("\nAfter sorting:");

        for (Student student : students) {
            System.out.println(student);
        }
    }
}