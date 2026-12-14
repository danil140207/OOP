package markdown;

/**
 * Изображение.
 */
public class Image extends Element {

    private final String alt;
    private final String url;

    /**
     * Создаёт изображение.
     *
     * @param alt альтернативный текст
     * @param url адрес
     */
    public Image(String alt, String url) {
        this.alt = alt;
        this.url = url;
    }

    @Override
    public String toMarkdown() {
        return "![" + alt + "](" + url + ")";
    }
}