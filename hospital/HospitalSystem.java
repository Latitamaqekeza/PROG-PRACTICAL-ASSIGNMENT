package hospital;

import java.util.ArrayList;
import java.util.Comparator;

    public class HospitalSystem {

        // Stores registered patients
        private ArrayList<Patient> patients = new ArrayList<>();

        // 3 rows and 4 columns of hospital bedsy
        private Patient[][] beds = new Patient[3][4];

        // New patient
        public boolean registerPatient(Patient patient) {

            // Prevent duplicate Patient IDs
            if (findPatient(patient.getPatientId()) != null) {
                return false;}

            patients.add(patient);
            return true;}

        // Find a patient using their ID
        public Patient findPatient(String id) {

            for (Patient p : patients) {
                if (p.getPatientId().equalsIgnoreCase(id)) {
                    return p;
                }
            }
            return null;
        }

        public boolean updatePatient(String id, String name, int age, String gender, String diagnosis) {
            Patient p = findPatient(id);

            if (p == null) {
                return false;
            }

            p.setName(name);
            p.setAge(age);
            p.setGender(gender);
            p.setDiagnosis(diagnosis);

            return true;
        }
        // Delete patient
        public boolean deletePatient(String id) {
            Patient p = findPatient(id);

            if (p == null) {
                return false;
            }

            patients.remove(p);
            return true;
        }

        // Allocate bed to a patient
        public boolean allocateBed(String id, int row, int column) {
            Patient p = findPatient(id);

            if (p == null || beds[row][column] != null) {
                return false;
            }

            beds[row][column] = p;
            return true;
        }

        // Release a bed
        public boolean releaseBed(int row, int column) {

            if (beds[row][column] == null) {
                return false;
            }

            beds[row][column] = null;
            return true;
        }

        // Display hospital beds
        public void displayBeds() {

            System.out.println("\n--- Ward Beds ---");

            for (int i = 0; i < beds.length; i++) {

                for (int j = 0; j < beds[i].length; j++) {

                    if (beds[i][j] == null) {
                        System.out.print("[Available] ");
                    } else {
                        System.out.print("[" +
                                beds[i][j].getPatientId() + "] ");
                    }
                }

                System.out.println();
            }
        }

        // Display patient records
        public void displayPatients() {

            System.out.println("\n--- Patients ---");

            for (Patient p : patients) {
                System.out.println(p.getDetails());
            }
        }

        // Generate patient report
        public void patientReport(String id) {

            Patient p = findPatient(id);

            if (p != null) {
                System.out.println("\n--- Patient Report ---");
                System.out.println(p.getDetails());
            } else {
                System.out.println("Patient not found.");
            }
        }

        // Display bed occupancy
        public void occupancyReport() {

            int occupied = 0;

            for (int i = 0; i < beds.length; i++) {
                for (int j = 0; j < beds[i].length; j++) {

                    if (beds[i][j] != null) {
                        occupied++;
                    }
                }
            }

            int total = beds.length * beds[0].length;
            int available = total - occupied;

            System.out.println("\n--- Bed Occupancy ---");
            System.out.println("Total beds: " + total);
            System.out.println("Occupied beds: " + occupied);
            System.out.println("Available beds: " + available);
            System.out.println("Occupancy: " +
                    (occupied * 100.0 / total) + "%");
        }

        // Sort patients by name
        public void sortPatients() {

            patients.sort(Comparator.comparing(Patient::getName));

            System.out.println("\n--- Sorted Patients ---");

            for (Patient p : patients) {
                System.out.println(p.getDetails());
            }
        }
    }

