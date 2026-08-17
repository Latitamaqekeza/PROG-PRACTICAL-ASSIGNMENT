package hospital;

public class Patient {

        // Private attributes for encapsulation
        private String patientId;
        private String name;
        private int age;
        private String gender;
        private String diagnosis;

        // Constructor
        public Patient(String patientId, String name, int age,
                       String gender, String diagnosis) {

            this.patientId = patientId;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.diagnosis = diagnosis;
        }

        // Get
        public String getPatientId() {
            return patientId;}

        public String getName() {
            return name;}

        public int getAge() {
            return age;}

        public String getGender() {
            return gender;}

        public String getDiagnosis() {
            return diagnosis;}

        //Set
        public void setName(String name) {
            this.name = name;}

        public void setAge(int age) {
            this.age = age;}

        public void setGender(String gender) {
            this.gender = gender;}

        public void setDiagnosis(String diagnosis) {
            this.diagnosis = diagnosis;}

        // Method to display patient information
        public String getDetails() {
            return "ID: " + patientId +
                    ", Name: " + name +
                    ", Age: " + age +
                    ", Gender: " + gender +
                    ", Diagnosis: " + diagnosis;
        }
    }

