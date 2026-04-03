package controller;

import app.AppState;
import app.SceneManager;
import app.RouteGuard;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Patient;
import service.PatientService;

public class PatientController {

    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, Integer> idColumn;
    @FXML private TableColumn<Patient, String> nameColumn;
    @FXML private TableColumn<Patient, Integer> ageColumn;

    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private TextField medicalDataField;
    @FXML private Label messageLabel;

    private final PatientService service = new PatientService();
    private final ObservableList<Patient> patientList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        RouteGuard.checkAuth();

        idColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        nameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        ageColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getAge()).asObject());

        patientTable.setItems(patientList);

        // When row selected → fill form
        patientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                nameField.setText(selected.getName());
                ageField.setText(String.valueOf(selected.getAge()));
            }
        });

        loadPatients();
    }

    @FXML
    public void loadPatients() {
        patientList.clear();
        patientList.addAll(service.getAllPatients());
    }

    @FXML
    public void addPatient() {
        try {
            service.addPatient(
                    nameField.getText(),
                    Integer.parseInt(ageField.getText()),
                    medicalDataField.getText(),
                    AppState.getCurrentUser().getUsername()
            );

            messageLabel.setText("Patient added.");
            loadPatients();

        } catch (Exception e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void updatePatient() {
        try {
            Patient selected = patientTable.getSelectionModel().getSelectedItem();

            if (selected == null) {
                messageLabel.setText("Select a patient first.");
                return;
            }

            service.updatePatient(
                    selected.getId(),
                    nameField.getText(),
                    Integer.parseInt(ageField.getText()),
                    medicalDataField.getText(),
                    AppState.getCurrentUser().getUsername()
            );

            messageLabel.setText("Patient updated.");
            loadPatients();

        } catch (Exception e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void goBack() {
        SceneManager.switchToDashboard();
    }
}