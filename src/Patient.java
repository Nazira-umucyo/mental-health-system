public class Patient extends Person{

    private String diagnosis;

    public Patient(String name, int age, String email, String diagnosis) {
        super(name, age, email);
        this.diagnosis = diagnosis;
    }
    public String getRole() {
        return "Patient"; }

    public String getDiagnosis() {
        return diagnosis;
    }
}
