import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * A simple console-based hospital management system demonstrating the requested data structures.
 */
public class HospitalManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final PatientManager patientManager = new PatientManager();
    private static final DoctorBST doctorTree = new DoctorBST();
    private static final AppointmentScheduler scheduler = new AppointmentScheduler();
    private static final BillingManager billingManager = new BillingManager();

    public static void main(String[] args) {
        System.out.println("=== Hospital Management & Patient Data Information System ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> managePatients();
                case "2" -> manageDoctors();
                case "3" -> scheduleAppointment();
                case "4" -> processNextAppointment();
                case "5" -> manageBilling();
                case "0" -> {
                    running = false;
                    System.out.println("Goodbye.");
                }
                default -> System.out.println("Unknown option. Please choose again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Patient Management");
        System.out.println("2) Doctor Management");
        System.out.println("3) Schedule Appointment");
        System.out.println("4) View/Process Next Appointment");
        System.out.println("5) Billing / Undo-Redo");
        System.out.println("0) Exit");
        System.out.print("> ");
    }

    private static void managePatients() {
        while (true) {
            System.out.println();
            System.out.println("Patient Management:");
            System.out.println("  1) Add patient");
            System.out.println("  2) View patient details");
            System.out.println("  3) List all patients");
            System.out.println("  4) Add patient history entry");
            System.out.println("  0) Back");
            System.out.print(" > ");
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> addPatient();
                case "2" -> viewPatient();
                case "3" -> patientManager.listPatients();
                case "4" -> addPatientHistory();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private static void addPatient() {
        System.out.print("Patient ID: ");
        String id = scanner.nextLine().trim();
        if (patientManager.getPatient(id) != null) {
            System.out.println("ID already exists.");
            return;
        }
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Age: ");
        int age = parseInt(scanner.nextLine().trim(), 0);
        System.out.print("Disease: ");
        String disease = scanner.nextLine().trim();
        System.out.print("Doctor assigned (ID): ");
        String docId = scanner.nextLine().trim();
        Patient p = new Patient(id, name, age, disease, docId);
        if (patientManager.addPatient(p)) {
            System.out.println("Patient added: " + p);
        } else {
            System.out.println("Failed to add patient.");
        }
    }

    private static void viewPatient() {
        System.out.print("Patient ID: ");
        String id = scanner.nextLine().trim();
        Patient p = patientManager.getPatient(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println(p);
        System.out.println("History:");
        p.getHistory().forEach(h -> System.out.println("  - " + h));
    }

    private static void addPatientHistory() {
        System.out.print("Patient ID: ");
        String id = scanner.nextLine().trim();
        Patient p = patientManager.getPatient(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.print("History note: ");
        String note = scanner.nextLine().trim();
        p.addHistory(note);
        System.out.println("Added history entry.");
    }

    private static void manageDoctors() {
        while (true) {
            System.out.println();
            System.out.println("Doctor Management:");
            System.out.println("  1) Add doctor");
            System.out.println("  2) Find doctor by ID");
            System.out.println("  3) List all doctors");
            System.out.println("  0) Back");
            System.out.print(" > ");
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> addDoctor();
                case "2" -> findDoctor();
                case "3" -> doctorTree.traverseInOrder();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private static void addDoctor() {
        System.out.print("Doctor ID: ");
        String id = scanner.nextLine().trim();
        if (doctorTree.search(id) != null) {
            System.out.println("Doctor ID already exists.");
            return;
        }
        System.out.print("Specialization: ");
        String spec = scanner.nextLine().trim();
        System.out.print("Available (true/false): ");
        boolean available = Boolean.parseBoolean(scanner.nextLine().trim());
        Doctor d = new Doctor(id, spec, available);
        if (doctorTree.insert(d)) {
            System.out.println("Doctor added: " + d);
        } else {
            System.out.println("Failed to add doctor.");
        }
    }

    private static void findDoctor() {
        System.out.print("Doctor ID: ");
        String id = scanner.nextLine().trim();
        Doctor d = doctorTree.search(id);
        if (d == null) {
            System.out.println("Doctor not found.");
            return;
        }
        System.out.println(d);
    }

    private static void scheduleAppointment() {
        System.out.print("Patient ID: ");
        String patientId = scanner.nextLine().trim();
        if (patientManager.getPatient(patientId) == null) {
            System.out.println("Unknown patient ID.");
            return;
        }
        System.out.print("Doctor ID: ");
        String doctorId = scanner.nextLine().trim();
        if (doctorTree.search(doctorId) == null) {
            System.out.println("Unknown doctor ID.");
            return;
        }
        System.out.print("Appointment date & time (yyyy-MM-dd HH:mm): ");
        String dateTimeStr = scanner.nextLine().trim();
        LocalDateTime dateTime;
        try {
            dateTime = LocalDateTime.parse(dateTimeStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        } catch (Exception e) {
            System.out.println("Invalid date/time.");
            return;
        }
        System.out.print("Emergency (true/false): ");
        boolean emergency = Boolean.parseBoolean(scanner.nextLine().trim());
        int severity = 0;
        if (emergency) {
            System.out.print("Severity (1-10): ");
            severity = parseInt(scanner.nextLine().trim(), 1);
        }
        Appointment appt = new Appointment(patientId, doctorId, dateTime, emergency, severity);
        scheduler.schedule(appt);
        System.out.println("Scheduled: " + appt);
    }

    private static void processNextAppointment() {
        System.out.println();
        scheduler.printPending();
        System.out.print("Process next appointment? (y/n): ");
        String choose = scanner.nextLine().trim().toLowerCase();
        if (!choose.equals("y")) {
            return;
        }
        Appointment next = scheduler.nextAppointment();
        if (next == null) {
            System.out.println("No appointments pending.");
            return;
        }
        System.out.println("Processing: " + next);
    }

    private static void manageBilling() {
        while (true) {
            System.out.println();
            System.out.println("Billing System:");
            System.out.println("  1) Apply charge / payment");
            System.out.println("  2) Undo last operation");
            System.out.println("  3) Redo last undone");
            System.out.println("  4) View balance & history");
            System.out.println("  0) Back");
            System.out.print(" > ");
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> applyBilling();
                case "2" -> billingManager.undo();
                case "3" -> billingManager.redo();
                case "4" -> {
                    System.out.println("Balance: " + billingManager.getBalance());
                    billingManager.printHistory();
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("Unknown option.");
            }
        }
    }

    private static void applyBilling() {
        System.out.print("Description: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Amount (use negative for payments): ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid amount.");
            return;
        }
        billingManager.apply(new BillingOperation(desc, amount));
    }

    private static int parseInt(String text, int defaultValue) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
