package markdown;

import java.util.ArrayList;
import java.util.List;

/**
 * Список задач (чек-лист).
 */
public class TaskList extends Element {

    private final List<Task> tasks = new ArrayList<>();

    /**
     * Добавляет задачу.
     *
     * @param text     текст
     * @param complete выполнено?
     * @return this
     */
    public TaskList addTask(String text, boolean complete) {
        tasks.add(new Task(text, complete));
        return this;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        for (Task t : tasks) {
            sb.append("- [").append(t.complete ? 'x' : ' ').append("] ")
              .append(t.text).append('\n');
        }
        return sb.toString().trim();
    }

    private static final class Task {
        final String text;
        final boolean complete;

        Task(String text, boolean complete) {
            this.text = text;
            this.complete = complete;
        }
    }
}