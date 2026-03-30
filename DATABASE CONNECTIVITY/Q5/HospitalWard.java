public class HospitalWard {
    private Patient[] patients;
    private int count;

    public HospitalWard() {
        this.patients = new Patient[20];
        this.count = 0;
    }

    public boolean admitPatient(Patient p) {
        if (count >= patients.length) {
            System.out.println("Ward is full. Cannot admit more patients.");
            return false;
        }
        if (findPatient(p.getPatientId()) != null) {
            System.out.println("Patient with ID " + p.getPatientId() + " is already in the ward.");
            return false;
        }
        p.admit();
        patients[count++] = p;
        System.out.println("Admitted patient " + p.getPatientId() + " to the ward.");
        return true;
    }

    public boolean dischargePatient(String patientId) {
        for (int i = 0; i < count; i++) {
            if (patients[i].getPatientId().equals(patientId)) {
                patients[i].discharge();
                System.out.println("Discharged patient " + patientId + " from the ward.");
                patients[i] = patients[count - 1];
                patients[count - 1] = null;
                count--;
                return true;
            }
        }
        System.out.println("Patient " + patientId + " not found in the ward.");
        return false;
    }

    public void listAdmittedPatients() {
        if (count == 0) {
            System.out.println("No patients are currently admitted.");
            return;
        }
        System.out.println("Currently admitted patients:");
        System.out.println("=============================");
        for (int i = 0; i < count; i++) {
            patients[i].displayPatientInfo();
        }
    }

    public Patient findPatient(String patientId) {
        for (int i = 0; i < count; i++) {
            if (patients[i].getPatientId().equals(patientId)) {
                return patients[i];
            }
        }
        return null;
    }
}