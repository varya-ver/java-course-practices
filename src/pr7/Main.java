package pr7;

import java.util.ArrayList;
import java.util.List;
public class Main {
    // Метод, для изменения элементов местами
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    public static void main(String[] args) {
        System.out.println("ОБРАБОТКА ИСКЛЮЧЕНИЙ И ДЖЕНЕРИКИ");

        // Проверка структуры на двух разных типах (String и Integer)
        //Сначала мы создаем стек strings специально для строк (<String>),
        // кладем туда "Java" и достаем её обратно с помощью pop().
        // Затем создаем стек numbers для чисел (<Integer>), кладем 42 и достаем.
        // Класс MyStack универсален.
        MyStack<String> strings = new MyStack<>(); //
        strings.push("Java");
        System.out.println("Извлечено из String-стека: " + strings.pop());

        MyStack<Integer> numbers = new MyStack<>();
        numbers.push(42);
        System.out.println("Извлечено из Integer-стека: " + numbers.pop());
        // Проверка исключения при пустом стеке
        try {
            strings.pop();
        } catch (IllegalStateException e) {
            System.out.println("Перехвачено ожидаемое исключение: " + e.getMessage());
        }
        // Проверка утилиты swap
        String[] array = {"А", "Б", "В"};
        swap(array, 0, 2);
        System.out.println("Массив после swap: " + java.util.Arrays.toString(array));
        // Проверка класса Pair
        //Метод возвращает нам готовую пару, которую мы выводим на экран благодаря toString().
        Pair<String, Integer> pair = Pair.of("Студент", 5);
        System.out.println("Созданная пара: " + pair);
    }
}
