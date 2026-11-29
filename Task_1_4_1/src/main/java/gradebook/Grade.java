package gradebook;

/**
 * Оценка по дисциплине.
 */
public enum Grade {

    /** Отлично. */
    EXCELLENT(5),
    /** Хорошо. */
    GOOD(4),
    /** Удовлетворительно. */
    SATISFACTORY(3),
    /** Неудовлетворительно. */
    FAIL(2);

    private final int value;

    Grade(int value) {
        this.value = value;
    }

    /**
     * Числовое значение оценки.
     *
     * @return 5, 4, 3 или 2
     */
    public int getValue() {
        return value;
    }

    /**
     * Проверяет, является ли оценка положительной (не 2).
     *
     * @return true, если оценка ≥ 3
     */
    public boolean isPositive() {
        return this != FAIL;
    }
}