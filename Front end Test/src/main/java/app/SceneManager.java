package app;

public class SceneManager {

    public static void switchToLogin() {
        AppLauncher.loadScene("/fxml/login.fxml", "Login");
    }

    public static void switchToDashboard() {
        AppLauncher.loadScene("/fxml/dashboard.fxml", "Dashboard");
    }

    public static void switchToPatient() {
        AppLauncher.loadScene("/fxml/patient.fxml", "Patients");
    }

    public static void switchToAppointment() {
        AppLauncher.loadScene("/fxml/appointment.fxml", "Appointments");
    }

    public static void switchToMedicalRecord() {
        AppLauncher.loadScene("/fxml/medical_record.fxml", "Medical Records");
    }

    public static void switchToUserManagement() {
    AppLauncher.loadScene("/fxml/user_management.fxml", "User Management");
}
}