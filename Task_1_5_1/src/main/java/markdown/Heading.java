package markdown;

/**
 * Заголовок H1–H6.
 */
public class Heading extends Element {

    private final int level;
    private final String content;

    /**
     * Создаёт заголовок.
     *
     * @param level   уровень 1–6
     * @param content текст
     */
    public Heading(int level, String content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень заголовка должен быть 1–6");
        }
        this.level = level;
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < level; i++) {
            sb.append('#');
        }
        return sb.append(' ').append(content).toString();
    }
}