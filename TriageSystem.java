import java.util.ArrayList;
import java.util.HashMap;

public class TriageSystem {

    private ArrayList<Patient> patients;
    private HashMap<String, Patient> patientLookup;

    private static final long WAIT_INTERVAL = 5 * 60 * 1000;

    public TriageSystem() {
        patients = new ArrayList<>();
        patientLookup = new HashMap<>();
    }

    public void addPatient(Patient patient) {

        if (patientLookup.containsKey(patient.getPatientId())) {
            System.out.println("Patient ID already exists.");
            return;
        }

        patients.add(patient);
        patientLookup.put(patient.getPatientId(), patient);

        bubbleUp(patients.size() - 1);

        System.out.println("Patient added successfully.");
    }

    private void bubbleUp(int index) {

        while (index > 0) {

            int parent = (index - 1) / 2;

            if (comparePatients(
                    patients.get(index),
                    patients.get(parent)) < 0) {

                swap(index, parent);
                index = parent;

            } else {
                break;
            }
        }
    }


    private void bubbleDown(int index) {

        int size = patients.size();

        while (true) {

            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size &&
                    comparePatients(patients.get(left),
                    patients.get(smallest)) < 0) {
                smallest = left;
            }

            if (right < size &&
                    comparePatients(patients.get(right),
                    patients.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    private int comparePatients(Patient first, Patient second) {

        if (first.getEffectivePriority()
                != second.getEffectivePriority()) {

            return Integer.compare(
                    first.getEffectivePriority(),
                    second.getEffectivePriority());
        }

        return Long.compare(
                first.getArrivalTime(),
                second.getArrivalTime());
    }

    private void swap(int first, int second) {

        Patient temp = patients.get(first);

        patients.set(first, patients.get(second));
        patients.set(second, temp);
    }

    public Patient viewNextPatient() {

        if (patients.isEmpty()) {
            return null;
        }

        return patients.get(0);
    }

    
    public Patient processNextPatient() {

        if (patients.isEmpty()) {
            return null;
        }

        Patient nextPatient = patients.get(0);

        Patient lastPatient = patients.remove(patients.size() - 1);

        patientLookup.remove(nextPatient.getPatientId());

        if (!patients.isEmpty()) {
            patients.set(0, lastPatient);
            bubbleDown(0);
        }

        return nextPatient;
    }

    public Patient searchPatient(String id) {
        return patientLookup.get(id);
    }

    public void applyAgingRule() {

        long currentTime = System.currentTimeMillis();

        for (Patient patient : patients) {
            patient.updatePriority(currentTime, WAIT_INTERVAL);
        }

        // Rebuild the heap after priorities change
        for (int i = patients.size() / 2 - 1; i >= 0; i--) {
            bubbleDown(i);
        }
    }
    public void displayPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients are waiting.");
            return;
        }

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }
}