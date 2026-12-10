package pract4.part1;

import java.util.Scanner;

public class Task14 {

    public static void recursion(int n) {

        // Базовый случай
        if (n < 10) {
            System.out.print(n + " ");
            return;
        }

        // Рекурсивный вызов
        recursion(n / 10);

        // Вывод последней цифры
        System.out.print(n % 10 + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int n = scanner.nextInt();

        recursion(n);
    }
}