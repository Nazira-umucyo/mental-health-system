public class Therapist extends Person {

    private String specialty;

    public Therapist(String name, int age, String email, String specialty) {
        super(name, age, email);

        if (name == null || name.isEmpty()) {
            throw new InvalidTherapistDataException("Therapist name cannot be empty");
        }
        if (age < 0 || age > 120) {
            throw new InvalidTherapistDataException("Therapist age is not valid");
        }
        if (specialty == null || specialty.isEmpty()) {
            throw new InvalidTherapistDataException("Specialty cannot be empty");
        }
        this.specialty = specialty;
    }

    public String getRole() {
        return "Therapist";
    }

    public String getSpecialty() { return specialty; }

}