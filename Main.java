import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TriageSystem triage = new TriageSystem();

        boolean running = true;

        while (running) {

            System.out.println("\n=== Hospital Emergency Room Triage ===");
            System.out.println("1. Add Patient");
            System.out.println("2. View Next Patient");
            System.out.println("3. Process Next Patient");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Waiting Patients");
            System.out.println("6. Apply Aging Rule");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter patient ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter patient name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter severity (1-5): ");
                    int severity = scanner.nextInt();
                    scanner.nextLine();

                    if (severity < 1 || severity > 5) {
                        System.out.println("Please enter a severity from 1 to 5.");
                        break;
                    }

                    Patient patient = new Patient(id, name, severity);
                    triage.addPatient(patient);
                    break;

                case 2:
                    Patient next = triage.viewNextPatient();

                    if (next == null) {
                        System.out.println("No patients are waiting.");
                    } else {
                        System.out.println("Next patient: " + next);
                    }
                    break;

                case 3:
                    Patient treated = triage.processNextPatient();

                    if (treated == null) {
                        System.out.println("No patients to process.");
                    } else {
                        System.out.println("Now treating: " + treated);
                    }
                    break;

                case 4:
                    System.out.print("Enter patient ID to search: ");
                    String searchId = scanner.nextLine();

                    Patient found = triage.searchPatient(searchId);

                    if (found == null) {
                        System.out.println("Patient not found.");
                    } else {
                        System.out.println("Patient found: " + found);
                    }
                    break;

                case 5:
                    triage.displayPatients();
                    break;

                case 6:
                    triage.applyAgingRule();
                    System.out.println("Aging rule applied.");
                    break;

                case 7:
                    running = false;
                    System.out.println("Exiting the program.");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }
}