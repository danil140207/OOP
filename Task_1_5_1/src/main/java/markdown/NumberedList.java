package markdown;

import java.util.ArrayList;
import java.util.List;

/**
 * Нумерованный список.
 */
public class NumberedList extends Element {

    private final List<String> items = new ArrayList<>();

    /**
     * Добавляет элемент списка.
     *
     * @param item текст
     * @return this
     */
    public NumberedList addItem(String item) {
        items.add(item);
        return this;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (String item : items) {
            sb.append(i++).append(". ").append(item).append('\n');
        }
        return sb.toString().trim();
    }
}