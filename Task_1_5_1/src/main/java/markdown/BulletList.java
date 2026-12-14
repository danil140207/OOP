package markdown;

import java.util.ArrayList;
import java.util.List;

/**
 * Маркированный список.
 */
public class BulletList extends Element {

    private final List<String> items = new ArrayList<>();

    /**
     * Добавляет элемент списка.
     *
     * @param item текст
     * @return this
     */
    public BulletList addItem(String item) {
        items.add(item);
        return this;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        for (String item : items) {
            sb.append("- ").append(item).append('\n');
        }
        return sb.toString().trim();
    }
}