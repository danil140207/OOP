package heapsort;

import java.util.Random;

/**
 * Замер времени heapsort на разных размерах — для проверки O(n log n).
 */
public final class Benchmark {

    private Benchmark() {
    }

    /**
     * Точка входа.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        int[] sizes = {1_000, 10_000, 100_000, 1_000_000};
        Random random = new Random(42);
        for (int size : sizes) {
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = random.nextInt();
            }
            long start = System.nanoTime();
            Heapsort.sort(array);
            long elapsed = System.nanoTime() - start;
            System.out.printf("n=%d, time=%.3f ms%n", size, elapsed / 1_000_000.0);
        }
    }
}