package pr7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testSwapElements() {
        String[] array = {"A", "B", "C"};

        // Меняем местами элементы с индексами 0 и 2 ("A" и "C")
        Main.swap(array, 0, 2);

        // Проверяем, что они успешно поменялись местами
        assertArrayEquals(new String[]{"C", "B", "A"}, array); //не обычный assertEquals, потому что assertEquals для массивов сравнивает только их ссылки в памяти
        // (и тест бы упал), а assertArrayEquals заходит внутрь и поэлементно сверяет каждую ячейку
    }
}
