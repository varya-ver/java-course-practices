package pr7;

import java.util.ArrayList; //библиотеки для массивов
import java.util.List;

class MyStack<T> { //обобщенный класс
    private final List<T> list = new ArrayList<>(); //создаём список. тип элементов T

    //final - не сможем заменить сам объект списка на другой, но можем добавлять и удалять элементы
    public void push(T item) {
        list.add(item);
    } //принимаем элемент в конец списка

    public T pop() { //возвращает элемент вершины стека
        if (list.isEmpty()) throw new IllegalStateException("Стек пуст!"); // Unchecked-исключение
        return list.remove(list.size() - 1); //удаляет элемент из списка и возвращает его
        // удаляем элемент с самым последним индексом
    }

    //метод добавления в стек элементов (например из списка)
    // PECS (Producer Extends)
    public void pushAll(Iterable<? extends T> src) { //принимаем на вход любой список или коллекцию и поочереди достаем элементы типа Т
        // или его наследников
        for (T item : src) push(item); //перебираем элементы и вызываем метод
    }
}