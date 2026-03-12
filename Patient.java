import java.util.LinkedList;

/**
 * Represents a patient in the hospital management system.
 */
public class Patient {
    private final String id;
    private String name;
    private int age;
    private String disease;
    private String doctorAssigned;
    private final LinkedList<String> history = new LinkedList<>();

    public Patient(String id, String name, int age, String disease, String doctorAssigned) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.doctorAssigned = doctorAssigned;
        history.add("Patient created: " + name);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        history.add("Name updated to: " + name);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
        history.add("Age updated to: " + age);
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
        history.add("Disease updated to: " + disease);
    }

    public String getDoctorAssigned() {
        return doctorAssigned;
    }

    public void setDoctorAssigned(String doctorAssigned) {
        this.doctorAssigned = doctorAssigned;
        history.add("Doctor assigned: " + doctorAssigned);
    }

    public void addHistory(String note) {
        history.add(note);
    }

    public LinkedList<String> getHistory() {
        return history;
    }

    @Override
    public String toString() {
        return String.format("[ID=%s, Name=%s, Age=%d, Disease=%s, Doctor=%s]", id, name, age, disease, doctorAssigned);
    }
}
