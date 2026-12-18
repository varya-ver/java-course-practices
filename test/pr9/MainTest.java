package pr9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Класс с модульными тестами для проверки публичных методов из pr8.Main
class MainTest {

    // @TempDir — специальная аннотация JUnit 5: перед каждым тестом сама создаёт
    // чистую временную папку на диске, а после теста сама её удаляет
    @TempDir
    Path tempDir;

    // 1. Тест успешного копирования существующего файла
    @Test
    void testCopySuccess() throws IOException {
        // Создаём пути для исходного файла и для будущей копии внутри временной папки
        Path src = tempDir.resolve("students.txt");
        Path dst = tempDir.resolve("copy.txt");

        // Записываем в исходный файл тестовый текст в кодировке UTF-8
        Files.writeString(src, "Тестовый текст", StandardCharsets.UTF_8);

        // Вызываем наш проверяемый метод копирования из класса pr8.Main
        Main.copy(src, dst);

        // Проверяем, что файл-копия действительно появился на диске
        assertTrue(Files.exists(dst));
        // Проверяем, что текст внутри копии точно совпадает с исходным
        assertEquals("Тестовый текст", Files.readString(dst, StandardCharsets.UTF_8));
    }

    // 2. Тест копирования, когда исходного файла не существует
    @Test
    void testCopyMissingFile() throws IOException {
        // Указываем путь к файлу, которого на самом деле нет, и путь для копии
        Path missing = tempDir.resolve("no_file.txt");
        Path dst = tempDir.resolve("copy.txt");

        // Вызываем метод копирования (он должен заметить, что файла нет, и выйти без ошибки)
        Main.copy(missing, dst);

        // Проверяем, что копия не создалась (assertFalse ждёт значение false)
        assertFalse(Files.exists(dst));
    }

    // 3. Тест подсчёта статистики файла (строки, слова, символы)
    @Test
    void testPrintStats() throws IOException {
        // Создаём тестовый файл с двумя строками текста
        Path file = tempDir.resolve("students.txt");
        Files.writeString(file, "Строка 1\nСтрока 2", StandardCharsets.UTF_8);

        // Проверяем, что метод printStats отрабатывает штатно и не выбрасывает ошибок
        assertDoesNotThrow(() -> Main.printStats(file));
    }

    // 4. Тест фильтрации студентов 3-го курса (главное правило 3-го варианта)
    @Test
    void testFilterThirdCourse() throws IOException {
        // Создаём пути для входного файла со списком и выходного файла output.txt
        Path input = tempDir.resolve("students.txt");
        Path output = tempDir.resolve("output.txt");

        // Формируем тестовый список из 3 студентов (двое с 3 курса и один с 1 курса)
        List<String> data = Arrays.asList(
                "Верхозина В.Ф.;БОМ31ПРИ;3",
                "Иванов И.И.;БОМ31ПРИ;1",
                "Петров П.П.;БОМ31ТВР;3"
        );
        // Записываем этот список во входной файл в кодировке UTF-8
        Files.write(input, data, StandardCharsets.UTF_8);

        // Вызываем наш метод фильтрации из класса pr8.Main
        Main.filterThirdCourse(input, output);

        // Проверяем, что выходной файл output.txt был создан
        assertTrue(Files.exists(output));

        // Считываем все строки из получившегося output.txt
        List<String> result = Files.readAllLines(output, StandardCharsets.UTF_8);

        // Проверяем, что в файле осталось ровно 2 подходящие строки
        assertEquals(2, result.size());
        // Проверяем, что в эти строки попали именно студенты 3 курса (Верхозина и Петров)
        assertTrue(result.get(0).contains("Верхозина"));
        assertTrue(result.get(1).contains("Петров"));
    }

    // 5. Тест обхода каталога и поиска файлов с расширением .txt
    @Test
    void testPrintTxtFiles() throws IOException {
        // Создаём во временной папке два файла с разными расширениями (.txt и .csv)
        Files.writeString(tempDir.resolve("a.txt"), "1", StandardCharsets.UTF_8);
        Files.writeString(tempDir.resolve("b.csv"), "2", StandardCharsets.UTF_8);

        // Проверяем, что метод поиска .txt файлов выполняется без ошибок
        assertDoesNotThrow(() -> Main.printTxtFiles(tempDir));
    }
}
