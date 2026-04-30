public class Patient extends Person{

    private String diagnosis;

    public Patient(String name, int age, String email, String diagnosis) {
        super(name, age, email);

        if (name == null || name.isEmpty()) {
            throw new InvalidPatientDataException("Patient name cannot be empty");
        }
        if (age < 0 || age > 120) {
            throw new InvalidPatientDataException("Patient age is not valid");
        }
        if (diagnosis == null || diagnosis.isEmpty()) {
            throw new InvalidPatientDataException("Diagnosis cannot be empty");
        }
        this.diagnosis = diagnosis;
    }
    public String getRole() {
        return "Patient"; }

    public String getDiagnosis() {
        return diagnosis;
    }
}
