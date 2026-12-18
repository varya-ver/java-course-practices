package pr8;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBookGetters() {
        // Проверяем создание книги и работу геттеров
        Book book = new Book("978-1", "1984", "Джордж Оруэлл", 1949);

        Assertions.assertEquals("978-1", book.getIsbn());
        Assertions.assertEquals("1984", book.getTitle());
        Assertions.assertEquals("Джордж Оруэлл", book.getAuthor());
        Assertions.assertEquals(1949, book.getYear());
    }

    @Test
    void testBookToString() {
        // Проверяем красивый вывод книги через toString()
        Book book = new Book("978-1", "1984", "Джордж Оруэлл", 1949);
        Assertions.assertEquals("1984 (Джордж Оруэлл, 1949)", book.toString());
    }

    @Test
    void testParseBooks() {
        // Проверяем разбор строк и пропуск битых записей (не 4 поля или год не число)
        List<String> lines = List.of(
                "1;Книга 1;Автор 1;2000",
                "битая_строка_без_разделителей",
                "2;Книга 2;Автор 2;не_число",
                "3;Книга 3;Автор 3;2020"
        );
        List<Book> result = Main.parseBooks(lines);

        assertEquals(2, result.size()); // должны остаться только 2 корректные книги
        Assertions.assertEquals("Книга 1", result.get(0).getTitle());
        Assertions.assertEquals("Книга 3", result.get(1).getTitle());
    }

    @Test
    void testGroupByAuthor() {
        // Проверяем группировку книг по автору в Map<String, List<pr8.Book>>
        List<Book> books = List.of(
                new Book("1", "Мастер и Маргарита", "Булгаков", 1966),
                new Book("2", "Собачье сердце", "Булгаков", 1925),
                new Book("3", "1984", "Оруэлл", 1949)
        );
        Map<String, List<Book>> grouped = Main.groupByAuthor(books);

        assertEquals(2, grouped.size()); // всего 2 уникальных автора
        assertEquals(2, grouped.get("Булгаков").size()); // у Булгакова 2 книги
        assertEquals(1, grouped.get("Оруэлл").size()); // у Оруэлла 1 книга
    }

    @Test
    void testGetUniqueTitles() {
        // Проверяем, что Set отбрасывает повторяющиеся названия книг
        List<Book> books = List.of(
                new Book("1", "Дубликат", "Автор", 2000),
                new Book("2", "Дубликат", "Автор", 2001),
                new Book("3", "Уникальная", "Автор", 2002)
        );
        Set<String> unique = Main.getUniqueTitles(books);

        assertEquals(2, unique.size()); // из 3 книг должно остаться 2 уникальных названия
        assertTrue(unique.contains("Дубликат"));
        assertTrue(unique.contains("Уникальная"));
    }

    @Test
    void testGetTopNewestBooks() {
        // Проверяем сортировку по убыванию года и выбор Топ-3 самых новых книг
        List<Book> books = List.of(
                new Book("1", "Старая", "Автор", 1950),
                new Book("2", "Новая", "Автор", 2022),
                new Book("3", "Средняя", "Автор", 2005),
                new Book("4", "Очень старая", "Автор", 1900)
        );
        List<Book> top3 = Main.getTopNewestBooks(books, 3);

        assertEquals(3, top3.size());
        Assertions.assertEquals(2022, top3.get(0).getYear()); // 1-е место — самая новая
        Assertions.assertEquals(2005, top3.get(1).getYear()); // 2-е место
        Assertions.assertEquals(1950, top3.get(2).getYear()); // 3-е место
    }

    @Test
    void testFilterBooks() {
        // Проверяем фильтрацию списка книг через Predicate
        List<Book> books = List.of(
                new Book("1", "Книга 1", "Автор", 1995),
                new Book("2", "Книга 2", "Автор", 2015)
        );
        List<Book> after2000 = Main.filterBooks(books, b -> b.getYear() > 2000);

        assertEquals(1, after2000.size());
        Assertions.assertEquals("Книга 2", after2000.get(0).getTitle());
    }

    @Test
    void testSumWithBooks() {
        // Проверяем метод pr8.Main.sum для непустого списка
        List<Book> books = List.of(
                new Book("1", "Книга 1", "Автор", 2000),
                new Book("2", "Книга 2", "Автор", 2010)
        );
        Calculation<Book> getYear = b -> b.getYear();

        Assertions.assertEquals(4010.0, Main.sum(books, getYear));
    }

    @Test
    void testSumWithEmptyList() {
        // Проверяем: для пустого списка сумма должна быть 0
        List<Book> emptyList = new ArrayList<>();
        Calculation<Book> getYear = b -> b.getYear();

        Assertions.assertEquals(0.0, Main.sum(emptyList, getYear));
    }

    @Test
    void testMainRunsWithoutErrors() {
        // Проверяем, что программа целиком запускается без падений
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}
