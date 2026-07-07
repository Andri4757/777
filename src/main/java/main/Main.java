package main;

import java.util.Scanner;

import history.PatientHistory;
import model.Patient;
import model.PatientRecord;
import queue.PatientQueue;

public class Main {

    public static void main(String[] args) {
        PatientQueue queue = new PatientQueue();
        PatientHistory history = new PatientHistory();
        seedHistory(history);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose option: ");

            switch (choice) {
                case 1 -> addPatient(scanner, queue);
                case 2 -> serveNext(queue);
                case 3 -> insertEmergency(scanner, queue);
                case 4 -> queue.printAll();
                case 5 -> history.printCurrent();
                case 6 -> history.next();
                case 7 -> history.previous();
                case 8 -> history.printNewest();
                case 9 -> history.printOldest();
                case 0 -> {
                    System.out.println("Thank you for using the Patient Management System.");
                    running = false;
                }
                default -> System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== Patient Management System ==========");
        System.out.println("1. Add Patient");
        System.out.println("2. Serve Next Patient");
        System.out.println("3. Insert Emergency Patient");
        System.out.println("4. Print Waiting Queue");
        System.out.println("5. Show Current History Record");
        System.out.println("6. Next History Record");
        System.out.println("7. Previous History Record");
        System.out.println("8. Show Newest Record");
        System.out.println("9. Show Oldest Record");
        System.out.println("0. Exit");
        System.out.println("===============================================");
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static void addPatient(Scanner scanner, PatientQueue queue) {
        int id = readInt(scanner, "Enter patient ID: ");

        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();

        System.out.print("Enter reason for visit: ");
        String reason = scanner.nextLine();

        queue.addPatient(new Patient(id, name, reason));
        System.out.println("Patient successfully added.");
    }

    private static void serveNext(PatientQueue queue) {
        Patient patient = queue.serveNext();

        if (patient == null) {
            System.out.println("No patients are waiting.");
        } else {
            System.out.println("Now serving:");
            System.out.println(patient);
        }
    }

    private static void insertEmergency(Scanner scanner, PatientQueue queue) {
        int id = readInt(scanner, "Enter patient ID: ");

        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();

        System.out.print("Enter reason for visit: ");
        String reason = scanner.nextLine();

        int position = readInt(scanner, "Enter emergency position: ");

        queue.insertEmergency(new Patient(id, name, reason), position);
        System.out.println("Emergency patient inserted successfully.");
    }

    private static void seedHistory(PatientHistory history) {
        history.addRecord(new PatientRecord("2026-01-01", "Flu", "Rest and fluids"));
        history.addRecord(new PatientRecord("2026-01-05", "Cold", "Medication"));
        history.addRecord(new PatientRecord("2026-01-10", "Minor injury", "Bandaged"));
        history.addRecord(new PatientRecord("2026-01-15", "Checkup", "Routine checkup completed"));
        history.addRecord(new PatientRecord("2026-01-20", "Allergy", "Antihistamines"));
        history.addRecord(new PatientRecord("2026-01-25", "Headache", "Painkillers"));
        history.addRecord(new PatientRecord("2026-02-01", "Stomach pain", "Diet change"));
        history.addRecord(new PatientRecord("2026-02-05", "Back pain", "Physiotherapy"));
        history.addRecord(new PatientRecord("2026-02-10", "Infection", "Antibiotics"));
        history.addRecord(new PatientRecord("2026-02-15", "Follow-up", "Condition improved"));
    }
}