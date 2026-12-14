package markdown;

/**
 * Блок кода.
 */
public class CodeBlock extends Element {

    private final String language;
    private final String code;

    /**
     * Создаёт блок кода.
     *
     * @param language язык (может быть пустым)
     * @param code     код
     */
    public CodeBlock(String language, String code) {
        this.language = language == null ? "" : language;
        this.code = code;
    }

    @Override
    public String toMarkdown() {
        return "```" + language + "\n" + code + "\n```";
    }
}