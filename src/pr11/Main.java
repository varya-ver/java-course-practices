package pr11;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    static int sharedValue = 0; // общая переменная для Задания 2

    // Универсальный помощник: создаёт N потоков, запускает (start) и ждёт завершения (join)
    public static void runThreads(int count, Runnable task) throws InterruptedException {
        List<Thread> threads = new ArrayList<>(); // список потоков
        for (int i = 0; i < count; i++) {
            Thread t = new Thread(task); // создаём поток с задачей
            threads.add(t);              // запоминаем в список
            t.start();                   // запускаем поток параллельно
        }
        for (Thread t : threads) {
            t.join(); // заставляем main ждать, пока каждый поток доработает до конца
        }
    }

    // --- ЗАДАНИЕ 1: Потоки и join (K = 2 потока, M = 15 строк, тема campus) ---
    public static void printCampusMessages() throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 2; i++) { // запускаем 2 потока (printer-0 и printer-1)
            String id = "printer-" + i;
            Thread t = new Thread(() -> {
                for (int line = 1; line <= 15; line++) { // каждый печатает 15 строк
                    System.out.println("campus#" + id + "#" + line); // формат: тема#поток#номер
                }
            });
            threads.add(t);
            t.start(); // запускаем поток
        }
        for (Thread t : threads) {
            t.join(); // ждём завершения обоих потоков без пула
        }
    }

    // --- ЗАДАНИЕ 2: Гонка и её устранение (4 потока × 50_000 итераций, value += 2, эталон = 400_000) ---
    // Версия 1: Unsafe (небезопасная — из-за гонки потоков часть прибавлений теряется)
    public static int runUnsafe() throws InterruptedException {
        sharedValue = 0;
        runThreads(4, () -> {
            for (int i = 0; i < 50_000; i++) sharedValue += 2; // гонка потоков!
        });
        return sharedValue;
    }

    // Версия 2: Synchronized (замок пускает к переменной только по одному потоку)
    public static int runSynchronized() throws InterruptedException {
        sharedValue = 0;
        Object lock = new Object(); // объект-замок (монитор)
        runThreads(4, () -> {
            for (int i = 0; i < 50_000; i++) {
                synchronized (lock) { sharedValue += 2; } // потокобезопасный блок
            }
        });
        return sharedValue;
    }

    // Версия 3: AtomicInteger (специальный потокобезопасный класс из Java)
    public static int runAtomic() throws InterruptedException {
        AtomicInteger atomic = new AtomicInteger(0);
        runThreads(4, () -> {
            for (int i = 0; i < 50_000; i++) atomic.addAndGet(2); // атомарно прибавляем 2
        });
        return atomic.get();
    }

    // --- ЗАДАНИЕ 3: ExecutorService и Future (пул fixed(4), [1; 60_000], 6 сегментов, простые числа) ---
    // Проверка, является ли число простым
    public static boolean isPrime(int num) {
        if (num < 2) return false; // 0 и 1 не простые числа
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false; // нашли делитель — число не простое
        }
        return true; // делителей нет — число простое
    }

    // Подсчёт простых чисел на одном отрезке [from; to]
    public static int countPrimes(int from, int to) {
        int count = 0;
        for (int i = from; i <= to; i++) {
            if (isPrime(i)) count++;
        }
        return count;
    }

    // Параллельный подсчёт через пул fixed(4) и 6 сегментов-Callable
    public static int countPrimesParallel() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4); // создаём пул из 4 потоков
        List<Future<Integer>> futures = new ArrayList<>();      // список будущих результатов

        for (int s = 0; s < 6; s++) { // делим 60_000 на 6 сегментов по 10_000 чиселZw
            int from = s * 10_000 + 1; // начало сегмента: 1, 10001, 20001...
            int to = (s + 1) * 10_000; // конец сегмента: 10000, 20000, 30000...
            futures.add(pool.submit(() -> countPrimes(from, to))); // отправляем Callable в пул
        }

        int total = 0;
        for (Future<Integer> f : futures) {
            total += f.get(); // ждём результат каждого сегмента и суммируем
        }

        pool.shutdown(); // обязательно закрываем пул, чтобы программа завершилась без зависаний!
        System.out.println("Пул потоков завершён (isShutdown): " + pool.isShutdown());
        return total;
    }

    public static void main(String[] args) throws Exception {
        // 1. Потоки печати и join
        System.out.println("=== ЗАДАНИЕ 1: Потоки и join ===");
        printCampusMessages();

        // 2. Гонка потоков и её устранение
        System.out.println("\n=== ЗАДАНИЕ 2: Гонка и синхронизация (Эталон: 400000) ===");
        System.out.println("1) Unsafe результат:        " + runUnsafe());
        System.out.println("2) Synchronized результат:  " + runSynchronized());
        System.out.println("3) AtomicInteger результат: " + runAtomic());

        // 3. Пул fixed(4) и Future
        System.out.println("\n=== ЗАДАНИЕ 3: Пул fixed(4) и Future ===");
        int singleThread = countPrimes(1, 60_000); // однопоточный эталон
        int multiThread = countPrimesParallel();   // результат из пула
        System.out.println("Однопоточный эталон: " + singleThread);
        System.out.println("Результат из пула:   " + multiThread);
    }
}
