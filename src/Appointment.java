public class Appointment {
    private static int idCounter = 1;
    private final int appointmentId;
    private final Patient patient; // ассоциация
    private final Doctor doctor;   // ассоциация
    private final AppointmentDetails details; // композиция

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.appointmentId = idCounter++;
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public int getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public AppointmentDetails getDetails() { return details; }

    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        String patientName = (patient != null) ? patient.getName() + " (ID " + patient.getId() + ")" : "Unknown";
        String doctorInfo = (doctor != null)
                ? doctor.getName() + " [" + doctor.getSpecialization() + ", ID " + doctor.getId() + "]"
                : "Unknown";
        return "Appointment #" + appointmentId + " | Patient: " + patientName
                + " | Doctor: " + doctorInfo + " | " + details.formatShort();
    }
}