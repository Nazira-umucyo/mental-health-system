public class Main {

    public static void main(String[] args) {

        Patient patient = new Patient("Mutesi Ange", 28, "mutesiange@email.com", "anxiety");

        Therapist therapist = new Therapist("Dr. Karangwa Pascal", 45, "p.karangwa@clinic.com", "anxiety disorders");

        patient.displayInfo();
        System.out.println("Diagnosis: " + patient.getDiagnosis());
        therapist.displayInfo();
        System.out.println("Specialty: " + therapist.getSpecialty());
    }
}