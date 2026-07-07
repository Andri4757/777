package queue;

import java.util.LinkedList;
import model.Patient;

public class PatientQueue {

    private LinkedList<Patient> queue = new LinkedList<>();

    public void addPatient(Patient patient) {
        if (patient == null) return;
        queue.addLast(patient);
    }

    public Patient serveNext() {
        if (queue.isEmpty()) return null;
        return queue.removeFirst();
    }

    public void insertEmergency(Patient patient, int position) {
        if (patient == null) return;

        if (position < 0 || position > queue.size()) {
            System.out.println("Invalid position. Adding to front.");
            queue.addFirst(patient);
            return;
        }

        queue.add(position, patient);
    }

    public void printAll() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("--- Current Queue ---");
        for (int i = 0; i < queue.size(); i++) {
            System.out.println(i + ": " + queue.get(i));
        }
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }
}
