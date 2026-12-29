public class Department {
    private String name;
    private final Doctor[] doctors;
    private int doctorCount;

    public Department(String name, int capacity) {
        this.name = (name != null && !name.trim().isEmpty()) ? name.trim() : "General";
        this.doctors = new Doctor[Math.max(capacity, 1)];
        this.doctorCount = 0;
    }

    public String getName() { return name; }

    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty()) return false;
        this.name = name.trim();
        return true;
    }

    public boolean addDoctor(Doctor doctor) {
        if (doctor == null || doctorCount >= doctors.length) return false;
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i] == doctor) return false; // без дубликатов
        }
        doctors[doctorCount++] = doctor;
        return true;
    }

    public void displayInfo() {
        System.out.println("Department: " + name + " (Doctors: " + doctorCount + ")");
        for (int i = 0; i < doctorCount; i++) {
            System.out.println("  - " + doctors[i]);
        }
    }
}