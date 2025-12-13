package controller;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import model.Utilisateur;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleCreateAccount() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/signup.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if(username.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs !");
            return;
        }

        Utilisateur user = UserDAO.login(username, password);
        if(user != null) {
            // Rediriger vers dashboard
            openDashboard(user.getRole());
        } else {
            showAlert("Erreur", "Utilisateur ou mot de passe incorrect !");
        }
    }

    private void openDashboard(String role){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
            Parent root = loader.load();

            // Passer le rôle à DashboardController
            DashboardController controller = loader.getController();
            controller.setUserRole(role);

            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);

            // Mettre plein écran
            stage.setMaximized(true);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String msg){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
