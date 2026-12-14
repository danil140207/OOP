package markdown;

import java.util.ArrayList;
import java.util.List;

/**
 * Таблица Markdown с выравниванием и лимитом строк.
 */
public class Table extends Element {

    /** Выравнивание по левому краю. */
    public static final String ALIGN_LEFT = "left";
    /** Выравнивание по правому краю. */
    public static final String ALIGN_RIGHT = "right";
    /** Выравнивание по центру. */
    public static final String ALIGN_CENTER = "center";

    private final List<String[]> rows;
    private final String[] alignments;
    private final int rowLimit;

    private Table(List<String[]> rows, String[] alignments, int rowLimit) {
        this.rows = rows;
        this.alignments = alignments;
        this.rowLimit = rowLimit;
    }

    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }
        int cols = rows.get(0).length;
        final int rowCount = rows.size();

        StringBuilder sb = new StringBuilder();

        sb.append("| ");
        for (int c = 0; c < cols; c++) {
            sb.append(rows.get(0)[c]).append(" | ");
        }
        sb.append('\n');

        sb.append("| ");
        for (int c = 0; c < cols; c++) {
            String a = c < alignments.length ? alignments[c] : ALIGN_LEFT;
            if (ALIGN_RIGHT.equals(a)) {
                sb.append("-----:| ");
            } else if (ALIGN_CENTER.equals(a)) {
                sb.append(":-----:| ");
            } else {
                sb.append("------ | ");
            }
        }
        sb.append('\n');

        int end = rowLimit > 0 ? Math.min(rowCount, rowLimit + 1) : rowCount;
        for (int r = 1; r < end; r++) {
            sb.append("| ");
            for (int c = 0; c < cols; c++) {
                sb.append(rows.get(r)[c]).append(" | ");
            }
            sb.append('\n');
        }
        return sb.toString().trim();
    }

    /**
     * Builder для таблицы.
     */
    public static class Builder {

        private final List<String[]> rows = new ArrayList<>();
        private final List<String> alignments = new ArrayList<>();
        private int rowLimit;

        /**
         * Устанавливает выравнивание колонок.
         *
         * @param alignments выравнивания
         * @return this
         */
        public Builder withAlignments(String... alignments) {
            this.alignments.clear();
            for (String a : alignments) {
                this.alignments.add(a);
            }
            return this;
        }

        /**
         * Устанавливает лимит строк.
         *
         * @param rowLimit лимит
         * @return this
         */
        public Builder withRowLimit(int rowLimit) {
            this.rowLimit = rowLimit;
            return this;
        }

        /**
         * Добавляет строку.
         *
         * @param cells ячейки (String или Element)
         * @return this
         */
        public Builder addRow(Object... cells) {
            String[] row = new String[cells.length];
            for (int i = 0; i < cells.length; i++) {
                if (cells[i] instanceof Element) {
                    row[i] = ((Element) cells[i]).toMarkdown();
                } else {
                    row[i] = String.valueOf(cells[i]);
                }
            }
            rows.add(row);
            return this;
        }

        /**
         * Собирает таблицу.
         *
         * @return Table
         */
        public Table build() {
            return new Table(rows, alignments.toArray(new String[0]), rowLimit);
        }
    }
}
