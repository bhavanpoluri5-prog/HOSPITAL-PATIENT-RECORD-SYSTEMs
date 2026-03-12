import java.util.HashMap;
import java.util.Map;

/**
 * Manages patients using a HashMap for quick lookup by ID.
 */
public class PatientManager {
    private final Map<String, Patient> patients = new HashMap<>();

    public boolean addPatient(Patient patient) {
        if (patients.containsKey(patient.getId())) {
            return false;
        }
        patients.put(patient.getId(), patient);
        return true;
    }

    public Patient getPatient(String id) {
        return patients.get(id);
    }

    public boolean removePatient(String id) {
        return patients.remove(id) != null;
    }

    public void listPatients() {
        if (patients.isEmpty()) {
            System.out.println("(no patients registered)");
            return;
        }
        patients.values().forEach(p -> System.out.println("  - " + p));
    }
}
