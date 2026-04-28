public class Main {

    public static void main(String[] args) {

        Patient patient = new Patient("Mutesi Ange", 28, "mutesiange@email.com", "anxiety");

        Therapist therapist = new Therapist("Dr. Karangwa Pascal", 45, "p.karangwa@clinic.com", "anxiety disorders");

        patient.displayInfo();
        System.out.println("Diagnosis: " + patient.getDiagnosis());
        therapist.displayInfo();
        System.out.println("Specialty: " + therapist.getSpecialty());

        FileManager.saveToFile("clinic_data.txt", "Patient: " + patient.getName() + ", Age: " + patient.getAge() + ", Diagnosis: " + patient.getDiagnosis());
        FileManager.saveToFile("clinic_data.txt", "Therapist: " + therapist.getName() + ", Age: " + therapist.getAge() + ", Specialty: " + therapist.getSpecialty());

        System.out.println("reading from a file");
        FileManager.readFromFile("clinic_data.txt");
    }
}