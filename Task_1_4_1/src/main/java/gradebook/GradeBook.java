package gradebook;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Электронная зачётная книжка студента.
 */
public class GradeBook {

    private final List<Record> records = new ArrayList<>();
    private EducationForm form;

    /**
     * Создаёт пустую зачётную книжку.
     *
     * @param form форма обучения
     */
    public GradeBook(EducationForm form) {
        if (form == null) {
            throw new IllegalArgumentException("Форма обучения обязательна");
        }
        this.form = form;
    }

    /**
     * Текущая форма обучения.
     *
     * @return форма
     */
    public EducationForm getForm() {
        return form;
    }

    /**
     * Добавляет запись (или обновляет оценку, если дисциплина уже есть).
     *
     * @param record запись
     */
    public void addRecord(Record record) {
        if (record == null) {
            throw new IllegalArgumentException("Запись обязательна");
        }
        records.removeIf(r -> r.getSubject().equals(record.getSubject())
                && r.getSemester() == record.getSemester()
                && r.getType() == record.getType());
        records.add(record);
    }

    /**
     * Все записи.
     *
     * @return список записей
     */
    public List<Record> getRecords() {
        return List.copyOf(records);
    }

    /**
     * Средний балл по всем оценкам.
     *
     * @return средний балл или 0.0, если записей нет
     */
    public double averageGrade() {
        if (records.isEmpty()) {
            return 0.0;
        }
        return records.stream()
                .mapToInt(r -> r.getGrade().getValue())
                .average()
                .orElse(0.0);
    }

    /**
     * Максимальный семестр в книжке.
     *
     * @return номер семестра или 0, если записей нет
     */
    public int currentSemester() {
        return records.stream()
                .mapToInt(Record::getSemester)
                .max()
                .orElse(0);
    }

    /**
     * Можно ли перевестись с платного на бюджет.
     *
     * @return true, если форма платная и за последние 2 сессии нет троек по экзаменам
     */
    public boolean canTransferToBudget() {
        if (form != EducationForm.PAID) {
            return false;
        }
        int current = currentSemester();
        if (current == 0) {
            return false;
        }
        int fromSemester = Math.max(1, current - 1);
        return records.stream()
                .filter(r -> r.getType() == SubjectType.EXAM)
                .filter(r -> r.getSemester() >= fromSemester)
                .allMatch(r -> r.getGrade() != Grade.SATISFACTORY
                        && r.getGrade().isPositive());
    }

    /**
     * Можно ли получить красный диплом (прогноз по текущим оценкам).
     *
     * @return true, если условия выполнены
     */
    public boolean canGetRedDiploma() {
        if (records.isEmpty()) {
            return false;
        }
        long excellent = records.stream()
                .filter(r -> r.getGrade() == Grade.EXCELLENT)
                .count();
        if (excellent * 100.0 / records.size() < 75.0) {
            return false;
        }
        boolean hasSatisfactory = records.stream()
                .anyMatch(r -> r.getGrade() == Grade.SATISFACTORY);
        if (hasSatisfactory) {
            return false;
        }
        return records.stream()
                .filter(r -> r.getType() == SubjectType.COURSEWORK)
                .allMatch(r -> r.getGrade() == Grade.EXCELLENT);
    }

    /**
     * Можно ли получить повышенную стипендию в текущем семестре.
     *
     * @return true, если в текущем семестре все оценки 4 или 5
     */
    public boolean canGetIncreasedScholarship() {
        int current = currentSemester();
        if (current == 0) {
            return false;
        }
        List<Record> currentSemesterRecords = records.stream()
                .filter(r -> r.getSemester() == current)
                .collect(Collectors.toList());
        if (currentSemesterRecords.isEmpty()) {
            return false;
        }
        return currentSemesterRecords.stream()
                .allMatch(r -> r.getGrade() == Grade.EXCELLENT
                        || r.getGrade() == Grade.GOOD);
    }

    /**
     * Переводит на бюджет (если возможно).
     *
     * @return true, если перевод выполнен
     */
    public boolean transferToBudget() {
        if (canTransferToBudget()) {
            form = EducationForm.BUDGET;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("GradeBook{form=").append(form).append(", records=[\n");
        records.stream()
                .sorted(Comparator.comparingInt(Record::getSemester)
                        .thenComparing(Record::getSubject))
                .forEach(r -> sb.append("  ").append(r).append('\n'));
        return sb.append("]}").toString();
    }
}