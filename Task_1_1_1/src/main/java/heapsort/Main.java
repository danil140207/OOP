package heapsort;

import java.util.Arrays;

/**
 * Демонстрация heapsort.
 */
public final class Main {

    private Main() {
    }

    /**
     * Точка входа.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        int[] array = {5, 4, 3, 2, 1};
        Heapsort.sort(array);
        System.out.println(Arrays.toString(array));
    }
}