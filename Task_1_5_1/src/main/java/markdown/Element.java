package markdown;

import java.util.Objects;

/**
 * Базовый элемент Markdown.
 */
public abstract class Element {

    /**
     * Сериализует элемент в Markdown-строку.
     *
     * @return Markdown-представление
     */
    public abstract String toMarkdown();

    @Override
    public String toString() {
        return toMarkdown();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Element)) {
            return false;
        }
        Element other = (Element) o;
        return Objects.equals(this.toMarkdown(), other.toMarkdown());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(toMarkdown());
    }
}