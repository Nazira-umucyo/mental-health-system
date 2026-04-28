public class Therapist extends Person {

    private String specialty;

    public Therapist(String name, int age, String email, String specialty) {
        super(name, age, email);
        this.specialty = specialty;
    }

    public String getRole() {
        return "Therapist";
    }

    public String getSpecialty() { return specialty; }

}