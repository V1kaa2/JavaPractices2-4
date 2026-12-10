package pract6.part1;

import java.util.Arrays;

public class MyArrayList<T> {

    private Object[] elements = new Object[10];
    private int size = 0;

    // Добавление элемента.
    public void add(T element) {

        // Увеличиваем массив при заполнении.
        if (size == elements.length) {
            elements = Arrays.copyOf(
                    elements, elements.length * 2);
        }

        elements[size] = element;
        size++;
    }

    // Получение элемента по индексу.
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    // Замена элемента.
    public void set(int index, T element) {
        checkIndex(index);
        elements[index] = element;
    }

    // Удаление элемента.
    public void remove(int index) {
        checkIndex(index);

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        size--;
        elements[size] = null;
    }

    // Количество элементов.
    public int size() {
        return size;
    }

    // Проверка наличия элемента.
    public boolean contains(T element) {

        for (int i = 0; i < size; i++) {
            if (java.util.Objects.equals(
                    elements[i], element)) {
                return true;
            }
        }

        return false;
    }

    // Проверка индекса.
    private void checkIndex(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    "Invalid index");
        }
    }

    // Вывод списка.
    @Override
    public String toString() {
        return Arrays.toString(
                Arrays.copyOf(elements, size));
    }
}