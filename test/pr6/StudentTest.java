package pr6;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testEnrollSuccess() {
        Student student = new Student();

        // Корректный GPA (например, 4.5) не должен вызывать ошибок
        assertDoesNotThrow(() -> {
            student.enroll(4.5);
        });
    }

    @Test
    void testEnrollTooHighGpaThrowsException() {
        Student student = new Student();

        // Слишком большой GPA (> 5) должен выбросить ваше исключение
        assertThrows(InvalidGpaException.class, () -> {
            student.enroll(5.1);
        });
    }

    @Test
    void testEnrollNegativeGpaThrowsException() {
        Student student = new Student();

        // Отрицательный GPA (< 0) должен выбросить ваше исключение
        assertThrows(InvalidGpaException.class, () -> {
            student.enroll(-0.5);
        });
    }
}
