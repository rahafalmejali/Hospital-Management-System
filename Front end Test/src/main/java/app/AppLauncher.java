package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import db.DBInitializer;

public class AppLauncher extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        try {
            primaryStage = stage;

            // Initialize database
            DBInitializer.init();

            // Load login screen first
            loadScene("/fxml/login.fxml", "Login");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void loadScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    AppLauncher.class.getResource(fxmlPath)
            );

            Scene scene = new Scene(loader.load());

            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void launchApp(String[] args) {
        launch(args);
    }
}