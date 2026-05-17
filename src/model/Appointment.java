package model;

public class Appointment {

    private int id;
    private int patientId;
    private int doctorId;
    private String appointmentTime;
    private String status;

    private String doctorName;
    private String patientName;

    public Appointment(int id, int patientId, int doctorId, String appointmentTime, String status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentTime = appointmentTime;
        this.status = status;
    }

    public Appointment(int patientId, int doctorId, String appointmentTime, String status) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentTime = appointmentTime;
        this.status = status;
    }

    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getAppointmentTime() { return appointmentTime; }
    public String getStatus() { return status; }

    public String getDoctorName() { return doctorName; }
    public String getPatientName() { return patientName; }

    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
}