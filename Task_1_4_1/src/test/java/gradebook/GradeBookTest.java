package gradebook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GradeBookTest {

    @Test
    void averageGradeEmpty() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertEquals(0.0, book.averageGrade());
    }

    @Test
    void averageGradeCalculated() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 1, Grade.GOOD));
        assertEquals(4.5, book.averageGrade());
    }

    @Test
    void addRecordReplacesDuplicate() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.GOOD));
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        assertEquals(1, book.getRecords().size());
        assertEquals(Grade.EXCELLENT, book.getRecords().get(0).getGrade());
    }

    @Test
    void invalidSemesterThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Record("Math", SubjectType.EXAM, 0, Grade.GOOD));
    }

    @Test
    void invalidSubjectThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Record("", SubjectType.EXAM, 1, Grade.GOOD));
    }

    @Test
    void currentSemesterIsMax() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.GOOD));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 3, Grade.GOOD));
        assertEquals(3, book.currentSemester());
    }
}