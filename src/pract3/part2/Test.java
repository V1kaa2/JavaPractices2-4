package pract3.part2;

public class Test {
    int count;

    // Добавлен static, так как main является статическим методом
    public static void main(String[] args) {
    }

    // static не нужен, так как count — переменная экземпляра
    public int getCount() {
        return count;
    }

    // Добавлен static, так как метод не зависит от объекта
    public static int factorial(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++)
            result *= i;

        return result;
    }
}