package gradebook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GradeBookExtraTest {

    @Test
    void gradeValues() {
        assertEquals(5, Grade.EXCELLENT.getValue());
        assertEquals(4, Grade.GOOD.getValue());
        assertEquals(3, Grade.SATISFACTORY.getValue());
        assertEquals(2, Grade.FAIL.getValue());
    }

    @Test
    void gradeIsPositive() {
        assertTrue(Grade.EXCELLENT.isPositive());
        assertTrue(Grade.GOOD.isPositive());
        assertTrue(Grade.SATISFACTORY.isPositive());
        assertFalse(Grade.FAIL.isPositive());
    }

    @Test
    void recordGettersAndEquals() {
        final Record r1 = new Record("Math", SubjectType.EXAM, 1, Grade.GOOD);
        final Record r2 = new Record("Math", SubjectType.EXAM, 1, Grade.GOOD);
        assertEquals("Math", r1.getSubject());
        assertEquals(SubjectType.EXAM, r1.getType());
        assertEquals(1, r1.getSemester());
        assertEquals(Grade.GOOD, r1.getGrade());
        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertEquals(r1, r1);
        assertNotEquals(r1, null);
    }

    @Test
    void recordNotEqualsDifferentSubject() {
        final Record r1 = new Record("Math", SubjectType.EXAM, 1, Grade.GOOD);
        final Record r3 = new Record("Physics", SubjectType.EXAM, 1, Grade.GOOD);
        assertNotEquals(r1, r3);
    }

    @Test
    void recordToString() {
        final Record r = new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT);
        assertNotNull(r.toString());
        assertTrue(r.toString().contains("Math"));
    }

    @Test
    void nullFormThrows() {
        try {
            new GradeBook(null);
            throw new AssertionError("Ожидалось исключение");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void nullRecordThrows() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        try {
            book.addRecord(null);
            throw new AssertionError("Ожидалось исключение");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void currentSemesterEmpty() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertEquals(0, book.currentSemester());
    }

    @Test
    void redDiplomaEmpty() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertFalse(book.canGetRedDiploma());
    }

    @Test
    void scholarshipEmpty() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertFalse(book.canGetIncreasedScholarship());
    }

    @Test
    void transferAlreadyBudget() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        assertFalse(book.transferToBudget());
        assertEquals(EducationForm.BUDGET, book.getForm());
    }

    @Test
    void transferEmpty() {
        final GradeBook book = new GradeBook(EducationForm.PAID);
        assertFalse(book.canTransferToBudget());
    }

    @Test
    void toStringContainsFormAndRecords() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        final String s = book.toString();
        assertTrue(s.contains("GradeBook"));
        assertTrue(s.contains("BUDGET"));
        assertTrue(s.contains("Math"));
    }

    @Test
    void getRecordsIsImmutable() {
        final GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        try {
            book.getRecords().add(new Record("Physics", SubjectType.EXAM, 1, Grade.GOOD));
            throw new AssertionError("Ожидалось UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            assertNotNull(e);
        }
    }
}