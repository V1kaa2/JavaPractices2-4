package pract4.part1;

import java.io.IOException;

public class Task13 {

    // Чтение одного числа с клавиатуры
    public static int readNumber() throws IOException {
        int c = System.in.read();

        if (c == -1) {
            return 0;
        }

        if (c <= 32) {
            return readNumber();
        }

        return readDigits(c - '0');
    }

    public static int readDigits(int number) throws IOException {
        int c = System.in.read();

        if (c < '0' || c > '9') {
            return number;
        }

        return readDigits(number * 10 + c - '0');
    }

    public static void recursion() throws IOException {
        int n = readNumber();

        // Базовый случай
        if (n == 0) {
            return;
        }

        // Выводим число с нечетным номером
        System.out.println(n);

        // Пропускаем число с четным номером
        int next = readNumber();

        if (next == 0) {
            return;
        }

        // Рекурсивный вызов
        recursion();
    }

    public static void main(String[] args) throws IOException {
        recursion();
    }
}