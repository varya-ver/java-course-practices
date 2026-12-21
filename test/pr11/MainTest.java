package pr11;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testSafeCounters() throws InterruptedException {
        // Проверяем, что synchronized и AtomicInteger дают точный эталон 400_000
        assertEquals(400_000, Main.runSynchronized());
        assertEquals(400_000, Main.runAtomic());
    }

    @Test
    void testIsPrimeAndCountPrimes() {
        // Проверяем поиск простых чисел на маленьких примерах
        assertFalse(Main.isPrime(1));
        assertTrue(Main.isPrime(2));
        assertTrue(Main.isPrime(7));
        assertFalse(Main.isPrime(9));
        assertEquals(4, Main.countPrimes(1, 10)); // простые от 1 до 10: 2, 3, 5, 7 (всего 4)
    }

    @Test
    void testParallelMatchesSingleThread() throws Exception {
        // Проверяем совпадение однопоточного эталона и результата из пула на [1; 60_000]
        int single = Main.countPrimes(1, 60_000);
        int parallel = Main.countPrimesParallel();
        assertEquals(single, parallel);
    }

    @Test
    void testMainRunsWithoutErrors() {
        // Проверяем, что вся программа выполняется и завершается без зависаний
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}
