import java.time.LocalDateTime;

/**
 * Represents an appointment request.
 */
public class Appointment {
    private final String patientId;
    private final String doctorId;
    private final LocalDateTime dateTime;
    private final boolean emergency;
    private final int severity;

    public Appointment(String patientId, String doctorId, LocalDateTime dateTime, boolean emergency, int severity) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.dateTime = dateTime;
        this.emergency = emergency;
        this.severity = severity;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public boolean isEmergency() {
        return emergency;
    }

    public int getSeverity() {
        return severity;
    }

    @Override
    public String toString() {
        return String.format("[patient=%s, doctor=%s, when=%s, emergency=%s, severity=%d]",
                patientId, doctorId, dateTime, emergency ? "YES" : "no", severity);
    }

    /**
     * Minimal main() to allow running this class directly for quick sanity checks.
     */
    public static void main(String[] args) {
        Appointment a = new Appointment("P001", "D001", LocalDateTime.now().plusDays(1), true, 8);
        System.out.println("Sample appointment: " + a);
    }
}
