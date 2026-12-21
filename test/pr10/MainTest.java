package pr10;

import org.junit.jupiter.api.Test;
import java.time.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testStreamsAndGrouping() {
        List<Main.Book> books = List.of(
                new Main.Book("Старая", "Булгаков", 1967),
                new Main.Book("Яблоко", "Оруэлл", 2020),
                new Main.Book("Азбука", "Оруэлл", 2015)
        );
        assertEquals(List.of("Азбука", "Яблоко"), Main.getTitlesFrom2015(books));
        assertEquals(2000.66, Main.getAverageYear(books), 0.1);
        assertEquals(2, Main.groupByAuthor(books).get("Оруэлл").size());
    }

    @Test
    void testOptionalMethods() {
        List<Main.Book> books = List.of(
                new Main.Book("Новая", "Автор", 2020),
                new Main.Book("Старейшая", "Автор", 1949)
        );
        List<Main.Book> empty = List.of();

        assertEquals("Старейшая (1949)", Main.getOldestReport(books));
        assertEquals(1949, Main.findBest(books).orElseThrow().year());

        assertEquals("Нет данных", Main.getOldestReport(empty));
        assertThrows(NoSuchElementException.class, () ->
                Main.findBest(empty).orElseThrow(() -> new NoSuchElementException("Нет данных"))
        );
    }

    @Test
    void testPeriodAndMain() {
        Period p = Main.getPeriod(LocalDate.of(2000, 1, 1), LocalDate.of(2010, 3, 6));
        assertEquals(10, p.getYears());
        assertEquals(2, p.getMonths());
        assertEquals(5, p.getDays());

        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}
