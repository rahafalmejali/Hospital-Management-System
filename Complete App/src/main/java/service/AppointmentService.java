package service;

import model.Appointment;
import repository.AppointmentRepository;

import java.util.List;

public class AppointmentService {

    private final AppointmentRepository repo = new AppointmentRepository();

    public void schedule(int patientId, String date, String time, String username) {

        Appointment appt = new Appointment(0, patientId, date, time);
        repo.save(appt);

        SecurityService.logAction(username, "Scheduled appointment for patient: " + patientId);
    }

    public List<Appointment> getAppointments(int patientId) {
        return repo.findByPatientId(patientId);
    }

    public void cancel(int appointmentId, String username) {
        repo.delete(appointmentId);
        SecurityService.logAction(username, "Cancelled appointment ID: " + appointmentId);
    }
}