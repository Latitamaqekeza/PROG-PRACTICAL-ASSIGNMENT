package hospital;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HospitalSystem hospital = new HospitalSystem();

        while (true) {
            System.out.println("\n--- Hospital Patient System ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Display Beds");
            System.out.println("4. Allocate Bed");
            System.out.println("5. Release Bed");
            System.out.println("6. Find Patient");
            System.out.println("7. Delete Patient");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter a number!");
                continue;
            }

            if (choice == 1) {
                // ID - exactly 4 chars, any chars
                System.out.print("Enter ID: ");
                String id = scanner.nextLine();
                while (id.length() != 13) {
                    System.out.print("Invalid! ID must be exactly 13 characters. Try again: ");
                    id = scanner.nextLine();
                }

                // Name - any number of characters, but not empty
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                while (name.trim().isEmpty()) {
                    System.out.print("Name cannot be empty. Enter Name: ");
                    name = scanner.nextLine();
                }

                // Age
                System.out.print("Enter Age: ");
                int age;
                try {
                    age = Integer.parseInt(scanner.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid age, set to 0");
                    age = 0;
                }

                // Gender - only Male or Female
                System.out.print("Enter Gender (Male/Female): ");
                String gender = scanner.nextLine();
                while (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
                    System.out.print("Invalid! Gender must be Male or Female. Try again: ");
                    gender = scanner.nextLine();
                }

                // Diagnosis
                System.out.print("Enter Diagnosis: ");
                String diagnosis = scanner.nextLine();
                while (diagnosis.trim().isEmpty()) {
                    System.out.print("Diagnosis cannot be empty. Enter Diagnosis: ");
                    diagnosis = scanner.nextLine();
                }

                Patient patient = new Patient(id, name, age, gender, diagnosis);
                boolean added = hospital.registerPatient(patient);
                if (added) {
                    System.out.println("Patient registered successfully!");
                } else {
                    System.out.println("Failed - ID already exists or invalid!");
                }

            } else if (choice == 2) {
                hospital.displayPatients();

            } else if (choice == 3) {
                hospital.displayBeds();

            } else if (choice == 4) {
                System.out.print("Enter Patient ID: ");
                String id = scanner.nextLine();
                System.out.print("Enter Row: ");
                int row = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter Column: ");
                int col = Integer.parseInt(scanner.nextLine());
                boolean ok = hospital.allocateBed(id, row, col);
                if (ok) System.out.println("Bed allocated!");
                else System.out.println("Failed to allocate bed.");

            } else if (choice == 5) {
                System.out.print("Enter Row: ");
                int row = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter Column: ");
                int col = Integer.parseInt(scanner.nextLine());
                boolean ok = hospital.releaseBed(row, col);
                if (ok) System.out.println("Bed released!");
                else System.out.println("Failed to release.");

            } else if (choice == 6) {
                System.out.print("Enter ID to find: ");
                String id = scanner.nextLine();
                Patient found = hospital.findPatient(id);
                if (found != null) {
                    hospital.patientReport(id);
                } else {
                    System.out.println("Patient not found!");
                }

            } else if (choice == 7) {
                System.out.print("Enter ID to delete: ");
                String id = scanner.nextLine();
                boolean ok = hospital.deletePatient(id);
                if (ok) System.out.println("Patient deleted!");
                else System.out.println("Patient not found!");

            } else if (choice == 8) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}