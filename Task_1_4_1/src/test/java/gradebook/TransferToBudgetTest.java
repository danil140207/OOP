package gradebook;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransferToBudgetTest {

    @Test
    void cannotTransferOnBudget() {
        GradeBook book = new GradeBook(EducationForm.BUDGET);
        book.addRecord(new Record("Math", SubjectType.EXAM, 1, Grade.EXCELLENT));
        assertFalse(book.canTransferToBudget());
    }

    @Test
    void canTransferIfNoSatisfactoryInLastTwoSessions() {
        GradeBook book = new GradeBook(EducationForm.PAID);
        book.addRecord(new Record("Math", SubjectType.EXAM, 3, Grade.SATISFACTORY));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 4, Grade.GOOD));
        book.addRecord(new Record("History", SubjectType.EXAM, 5, Grade.EXCELLENT));
        assertTrue(book.canTransferToBudget());
    }

    @Test
    void cannotTransferIfSatisfactoryInLastSessions() {
        GradeBook book = new GradeBook(EducationForm.PAID);
        book.addRecord(new Record("Math", SubjectType.EXAM, 4, Grade.SATISFACTORY));
        book.addRecord(new Record("Physics", SubjectType.EXAM, 5, Grade.GOOD));
        assertFalse(book.canTransferToBudget());
    }

    @Test
    void satisfactoryInDiffCreditAllowed() {
        GradeBook book = new GradeBook(EducationForm.PAID);
        book.addRecord(new Record("Math", SubjectType.EXAM, 4, Grade.GOOD));
        book.addRecord(new Record("Physics", SubjectType.DIFF_CREDIT, 4, Grade.SATISFACTORY));
        book.addRecord(new Record("History", SubjectType.EXAM, 5, Grade.EXCELLENT));
        assertTrue(book.canTransferToBudget());
    }

    @Test
    void transferChangesForm() {
        GradeBook book = new GradeBook(EducationForm.PAID);
        book.addRecord(new Record("Math", SubjectType.EXAM, 4, Grade.GOOD));
        assertTrue(book.transferToBudget());
        assertEquals(EducationForm.BUDGET, book.getForm());
    }

    @Test
    void transferFailsIfNotPossible() {
        GradeBook book = new GradeBook(EducationForm.PAID);
        book.addRecord(new Record("Math", SubjectType.EXAM, 5, Grade.SATISFACTORY));
        assertFalse(book.transferToBudget());
        assertEquals(EducationForm.PAID, book.getForm());
    }
}