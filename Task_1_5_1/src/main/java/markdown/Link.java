package markdown;

/**
 * Ссылка.
 */
public class Link extends Element {

    private final String text;
    private final String url;

    /**
     * Создаёт ссылку.
     *
     * @param text текст ссылки
     * @param url  адрес
     */
    public Link(String text, String url) {
        this.text = text;
        this.url = url;
    }

    @Override
    public String toMarkdown() {
        return "[" + text + "](" + url + ")";
    }
}