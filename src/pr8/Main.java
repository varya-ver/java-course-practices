package pr8;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.*;

public class Main {
    // 1. Парсинг строк в List<pr8.Book> + пропуск битых строк с сообщением
    public static List<Book> parseBooks(List<String> lines) {
        List<Book> books = new ArrayList<>(); // список прочитанных книг
        for (String line : lines) {
            String[] parts = line.split(";"); // делим строку по ';'
            if (parts.length != 4) { // если полей не 4 - строка битая
                System.out.println("Битая строка пропущена: " + line);
                continue;
            }
            try {
                // создаём книгу из 4 элементов массива: [0]-isbn, [1]-title, [2]-author, [3]-year
                books.add(new Book(parts[0], parts[1], parts[2], Integer.parseInt(parts[3])));
            } catch (NumberFormatException e) {
                // если 4-е поле (год) оказалось не числом
                System.out.println("Битая строка (ошибка в году) пропущена: " + line);
            }
        }
        return books;
    }

    // 2. Группировка Map<String, List<pr8.Book>> по автору
    public static Map<String, List<Book>> groupByAuthor(List<Book> books) {
        Map<String, List<Book>> byAuthor = new HashMap<>();
        for (Book b : books) {
            if (!byAuthor.containsKey(b.getAuthor())) { // если автора ещё нет в Map
                byAuthor.put(b.getAuthor(), new ArrayList<>()); // создаём пустой список
            }
            byAuthor.get(b.getAuthor()).add(b); // добавляем книгу в список этого автора
        }
        return byAuthor;
    }

    // 3. Set уникальных названий (title)
    public static Set<String> getUniqueTitles(List<Book> books) {
        Set<String> uniqueTitles = new HashSet<>();
        for (Book b : books) {
            uniqueTitles.add(b.getTitle()); // дубликаты отбрасываются автоматически
        }
        return uniqueTitles;
    }

    // 4. Comparator по убыванию года (year ↓) и получение Топ-N книг
    public static List<Book> getTopNewestBooks(List<Book> books, int limit) {
        List<Book> sorted = new ArrayList<>(books); // копируем список, чтобы не менять исходный
        Comparator<Book> byYearDesc = (b1, b2) -> Integer.compare(b2.getYear(), b1.getYear());
        sorted.sort(byYearDesc); // сортируем список

        List<Book> top = new ArrayList<>();
        for (int i = 0; i < limit && i < sorted.size(); i++) {
            top.add(sorted.get(i));
        }
        return top;
    }

    // 5. Отбор книг через стандартный функциональный интерфейс Predicate<pr8.Book>
    public static List<Book> filterBooks(List<Book> books, Predicate<Book> condition) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (condition.test(b)) { // проверяем порог
                result.add(b);
            }
        }
        return result;
    }

    // 6. Обобщённый метод подсчёта суммы через свой функциональный интерфейс
    public static <T> double sum(List<T> values, Calculation<T> calculation) {
        double total = 0; // для пустого списка цикл не сработает и вернётся 0
        for (T item : values) {
            total += calculation.calculate(item); // складываем значения
        }
        return total;
    }

    public static void main(String[] args) throws Exception {
        // Чтение файла в List<pr8.Book>
        List<String> lines = Files.readAllLines(Path.of("books.txt"));
        List<Book> books = parseBooks(lines);

        // Группировка Map<String, List<pr8.Book>> по автору
        Map<String, List<Book>> byAuthor = groupByAuthor(books);
        System.out.println("\nГруппировка по авторам: " + byAuthor);

        // Set уникальных названий (title) и сравнение с размером списка
        Set<String> uniqueTitles = getUniqueTitles(books);
        System.out.println("\nВсего книг в списке: " + books.size());
        System.out.println("Уникальных названий в Set: " + uniqueTitles.size());

        // Топ-3 новых книг
        List<Book> top3 = getTopNewestBooks(books, 3);
        System.out.println("\nТоп-3 новых книг:");
        for (int i = 0; i < top3.size(); i++) {
            System.out.println((i + 1) + ") " + top3.get(i));
        }

        // -Стандартные функциональные интерфейсы
        // Predicate<pr8.Book>: отбор книг с годом выше порога (2 порога, один даёт пустой список)
        Predicate<Book> after2000 = b -> b.getYear() > 2000;
        Predicate<Book> after2025 = b -> b.getYear() > 2025;

        List<Book> list1 = filterBooks(books, after2000); // проверяем 1-й порог
        List<Book> list2 = filterBooks(books, after2025); // проверяем 2-й порог (список останется пустым)

        // Function<pr8.Book, String> и Consumer<String>
        Function<Book, String> toReport = b -> "[" + b.getIsbn() + "] " + b.getTitle() + " - " + b.getYear() + " г.";
        Consumer<String> printer = System.out::println; // ссылка на метод печати

        System.out.println("\nКниги после 2000 года:");
        for (Book b : list1) {
            printer.accept(toReport.apply(b)); // вызываем apply() и accept()
        }
        System.out.println("Книг после 2025 года: " + list2.size());

        // pr8.Calculation<pr8.Book> и вызов метода sum для исходного и отобранных списков
        Calculation<Book> getYear = b -> b.getYear();
        System.out.println("\nСумма годов (исходный список): " + sum(books, getYear));
        System.out.println("Сумма годов (после 2000 г.): " + sum(list1, getYear));
        System.out.println("Сумма годов (после 2025 г., пустой): " + sum(list2, getYear));
    }
}
