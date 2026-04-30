public class Main {

    public static void main(String[] args) {

        Patient patient = null;
        Therapist therapist = null;

        try {
            patient = new Patient("Mutesi Ange", 28, "mutesiange@email.com", "anxiety");
            therapist = new Therapist("Dr. Karangwa Pascal", 45, "p.karangwa@clinic.com", "anxiety disorders");

            patient.displayInfo();
            System.out.println("Diagnosis: " + patient.getDiagnosis());
            therapist.displayInfo();
            System.out.println("Specialty: " + therapist.getSpecialty());

            FileManager.saveToFile("clinic_data.txt", "Patient: " + patient.getName() + ", Age: " + patient.getAge() + ", Diagnosis: " + patient.getDiagnosis());
            FileManager.saveToFile("clinic_data.txt", "Therapist: " + therapist.getName() + ", Age: " + therapist.getAge() + ", Specialty: " + therapist.getSpecialty());

            System.out.println("reading from a file");
            FileManager.readFromFile("clinic_data.txt");

        } catch (InvalidPatientDataException e) {
            System.out.println("Patient error: " + e.getMessage());
        } catch (InvalidTherapistDataException e) {
            System.out.println("Therapist error: " + e.getMessage());
        }

        System.out.println("- Testing invalid data -");
        try {
            Patient invalid = new Patient("", 28, "test@email.com", "anxiety");
        } catch (InvalidPatientDataException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        try {
            Patient invalid = new Patient("Test", -5, "test@email.com", "anxiety");
        } catch (InvalidPatientDataException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        try {
            Therapist invalid = new Therapist("Dr. Test", 40, "test@clinic.com", "");
        } catch (InvalidTherapistDataException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        System.out.println("- Testing Collections -");
        MentalHealthClinic clinic = new MentalHealthClinic();

        Patient patient2 = new Patient("Mugisha Eric", 30, "eric@email.com", "depression");
        clinic.addPatient(patient);
        clinic.addPatient(patient2);
        clinic.displayAllPatients();

        clinic.removePatient(patient2);
        clinic.displayAllPatients();

        clinic.addSpecialty("anxiety disorders");
        clinic.addSpecialty("depression");
        clinic.addSpecialty("anxiety disorders");
        clinic.displayAllSpecialties();

        clinic.addTherapist("T001", therapist);
        clinic.getTherapist("T001");
        clinic.getTherapist("T002");
        clinic.removeTherapist("T001");
    }
}