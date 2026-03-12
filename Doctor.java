/**
 * Represents a doctor in the hospital management system.
 */
public class Doctor {
    private final String id;
    private String specialization;
    private boolean available;

    public Doctor(String id, String specialization, boolean available) {
        this.id = id;
        this.specialization = specialization;
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("[ID=%s, Specialization=%s, Available=%s]", id, specialization, available ? "Yes" : "No");
    }
}
