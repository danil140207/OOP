package markdown;

/**
 * Текстовый элемент с форматированием.
 */
public class Text extends Element {

    private final String content;

    /**
     * @param content текст
     */
    public Text(String content) {
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        return content;
    }

    /** Жирный текст. */
    public static class Bold extends Element {
        private final String content;

        /**
         * @param content текст
         */
        public Bold(String content) {
            this.content = content;
        }

        @Override
        public String toMarkdown() {
            return "**" + content + "**";
        }
    }

    /** Курсив. */
    public static class Italic extends Element {
        private final String content;

        /**
         * @param content текст
         */
        public Italic(String content) {
            this.content = content;
        }

        @Override
        public String toMarkdown() {
            return "*" + content + "*";
        }
    }

    /** Зачёркнутый. */
    public static class Strikethrough extends Element {
        private final String content;

        /**
         * @param content текст
         */
        public Strikethrough(String content) {
            this.content = content;
        }

        @Override
        public String toMarkdown() {
            return "~~" + content + "~~";
        }
    }

    /** Однострочный код. */
    public static class Code extends Element {
        private final String content;

        /**
         * @param content код
         */
        public Code(String content) {
            this.content = content;
        }

        @Override
        public String toMarkdown() {
            return "`" + content + "`";
        }
    }
}