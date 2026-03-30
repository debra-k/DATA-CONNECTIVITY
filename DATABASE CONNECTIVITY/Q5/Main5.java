public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("P001", "Alice", 30, "Flu");
        Patient p2 = new Patient("P002", "Bob", 45, "Fracture");
        Patient p3 = new Patient("P003", "Charlie", 52, "Pneumonia");
        Patient p4 = new Patient("P004", "Diana", 28, "Migraine");

        HospitalWard ward = new HospitalWard();

        ward.admitPatient(p1);
        ward.admitPatient(p2);
        ward.admitPatient(p3);

        ward.dischargePatient("P002");

        Patient patientToUpdate = ward.findPatient("P003");
        if (patientToUpdate != null) {
            patientToUpdate.updateDiagnosis("Recovery from Pneumonia");
        }

        ward.listAdmittedPatients();
    }
}