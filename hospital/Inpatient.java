package hospital;

public class Inpatient extends Patient {

        private String wardName;

        // Constructor
        public Inpatient(String patientId, String name, int age, String gender,
                         String diagnosis, String wardName) {

            // Calls the Patient class
            super(patientId, name, age, gender, diagnosis);
              this.wardName = wardName;}

        public String getWardName() {
            return wardName;}

        public void setWardName(String wardName) {
            this.wardName = wardName;}

        // Override the parent method
        @Override
        public String getDetails() {

            // Add Inpatient information to the Patient information
            return super.getDetails() +
                    ", Ward: " + wardName;
        }
    }

