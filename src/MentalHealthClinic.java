import java.util.*;

public class MentalHealthClinic {

    private List<Patient> patients = new ArrayList<>();
    private Set<String> specialties = new HashSet<>();
    private Map<String, Therapist> therapists = new HashMap<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Patient added: " + patient.getName());
    }

    public void removePatient(Patient patient) {
        patients.remove(patient);
        System.out.println("Patient removed: " + patient.getName());
    }

    public void displayAllPatients() {
        System.out.println("--- All Patients ---");
        for (Patient p : patients) {
            System.out.println(p.getName() + " - " + p.getDiagnosis());
        }
    }

    public void addSpecialty(String specialty) {
        specialties.add(specialty);
        System.out.println("Specialty added: " + specialty);
    }

    public void displayAllSpecialties() {
        System.out.println("--- All Specialties ---");
        for (String s : specialties) {
            System.out.println(s);
        }
    }

    public void addTherapist(String id, Therapist therapist) {
        therapists.put(id, therapist);
        System.out.println("Therapist added: " + therapist.getName());
    }

    public void getTherapist(String id) {
        Therapist t = therapists.get(id);
        if (t != null) {
            System.out.println("Found therapist: " + t.getName());
        } else {
            System.out.println("No therapist found with ID: " + id);
        }
    }

    public void removeTherapist(String id) {
        therapists.remove(id);
        System.out.println("Therapist removed with ID: " + id);
    }

}
