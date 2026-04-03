package service;

import model.Patient;
import repository.PatientRepository;
import util.Validator;

import java.util.List;

public class PatientService {

    private final PatientRepository repo = new PatientRepository();

    public void addPatient(String name, int age, String medicalData, String username) {

        if (!Validator.isValidName(name) || !Validator.isValidAge(age)) {
            throw new RuntimeException("Invalid patient data.");
        }

        String encrypted = SecurityService.encrypt(medicalData);

        Patient patient = new Patient(0, name, age, encrypted);
        repo.save(patient);

        SecurityService.logAction(username, "Added patient: " + name);
    }

    public Patient getPatient(int id, String username) {
        Patient patient = repo.findById(id);

        if (patient == null) {
            throw new RuntimeException("Patient not found.");
        }

        String decrypted = SecurityService.decrypt(patient.getEncryptedData());
        patient.setEncryptedData(decrypted);

        SecurityService.logAction(username, "Viewed patient ID: " + id);

        return patient;
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public void updatePatient(int id, String name, int age, String medicalData, String username) {

        if (!Validator.isValidName(name) || !Validator.isValidAge(age)) {
            throw new RuntimeException("Invalid input.");
        }

        String encrypted = SecurityService.encrypt(medicalData);

        Patient patient = new Patient(id, name, age, encrypted);
        repo.update(patient);

        SecurityService.logAction(username, "Updated patient ID: " + id);
    }
}