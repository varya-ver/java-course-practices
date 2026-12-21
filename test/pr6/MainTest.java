package pr6;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Хорошо: строка правильно преобразуется в число
    @Test
    void testParseYearSuccess() {
        int result = Main.parseYear("2026");
        assertEquals(2026, result);
    }

    // Плохо: буквы вместо цифр вызывают IllegalArgumentException
    @Test
    void testParseYearThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.parseYear("двадцать_ноль_двадцать");
        });
    }
}
