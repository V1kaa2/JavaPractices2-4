package pract5;

import java.util.ArrayList;
import java.util.List;

public class Task3 {

    public static List<Student> mergeSort(List<Student> students) {

        // Условие остановки рекурсии.
        if (students.size() <= 1) {
            return students;
        }

        int middle = students.size() / 2;

        // Разделяем список на две части.
        List<Student> left = new ArrayList<>(
                students.subList(0, middle));

        List<Student> right = new ArrayList<>(
                students.subList(middle, students.size()));

        // Рекурсивно сортируем обе части.
        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    public static List<Student> merge(
            List<Student> left, List<Student> right) {

        List<Student> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        // Сравниваем студентов по ID.
        while (i < left.size() && j < right.size()) {

            if (left.get(i).getIDNumber()
                    <= right.get(j).getIDNumber()) {

                result.add(left.get(i));
                i++;

            } else {
                result.add(right.get(j));
                j++;
            }
        }

        // Добавляем оставшиеся элементы.
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }

        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }

    public static void main(String[] args) {

        List<Student> group1 = new ArrayList<>();
        group1.add(new Student(105, "Anna", 4.5));
        group1.add(new Student(101, "Victoria", 4.9));
        group1.add(new Student(103, "Arina", 4.6));

        List<Student> group2 = new ArrayList<>();
        group2.add(new Student(104, "Daria", 4.2));
        group2.add(new Student(102, "Maria", 4.8));

        // Объединяем два списка.
        List<Student> allStudents = new ArrayList<>();
        allStudents.addAll(group1);
        allStudents.addAll(group2);

        // Сортируем общий список.
        List<Student> sorted = mergeSort(allStudents);

        System.out.println("Merged and sorted list:");

        for (Student student : sorted) {
            System.out.println(student);
        }
    }
}