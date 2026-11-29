package gradebook;

import java.util.Objects;

/**
 * Запись в зачётной книжке: дисциплина, тип, семестр, оценка.
 */
public final class Record {

    private final String subject;
    private final SubjectType type;
    private final int semester;
    private final Grade grade;

    /**
     * Создаёт запись.
     *
     * @param subject  название дисциплины
     * @param type     тип (экзамен, дифзачёт, ...)
     * @param semester номер семестра
     * @param grade    оценка
     */
    public Record(String subject, SubjectType type, int semester, Grade grade) {
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Название дисциплины обязательно");
        }
        if (type == null || grade == null) {
            throw new IllegalArgumentException("Тип и оценка обязательны");
        }
        if (semester < 1) {
            throw new IllegalArgumentException("Семестр должен быть ≥ 1");
        }
        this.subject = subject;
        this.type = type;
        this.semester = semester;
        this.grade = grade;
    }

    /**
     * Название дисциплины.
     *
     * @return название
     */
    public String getSubject() {
        return subject;
    }

    /**
     * Тип дисциплины.
     *
     * @return тип
     */
    public SubjectType getType() {
        return type;
    }

    /**
     * Номер семестра.
     *
     * @return семестр
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Оценка.
     *
     * @return оценка
     */
    public Grade getGrade() {
        return grade;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Record)) {
            return false;
        }
        Record record = (Record) o;
        return semester == record.semester
                && subject.equals(record.subject)
                && type == record.type
                && grade == record.grade;
    }

    @Override
    public int hashCode() {
        return Objects.hash(subject, type, semester, grade);
    }

    @Override
    public String toString() {
        return subject + " (" + type + ", сем. " + semester + "): " + grade;
    }
}