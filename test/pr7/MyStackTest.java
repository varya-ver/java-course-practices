package pr7;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class MyStackTest {

    @Test
    void testPushAndPop() {
        MyStack<String> stack = new MyStack<>();
        stack.push("Java");
        stack.push("Тест");

        // Элементы должны извлекаться в обратном порядке (LIFO)
        assertEquals("Тест", stack.pop());
        assertEquals("Java", stack.pop());
    }

    @Test
    void testPopFromEmptyStackThrowsException() {
        MyStack<Integer> stack = new MyStack<>();

        // Извлечение из пустого стека должно вызывать IllegalStateException
        assertThrows(IllegalStateException.class, () -> {
            stack.pop();
        });
    }

    @Test
    void testPushAll() {
        MyStack<Number> stack = new MyStack<>();
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);

        // Метод pushAll принимает коллекцию и добавляет всё в стек
        stack.pushAll(list);

        assertEquals(20, stack.pop());
        assertEquals(10, stack.pop());
    }
}
