package pr7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PairTest {

    @Test
    void testPairCreationAndToString() {
        // Создаем пару Студент со значением 5
        Pair<String, Integer> pair = Pair.of("Студент", 5);

        // Проверяем, что метод toString формирует строку именно в таком формате
        assertEquals("Pair{Студент, 5}", pair.toString());
    }
}
