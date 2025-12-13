package controller;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Utilisateur;
import javafx.fxml.FXMLLoader; // pour FXMLLoader
import javafx.scene.Parent;   // pour Parent
import javafx.scene.Scene;    // pour Scene
import javafx.stage.Stage;
public class SignupController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Label statusLabel;

    @FXML
    private void handleSignup() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String role = roleComboBox.getValue();

        if(username.isEmpty() || password.isEmpty() || role == null) {
            statusLabel.setText("Veuillez remplir tous les champs et choisir un rôle !");
            return;
        }

        boolean success = UserDAO.addUser(new Utilisateur(username, password, role));
        if(success) {
            statusLabel.setText("Compte créé avec succès !");
        } else {
            statusLabel.setText("Erreur : utilisateur déjà existant !");
        }
    }


    @FXML
    public void initialize() {
        roleComboBox.getItems().addAll("ETUDIANT", "PROF", "ADMIN");
    }@FXML
    private void handleRetourLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
            Parent root = loader.load();

            // Obtenir la scène actuelle depuis un composant
            Stage stage = (Stage) usernameField.getScene().getWindow(); // tfNom est un TextField de ton formulaire
            Scene scene = stage.getScene();
            scene.setRoot(root);
            stage.setMaximized(true);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
