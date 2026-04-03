package controller;

import app.AppState;
import app.SceneManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import model.User;
import repository.UserRepository;
import service.AuthService;
import service.AuthorizationService;

public class UserController {

    @FXML private TableView<User> userTable;
    @FXML private TableColumn<User, Integer> idColumn;
    @FXML private TableColumn<User, String> usernameColumn;
    @FXML private TableColumn<User, String> roleColumn;

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ChoiceBox<String> roleChoice;
    @FXML private Label messageLabel;

    private final UserRepository repo = new UserRepository();
    private final AuthService authService = new AuthService();

    private final ObservableList<User> userList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Admin-only protection
        AuthorizationService.requireAdmin(AppState.getCurrentUser());

        // Setup role options
        roleChoice.getItems().addAll("ADMIN", "STAFF");
        roleChoice.setValue("STAFF");

        // Setup table columns
        idColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());

        usernameColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getUsername()));

        roleColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getRole()));

        userTable.setItems(userList);

        // Row click → populate fields (optional)
        userTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                usernameField.setText(selected.getUsername());
                roleChoice.setValue(selected.getRole());
            }
        });

        loadUsers();
    }

    @FXML
    public void loadUsers() {
        try {
            userList.clear();
            userList.addAll(repo.findAll());
        } catch (Exception e) {
            messageLabel.setText("Failed to load users.");
        }
    }

    @FXML
    public void addUser() {
        try {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            String role = roleChoice.getValue();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Username and password required.");
                return;
            }

            authService.register(username, password, role);

            messageLabel.setText("User added successfully.");
            clearFields();
            loadUsers();

        } catch (Exception e) {
            messageLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void goBack() {
        SceneManager.switchToDashboard();
    }

    private void clearFields() {
        usernameField.clear();
        passwordField.clear();
        roleChoice.setValue("STAFF");
    }
}