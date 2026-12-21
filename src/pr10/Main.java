package pr10;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.*;
import java.util.*;
import java.util.stream.*;

public class Main {
    // Короткая запись класса книги (record сам создаёт поля, конструктор, геттеры и toString)
    public record Book(String title, String author, int year) {}

    // Чтение файла через Files.lines + Stream (формат строк: isbn;title;author;year)
    public static List<Book> loadBooks(String path) throws Exception {
        try (Stream<String> lines = Files.lines(Path.of(path))) { // открываем поток строк из файла
            return lines
                    .map(s -> s.split(";"))               // режем строку по ';'
                    .filter(p -> p.length == 4)           // пропускаем битые строки (где не 4 поля)
                    .map(p -> {
                        try {
                            return new Book(p[1], p[2], Integer.parseInt(p[3])); // берём title, author, year
                        } catch (NumberFormatException e) {
                            return null; // если год не число — возвращаем null
                        }
                    })
                    .filter(Objects::nonNull) // убираем битые записи (null)
                    .toList();                // собираем в список
        }
    }

    // Конвейер filter + map + sort (year >= 2015 -> названия по алфавиту ↑)
    public static List<String> getTitlesFrom2015(List<Book> books) {
        return books.stream()
                .filter(b -> b.year() >= 2015) // оставляем книги от 2015 года и новее
                .map(Book::title)              // берём только названия
                .sorted()                      // сортируем по алфавиту (↑)
                .toList();
    }

    // Агрегат — средний год издания всех книг
    public static double getAverageYear(List<Book> books) {
        return books.stream()
                .mapToInt(Book::year) // переводим в поток чисел (int)
                .average()            // считаем среднее
                .orElse(0.0);         // если список пустой — вернём 0.0
    }

    // Пункт 3: Группировка groupingBy по автору
    public static Map<String, List<Book>> groupByAuthor(List<Book> books) {
        return books.stream().collect(Collectors.groupingBy(Book::author)); // группируем по автору
    }

    // Пункт 4: Поиск самой старой книги (min year) через Optional
    public static Optional<Book> findBest(List<Book> books) {
        return books.stream().min(Comparator.comparingInt(Book::year)); // для пустого вернёт Optional.empty()
    }

    // Формирование строки отчёта через Optional.map + orElse
    public static String getOldestReport(List<Book> books) {
        return findBest(books)
                .map(b -> b.title() + " (" + b.year() + ")") // если найдено — делаем строку
                .orElse("Нет данных");                        // если пусто — заглушка
    }

    // Задача на java.time — Period между двумя датами издания
    public static Period getPeriod(LocalDate d1, LocalDate d2) {
        return Period.between(d1, d2); // разница в годах, месяцах и днях
    }

    public static void main(String[] args) throws Exception {
        // Читаем книги из файла через Stream
        List<Book> books = loadBooks("books.txt");
        System.out.println("Прочитано книг: " + books.size());

        // 2. Три конвейера Stream: filter+map+sort, агрегат, anyMatch/allMatch
        System.out.println("Книги от 2015 г. (↑): " + getTitlesFrom2015(books));
        System.out.println("Средний год издания:  " + getAverageYear(books));
        System.out.println("Есть новее 2020 г. (anyMatch):  " + books.stream().anyMatch(b -> b.year() > 2020));
        System.out.println("Все после 1800 г. (allMatch):   " + books.stream().allMatch(b -> b.year() > 1800));

        // Группировка по автору
        System.out.println("По авторам: " + groupByAuthor(books));

        // Optional: map + orElse и orElseThrow на непустом и пустом списках
        List<Book> empty = List.of();
        System.out.println("\nОтчёт (непустой): " + getOldestReport(books));
        System.out.println("Отчёт (пустой):   " + getOldestReport(empty));

        // Обязательный результат через orElseThrow
        Book oldest = findBest(books)
                .orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
        System.out.println("Через orElseThrow: " + oldest);

        // Перехват исключения для пустого списка
        try {
            findBest(empty).orElseThrow(() -> new NoSuchElementException("Нет данных для выбора лучшего объекта"));
        } catch (NoSuchElementException e) {
            System.out.println("Исключение: " + e.getClass().getSimpleName() + " — " + e.getMessage());
        }

        // java.time: Period между двумя датами издания
        Period p = getPeriod(LocalDate.of(1949, 6, 8), LocalDate.of(2015, 2, 10));
        System.out.println("\nПериод между изданиями: " + p.getYears() + " лет, " + p.getMonths() + " мес., " + p.getDays() + " дн.");
    }
}
