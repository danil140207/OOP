package heapsort;

/**
 * Пирамидальная сортировка (heapsort).
 */
public final class Heapsort {

    private Heapsort() {
    }

    /**
     * Сортирует массив по возрастанию.
     *
     * @param array массив (может быть пустым, но не null)
     * @throws IllegalArgumentException если array == null
     */
    public static void sort(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        int n = array.length;
        if (n < 2) {
            return;
        }
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(array, i, n);
        }
        for (int end = n - 1; end > 0; end--) {
            swap(array, 0, end);
            siftDown(array, 0, end);
        }
    }

    /**
     * Восстанавливает свойство max-heap для поддерева с корнем i.
     *
     * @param array массив
     * @param i     индекс корня
     * @param size  размер кучи
     */
    private static void siftDown(int[] array, int i, int size) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;
            if (left < size && array[left] > array[largest]) {
                largest = left;
            }
            if (right < size && array[right] > array[largest]) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            swap(array, i, largest);
            i = largest;
        }
    }

    private static void swap(int[] array, int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}