package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Charger le FXML
        Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));

        // Créer la scène
        Scene scene = new Scene(root);

        // Appliquer le CSS
        scene.getStylesheets().add(getClass().getResource("/view/main.css").toExternalForm());

        // Configurer la fenêtre
        stage.setScene(scene);
        stage.setTitle("Gestion des étudiants");
        stage.setMaximized(true); // Plein écran
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
