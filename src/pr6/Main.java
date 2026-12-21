package pr6;

import java.io.IOException; // ошибка ввода/вывода при работе с файлами
import java.nio.charset.StandardCharsets; // стандартные кодировки текста
import java.nio.file.Files; // класс для записи и управления файлами
import java.nio.file.Path; //класс для сборки пути к файлу
import java.nio.file.StandardOpenOption; // режимы открытия файла (дозапись)
import java.util.Scanner; // ввод с консоли

public class Main {
    private static boolean debugMode = false;  // переменная флага для хранения состояния режима отладки

    // по умолчанию она выключена (false)
    // когда пользователь включит её через меню, программа начнет выводить полные технические отчеты об ошибках
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student student = new Student(); //создали объект, чтобы
        // в процессе работы меню зачислять баллы именно этому конкретному студенту
        // проверять как меняется его состояние

        System.out.println("\nОБРАБОТКА ИСКЛЮЧЕНИЙ");
        // Запускаем цикл для работы интерактивного консольного меню
        while (true) { //бесконечный цикл
            System.out.println("\nДоступные команды: enroll, parseYear, debug, exit");
            System.out.print("Введите команду: ");
            String command = scanner.nextLine().trim().toLowerCase(); //считываем что ввел пользователь
            //метод trim() автоматически удаляет все случайные невидимые пробелы в начале и в конце строки
            // mетод .toLowerCase() переводит все буквы в нижний регистр

            if (command.equals("exit")) { //если пользователь выходит
                System.out.println("Выход из программы.");
                break;
            }
            // Оборачиваем выполнение в try-catch, чтобы возникающие ошибки не роняли программу
            try {
                switch (command) { //выбор команд
                    case "enroll": //если что-то не так ввели, передали в блок catch
                        System.out.print("Введите средний балл (GPA) студента: ");
                        String gpaInput = scanner.nextLine();
                        double gpa = Double.parseDouble(gpaInput); //преобразование текста в дробное число

                        // Вызываем метод зачисления, который может бросить исключение
                        student.enroll(gpa);

                        // Записываем успешное действие в лог-файл
                        logToFile("Успешно выполнен метод enroll с GPA: " + gpa);
                        break;
                    case "parseyear": //обаработка команды (разбор года)
                        System.out.print("Введите год для разбора (целое число): ");
                        String yearInput = scanner.nextLine();

                        int year = parseYear(yearInput); //передаем строку в метод, превращая в число
                        System.out.println("Успех: Год успешно разобран -> " + year);

                        // Записываем успешное действие в лог-файл
                        logToFile("Успешно выполнен метод parseYear для года: " + year);
                        break;
                    case "debug":
                        // Переключаем режим отладки true / false
                        debugMode = !debugMode; //если debugMode был false (выключен), он становится true (включен), и наоборот
                        System.out.println("Режим debug теперь: " + (debugMode ? "ВКЛЮЧЕН" : "ВЫКЛЮЧЕН")); // если debugMode равен true, на экран выведется ВКЛЮЧЕН,
                        // а если false — ВЫКЛЮЧЕН
                        break;
                    default: //когда пользователь ввел несуществующую команду
                        System.out.println("Неизвестная команда! Попробуйте снова.");
                }
            } catch (Exception e) { // перехватываем любые исключения, выводя пользователю сообщение
                System.out.println("Внимание! Произошла ошибка: " + e.getMessage());

                // Режим debug: если активирован, дополнительно печатаем stack trace
                if (debugMode) { //если true, то:
                    System.out.println("\n--- НАЧАЛО STACK TRACE (DEBUG) ---");
                    e.printStackTrace(System.out); // выводим трассировку стека (полную цепочку вызоаоа) в консоль
                    System.out.println("--- КОНЕЦ STACK TRACE (DEBUG) ---\n");
                }
            }
        }
        scanner.close();
    }

    // Метод разбора строки/числа с обработкой некорректного формата, если буквы
    static int parseYear(String input) {
        try {
            return Integer.parseInt(input); // пытаемся перевести строку в int
        } catch (NumberFormatException e) {
            // Неверный формат -> выбрасываем IllegalArgumentException и передаем оригинальную ошибку как cause
            throw new IllegalArgumentException("Ошибка формата: '" + input + "' не является числом.", e);
        }
    }

    // Метод логирования успешных операций в файл
    private static void logToFile(String message) {
        try {
            Path path = Path.of("log.txt");
            String line = message + "\n";
            // Записываем в UTF-8, используя APPEND (дописывание новых строк в конец файла)
            Files.writeString(path, line, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Ошибка при работе с лог-файлом: " + e.getMessage());
        }
    }
}
