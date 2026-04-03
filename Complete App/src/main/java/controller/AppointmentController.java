package controller;

import app.AppState;
import app.RouteGuard;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import service.AppointmentService;
import app.SceneManager;

public class AppointmentController {

    @FXML private TextField patientIdField;
    @FXML private TextField dateField;
    @FXML private TextField timeField;
    @FXML private Label messageLabel;

    private final AppointmentService service = new AppointmentService();

    @FXML
    public void initialize() {
        RouteGuard.checkAuth();
    }

    @FXML
public void goBack() {
    SceneManager.switchToDashboard();
}

    @FXML
    public void scheduleAppointment() {
        try {
            int patientId = Integer.parseInt(patientIdField.getText());
            String date = dateField.getText();
            String time = timeField.getText();

            service.schedule(
                    patientId,
                    date,
                    time,
                    AppState.getCurrentUser().getUsername()
            );

            messageLabel.setText("Appointment scheduled.");

        } catch (Exception e) {
            messageLabel.setText(e.getMessage());
        }
    }
}