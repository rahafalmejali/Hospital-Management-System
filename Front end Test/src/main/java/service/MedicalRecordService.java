package service;

import model.MedicalRecord;
import repository.MedicalRecordRepository;

import java.time.LocalDateTime;
import java.util.List;

public class MedicalRecordService {

    private final MedicalRecordRepository repo = new MedicalRecordRepository();

    public void addRecord(int patientId, String diagnosis, String treatment, String username) {

        MedicalRecord record = new MedicalRecord(
                0,
                patientId,
                diagnosis,
                treatment,
                LocalDateTime.now().toString()
        );

        repo.save(record);

        SecurityService.logAction(username, "Added medical record for patient: " + patientId);
    }

    public List<MedicalRecord> getRecords(int patientId, String username) {
        SecurityService.logAction(username, "Viewed medical records for patient: " + patientId);
        return repo.findByPatientId(patientId);
    }
}