import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

import model.Patient;
import queue.PatientQueue;

public class PatientQueueTest {

    @Test
    void testFifoServeNext() {
        PatientQueue queue = new PatientQueue();

        queue.addPatient(new Patient(1, "Ana", "Flu"));
        queue.addPatient(new Patient(2, "Eda", "Injury"));

        Patient first = queue.serveNext();
        assertEquals(1, first.getId());

        Patient second = queue.serveNext();
        assertEquals(2, second.getId());
    }

    @Test
    void testServeEmptyQueue() {
        PatientQueue queue = new PatientQueue();
        assertNull(queue.serveNext());
    }

    @Test
    void testEmergencyInsert() {
        PatientQueue queue = new PatientQueue();

        queue.addPatient(new Patient(1, "Ana", "Flu"));
        queue.addPatient(new Patient(2, "Eda", "Injury"));

        queue.insertEmergency(new Patient(99, "EMERGENCY", "Critical"), 0);

        Patient first = queue.serveNext();
        assertEquals(99, first.getId());
    }
}
