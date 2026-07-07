package history;

import model.PatientRecord;

public class PatientHistory {

    private static class Node {
        PatientRecord record;
        Node next;
        Node prev;

        Node(PatientRecord record) {
            this.record = record;
        }
    }

    private Node head;
    private Node tail;
    private Node current;
    private int size = 0;

    public void addRecord(PatientRecord record) {
        if (record == null) return;

        Node node = new Node(record);
        if (head == null) {
            head = tail = current = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
            current = tail;
        }
        size++;
    }

    public PatientRecord getCurrent() {
        return current == null ? null : current.record;
    }

    public void printCurrent() {
        if (current == null) System.out.println("No records.");
        else System.out.println(current.record);
    }

    public void next() {
        if (current == null) return;
        if (current.next != null) {
            current = current.next;
        } else {
            System.out.println("Already at newest record.");
        }
        printCurrent();
    }

    public void previous() {
        if (current == null) return;
        if (current.prev != null) {
            current = current.prev;
        } else {
            System.out.println("Already at oldest record.");
        }
        printCurrent();
    }

    public void printNewest() {
        if (tail == null) return;
        current = tail;
        printCurrent();
    }

    public void printOldest() {
        if (head == null) return;
        current = head;
        printCurrent();
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
}
