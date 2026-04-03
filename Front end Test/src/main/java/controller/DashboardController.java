package controller;

import app.RouteGuard;
import app.SceneManager;
import app.AppState;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DashboardController {

    @FXML private Button manageUsersBtn;

    @FXML
    public void initialize() {
        RouteGuard.checkAuth();

        String role = AppState.getCurrentUser().getRole();

        boolean isAdmin = role.equalsIgnoreCase("ADMIN");

        // Show only for admin
        manageUsersBtn.setVisible(isAdmin);
        manageUsersBtn.setManaged(isAdmin);
    }

    @FXML
    public void goToPatients() {
        SceneManager.switchToPatient();
    }

    @FXML
    public void goToAppointments() {
        SceneManager.switchToAppointment();
    }

    @FXML
    public void goToMedicalRecords() {
        SceneManager.switchToMedicalRecord();
    }

    @FXML
    public void goToUsers() {
        SceneManager.switchToUserManagement();
    }

    @FXML
    public void logout() {
        SceneManager.switchToLogin();
    }
}