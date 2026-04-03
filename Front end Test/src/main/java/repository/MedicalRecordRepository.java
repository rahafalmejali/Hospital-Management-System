package repository;

import db.Database;
import model.MedicalRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordRepository {

    public void save(MedicalRecord record) {
        String sql = "INSERT INTO medical_records(patientId, diagnosis, treatment, createdAt) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, record.getPatientId());
            stmt.setString(2, record.getDiagnosis());
            stmt.setString(3, record.getTreatment());
            stmt.setString(4, record.getCreatedAt());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<MedicalRecord> findByPatientId(int patientId) {
        List<MedicalRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM medical_records WHERE patientId = ?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(new MedicalRecord(
                        rs.getInt("id"),
                        rs.getInt("patientId"),
                        rs.getString("diagnosis"),
                        rs.getString("treatment"),
                        rs.getString("createdAt")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}