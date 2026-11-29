package gradebook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        Record r1 = new Record("Math", SubjectType.EXAM, 1, Grade.GOOD);
        Record r2 = new Record("Math", SubjectType.EXAM, 1, Grade.GOOD);
        Record r3 = new Record("Physics", SubjectType.EXAM, 1, Grade.GOOD);
        assertEquals("Math", r1.getSubject());
        assertEquals(SubjectType.EXAM, r1.getType());
        assertEquals(1, r1.getSemester());
        assertEquals(Grade.GOOD, r1.getGrade());
        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, r3);
        assertNotEquals(r1, null);
        assertEquals(r1, r1);
    }

    @Test
    void recordToString() {
        Record r = new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT);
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
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        try {
            book.addRecord(null);
            throw new AssertionError("Ожидалось исключение");
        } catch (IllegalArgumentException e) {
            assertNotNull(e.getMessage());
        }
    }

    @Test
    void currentSemesterEmpty() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertEquals(0, book.currentSemester());
    }

    @Test
    void redDiplomaEmpty() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertFalse(book.canGetRedDiploma());
    }

    @Test
    void scholarshipEmpty() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        assertFalse(book.canGetIncreasedScholarship());
    }

    @Test
    void transferAlreadyBudget() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        assertFalse(book.transferToBudget());
        assertEquals(EducationForm.BUDGET, book.getForm());
    }

    @Test
    void transferEmpty() {
        GradeBook book = new GradeBook(EducationForm.PAID);
        assertFalse(book.canTransferToBudget());
    }

    @Test
    void toStringContainsFormAndRecords() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        String s = book.toString();
        assertTrue(s.contains("GradeBook"));
        assertTrue(s.contains("BUDGET"));
        assertTrue(s.contains("Math"));
    }

    @Test
    void getRecordsIsImmutable() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        try {
            book.getRecords().add(new Record("Physics", SubjectType.EXAM, 1, Grade.GOOD));
            throw new AssertionError("Ожидалось UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            // ожидаемо — список immutable
        }
    }}
