package markdown;

/**
 * Цитата.
 */
public class Quote extends Element {

    private final String content;

    /**
     * Создаёт цитату.
     *
     * @param content текст цитаты
     */
    public Quote(String content) {
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        return "> " + content;
    }
}