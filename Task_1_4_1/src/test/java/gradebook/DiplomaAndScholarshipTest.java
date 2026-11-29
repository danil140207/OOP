package gradebook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DiplomaAndScholarshipTest {

    @Test
    void redDiplomaWhen75PercentExcellent() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("History", SubjectType.EXAM, 2, Grade.EXCELLENT));
        book.addRecord(new Record("English", SubjectType.EXAM, 2, Grade.GOOD));
        book.addRecord(new Record("Coursework", SubjectType.COURSEWORK, 3, Grade.EXCELLENT));
        assertTrue(book.canGetRedDiploma());
    }

    @Test
    void noRedDiplomaIfLessThan75Percent() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 1, Grade.GOOD));
        book.addRecord(new Record("History", SubjectType.EXAM, 2, Grade.GOOD));
        book.addRecord(new Record("English", SubjectType.EXAM, 2, Grade.GOOD));
        book.addRecord(new Record("Coursework", SubjectType.COURSEWORK, 3, Grade.EXCELLENT));
        assertFalse(book.canGetRedDiploma());
    }

    @Test
    void noRedDiplomaIfSatisfactory() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 1, Grade.SATISFACTORY));
        book.addRecord(new Record("History", SubjectType.EXAM, 2, Grade.EXCELLENT));
        book.addRecord(new Record("Coursework", SubjectType.COURSEWORK, 3, Grade.EXCELLENT));
        assertFalse(book.canGetRedDiploma());
    }

    @Test
    void noRedDiplomaIfCourseworkNotExcellent() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("History", SubjectType.EXAM, 2, Grade.EXCELLENT));
        book.addRecord(new Record("Coursework", SubjectType.COURSEWORK, 3, Grade.GOOD));
        assertFalse(book.canGetRedDiploma());
    }

    @Test
    void increasedScholarshipIfAllGoodOrExcellent() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 2, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 2, Grade.GOOD));
        assertTrue(book.canGetIncreasedScholarship());
    }

    @Test
    void noScholarshipIfSatisfactory() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 2, Grade.SATISFACTORY));
        assertFalse(book.canGetIncreasedScholarship());
    }

    @Test
    void noScholarshipIfNoCurrentSemesterRecords() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 2, Grade.GOOD));
        book.addRecord(new Record("History", SubjectType.EXAM, 3, Grade.SATISFACTORY));
        assertFalse(book.canGetIncreasedScholarship());
    }
}