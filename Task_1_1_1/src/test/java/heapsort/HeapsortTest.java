package heapsort;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HeapsortTest {

    @Test
    void sortsSimpleArray() {
        int[] array = {5, 4, 3, 2, 1};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void sortsAlreadySorted() {
        int[] array = {1, 2, 3, 4, 5};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void sortsReverseSorted() {
        int[] array = {5, 4, 3, 2, 1};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void sortsWithDuplicates() {
        int[] array = {3, 1, 3, 2, 1, 2};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{1, 1, 2, 2, 3, 3}, array);
    }

    @Test
    void sortsSingleElement() {
        int[] array = {42};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{42}, array);
    }

    @Test
    void sortsEmpty() {
        int[] array = {};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{}, array);
    }

    @Test
    void sortsNegative() {
        int[] array = {-3, -1, -2, 0, 2, 1};
        Heapsort.sort(array);
        assertArrayEquals(new int[]{-3, -2, -1, 0, 1, 2}, array);
    }

    @Test
    void nullThrows() {
        assertThrows(IllegalArgumentException.class, () -> Heapsort.sort(null));
    }

    @Test
    void sortsRandomArrays() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int[] array = new int[random.nextInt(100)];
            for (int i = 0; i < array.length; i++) {
                array[i] = random.nextInt(1000) - 500;
            }
            int[] expected = Arrays.copyOf(array, array.length);
            Arrays.sort(expected);
            Heapsort.sort(array);
            assertArrayEquals(expected, array);
        }
    }

    @Test
    void sortedArrayIsNonDecreasing() {
        Random random = new Random(7);
        int[] array = new int[500];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(10_000);
        }
        Heapsort.sort(array);
        for (int i = 1; i < array.length; i++) {
            assertTrue(array[i - 1] <= array[i]);
        }
    }
}