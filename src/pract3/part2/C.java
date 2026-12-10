package pract3.part2;

public class C {

    public static void main(String[] args) {

        // Ошибка 1: method1() нельзя вызвать напрямую
        // из статического метода main.
        // Исправление: создаем объект класса C
        // и вызываем метод через него.

        C obj = new C();
        obj.method1();
    }

    public void method1() {
        method2();
    }

    // Ошибка 2: статический метод method2()
    // обращался к нестатической переменной c.
    // Исправление: убираем static у метода method2().

    public void method2() {
        System.out.println("What is area " + c.getArea());
    }

    Circle c = new Circle();
}