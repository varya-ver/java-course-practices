package pr9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    // Главный метод программы (throws IOException означает, что ошибки работы с файлами передаются наверх)
    public static void main(String[] args) throws IOException {
        // Указываем путь к рабочей папке data/v03
        Path folder = Paths.get("data", "v03");
        // Приклеиваем к пути папки имена нужных файлов через метод resolve
        Path input = folder.resolve("students.txt");
        Path copyFile = folder.resolve("students_copy.txt");
        Path output = folder.resolve("output.txt");

        // Вызываем метод копирования исходного файла
        copy(input, copyFile);

        // Вызываем метод подсчёта и вывода статистики файла (строки, слова, символы)
        printStats(input);

        // Вызываем метод фильтрации студентов 3-го курса и записи результата в output.txt
        filterThirdCourse(input, output);

        // Вызываем метод поиска и вывода всех файлов с расширением .txt в папке
        printTxtFiles(folder);
    }

    // Утилита копирования файла с предварительной проверкой его существования
    public static void copy(Path src, Path dst) throws IOException {
        // Проверяем через Files.exists(), существует ли исходный файл на диске
        if (!Files.exists(src)) {
            System.out.println("Ошибка: исходный файл не найден!");
            // Если файла нет, досрочно выходим из метода, чтобы не возникла ошибка
            return;
        }
        // Копируем файл; REPLACE_EXISTING разрешает перезаписать копию, если она уже была создана ранее
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("1. Файл скопирован в: " + dst);
    }

    // Подсчёт статистики входного файла: количество строк, слов и символов
    public static void printStats(Path file) throws IOException {
        // Считываем все строки из файла в список в кодировке UTF-8 (чтобы правильно читались русские буквы)
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        // Количество строк равно общему размеру прочитанного списка
        int lineCount = lines.size();
        // Счётчики для слов и символов (изначально равны нулю)
        int wordCount = 0;
        int charCount = 0;

        // Проходим циклом for-each по каждой строке из списка
        for (String line : lines) {
            // Прибавляем длину текущей строки к общему количеству символов
            charCount = charCount + line.length();

            // Убираем пробелы по краям через trim() и проверяем, что строка не пустая
            if (!line.trim().isEmpty()) {
                // Разрезаем строку на массив слов по одному или нескольким пробелам ("\\s+")
                String[] words = line.trim().split("\\s+");
                // Прибавляем количество найденных слов к общему счётчику
                wordCount = wordCount + words.length;
            }
        }

        // Выводим посчитанную статистику в консоль
        System.out.println("2. Статистика файла:");
        System.out.println("   Строк: " + lineCount);
        System.out.println("   Слов: " + wordCount);
        System.out.println("   Символов: " + charCount);
    }

    // Фильтрация строк (курс == 3) и запись в output.txt
    public static void filterThirdCourse(Path inputFile, Path outputFile) throws IOException {
        // Читаем все строки из входного файла students.txt
        List<String> lines = Files.readAllLines(inputFile, StandardCharsets.UTF_8);
        // Создаём пустой динамический список, куда будем складывать только подходящих студентов
        List<String> result = new ArrayList<>();

        // Перебираем каждую строку файла по очереди
        for (String line : lines) {
            // Разделяем строку формата "ФИО;Группа;Курс" по точке с запятой на массив из 3 элементов
            String[] parts = line.split(";");
            // Проверяем, что в строке ровно 3 части и третья часть (индекс 2 — это курс) равна "3"
            if (parts.length == 3 && parts[2].trim().equals("3")) {
                // Добавляем подходящую строку в итоговый список
                result.add(line);
            }
        }

        // Записываем все отфильтрованные строки в выходной файл output.txt в кодировке UTF-8
        Files.write(outputFile, result, StandardCharsets.UTF_8);
        System.out.println("3. Найдено студентов 3 курса: " + result.size() + " (записано в output.txt)");
    }

    // 4. Нерекурсивный обход каталога: вывод списка файлов с расширением .txt
    public static void printTxtFiles(Path dir) throws IOException {
        System.out.println("4. Файлы .txt в каталоге " + dir + ":");

        // Открываем поток каталога с фильтром "*.txt"; конструкция try(...) сама закроет поток после работы
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir, "*.txt")) {
            // Перебираем каждый найденный .txt файл в папке
            for (Path file : stream) {
                // Выводим в консоль только имя файла (без полного пути к папке)
                System.out.println("   " + file.getFileName());
            }
        }
    }
}
