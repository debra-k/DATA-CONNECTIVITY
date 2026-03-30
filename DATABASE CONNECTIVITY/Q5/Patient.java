public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String diagnosis;
    private boolean admitted;

    public Patient(String patientId, String name, int age, String diagnosis) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
        this.admitted = false;
    }

    public void admit() {
        this.admitted = true;
    }

    public void discharge() {
        this.admitted = false;
    }

    public void updateDiagnosis(String newDiagnosis) {
        this.diagnosis = newDiagnosis;
    }

    public void displayPatientInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Admitted: " + admitted);
        System.out.println("--------------------------");
    }

    public String getPatientId() {
        return patientId;
    }

    public boolean isAdmitted() {
        return admitted;
    }
}