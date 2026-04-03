package dto;

public class AppointmentDTO {

    private int patientId;
    private String date;
    private String time;

    public AppointmentDTO() {}

    public AppointmentDTO(int patientId, String date, String time) {
        this.patientId = patientId;
        this.date = date;
        this.time = time;
    }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}