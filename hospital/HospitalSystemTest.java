package hospital;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalSystemTest {

    // Test patient registration
    @Test
    public void testRegisterPatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P001",
                "John",
                25,
                "Male",
                "Flu"
        );

        assertTrue(hospital.registerPatient(patient));
    }

    // Test duplicate Patient IDs
    @Test
    public void testDuplicatePatientId() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient1 = new Patient(
                "P001",
                "John",
                25,
                "Male",
                "Flu"
        );

        Patient patient2 = new Patient(
                "P001",
                "Mary",
                30,
                "Female",
                "Fever"
        );

        hospital.registerPatient(patient1);

        assertFalse(hospital.registerPatient(patient2));
    }

    // Test searching for a patient
    @Test
    public void testSearchPatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P002",
                "Mary",
                30,
                "Female",
                "Fever"
        );

        hospital.registerPatient(patient);

        assertNotNull(hospital.findPatient("P002"));
    }

    // Test updating a patient
    @Test
    public void testUpdatePatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P003",
                "Peter",
                20,
                "Male",
                "Cold"
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.updatePatient(
                "P003",
                "Peter Smith",
                21,
                "Male",
                "Flu"
        ));

        assertEquals("Peter Smith",
                hospital.findPatient("P003").getName());
    }

    // Test deleting a patient
    @Test
    public void testDeletePatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P004",
                "Sarah",
                28,
                "Female",
                "Flu"
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.deletePatient("P004"));

        assertNull(hospital.findPatient("P004"));
    }

    // Test bed allocation
    @Test
    public void testAllocateBed() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P005",
                "James",
                40,
                "Male",
                "Fever"
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.allocateBed(
                "P005", 0, 0
        ));
    }

    // Test that two patients cannot use the same bed
    @Test
    public void testOccupiedBed() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient1 = new Patient(
                "P006",
                "John",
                25,
                "Male",
                "Flu"
        );

        Patient patient2 = new Patient(
                "P007",
                "Mary",
                30,
                "Female",
                "Fever"
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        hospital.allocateBed("P006", 0, 0);

        assertFalse(hospital.allocateBed(
                "P007", 0, 0
        ));
    }

    // Test releasing a bed
    @Test
    public void testReleaseBed() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P008",
                "David",
                35,
                "Male",
                "Cold"
        );

        hospital.registerPatient(patient);

        hospital.allocateBed("P008", 1, 1);

        assertTrue(hospital.releaseBed(1, 1));
    }

    // Test inheritance and method overriding
    @Test
    public void testInpatient() {

        Inpatient patient = new Inpatient(
                "P009",
                "Alice",
                32,
                "Female",
                "Pneumonia",
                "Ward A"
        );

        String details = patient.getDetails();

        assertTrue(details.contains("Ward A"));
    }
}