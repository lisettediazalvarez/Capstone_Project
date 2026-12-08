public class Patient {

    private String patientId;
    private String name;
    private int severityLevel;
    private int effectivePriority;
    private long arrivalTime;

    public Patient(String patientId, String name, int severityLevel) {
        if (severityLevel < 1 || severityLevel > 5) {
            throw new IllegalArgumentException("Severity must be between 1 and 5.");
        }

        this.patientId = patientId;
        this.name = name;
        this.severityLevel = severityLevel;
        this.effectivePriority = 6 - severityLevel;
        this.arrivalTime = System.currentTimeMillis();
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getSeverityLevel() {
        return severityLevel;
    }

    public int getEffectivePriority() {
        return effectivePriority;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    public void updatePriority(long currentTime, long waitInterval) {
        long waitingTime = currentTime - arrivalTime;
        long intervals = waitingTime / waitInterval;

        effectivePriority = (int) Math.max(1, (6 - severityLevel - intervals));
    }

    public String toString() {
        return "ID: " + patientId
                + " | Name: " + name
                + " | Severity: " + severityLevel
                + " | Priority: " + effectivePriority;
    }
}
