import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import history.PatientHistory;
import model.PatientRecord;

public class PatientHistoryTest {

    @Test
    void testNavigation() {
        PatientHistory history = new PatientHistory();

        PatientRecord r1 = new PatientRecord("2026-07-01", "Flu", "Rest");
        PatientRecord r2 = new PatientRecord("2026-07-02", "Cold", "Medication");
        PatientRecord r3 = new PatientRecord("2026-07-03", "Injury", "Bandage");

        history.addRecord(r1);
        history.addRecord(r2);
        history.addRecord(r3);

        assertEquals("2026-07-03", history.getCurrent().getVisitDate());

        history.previous();
        assertEquals("2026-07-02", history.getCurrent().getVisitDate());

        history.previous();
        assertEquals("2026-07-01", history.getCurrent().getVisitDate());

        history.previous();
        assertEquals("2026-07-01", history.getCurrent().getVisitDate());

        history.next();
        assertEquals("2026-07-02", history.getCurrent().getVisitDate());

        history.next();
        assertEquals("2026-07-03", history.getCurrent().getVisitDate());

        history.next();
        assertEquals("2026-07-03", history.getCurrent().getVisitDate());
    }
}
