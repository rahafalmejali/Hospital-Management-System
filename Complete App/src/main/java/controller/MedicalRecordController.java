package controller;

import app.AppState;
import app.RouteGuard;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import service.MedicalRecordService;
import app.SceneManager;

public class MedicalRecordController {

    @FXML private TextField patientIdField;
    @FXML private TextField diagnosisField;
    @FXML private TextField treatmentField;
    @FXML private Label messageLabel;

    private final MedicalRecordService service = new MedicalRecordService();

    @FXML
public void goBack() {
    SceneManager.switchToDashboard();
}

    @FXML
    public void initialize() {
        RouteGuard.checkAuth();
    }

    @FXML
    public void addRecord() {
        try {
            int patientId = Integer.parseInt(patientIdField.getText());
            String diagnosis = diagnosisField.getText();
            String treatment = treatmentField.getText();

            service.addRecord(
                    patientId,
                    diagnosis,
                    treatment,
                    AppState.getCurrentUser().getUsername()
            );

            messageLabel.setText("Record added.");

        } catch (Exception e) {
            messageLabel.setText(e.getMessage());
        }
    }
}