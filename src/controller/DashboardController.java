package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DashboardController {

    @FXML private Label welcomeLabel;
    @FXML private Button handleEtudiantsButton, handleCoursButton, handleUsersButton;

    private String userRole;

    public void setUserRole(String role) {
        this.userRole = role;
        welcomeLabel.setText("Bienvenue (" + role + ")");

        switch(role) {
            case "ETUDIANT":
                handleEtudiantsButton.setDisable(true);
                handleCoursButton.setDisable(false);
                handleUsersButton.setDisable(true);

                handleCoursButton.setText("Consulter les cours"); // 🔥 Changement du texte
                break;

            case "PROF":
                handleEtudiantsButton.setDisable(false);
                handleCoursButton.setDisable(false);
                handleUsersButton.setDisable(true);

                handleCoursButton.setText("Gérer les cours");
                break;

            case "ADMIN":
                handleEtudiantsButton.setDisable(false);
                handleCoursButton.setDisable(false);
                handleUsersButton.setDisable(false);

                handleCoursButton.setText("Gérer les cours");
                break;
        }
    }


    /**
     * Méthode unique pour ouvrir n'importe quelle page et transmettre le rôle utilisateur
     */
    private void openPage(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/" + fxml));
            Parent root = loader.load();

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);
            stage.setMaximized(true);

            // Transmettre le rôle à la page suivante si elle a setUserRole()
            Object controller = loader.getController();
            if(controller instanceof DashboardController) {
                ((DashboardController) controller).setUserRole(userRole);
            } else if(controller instanceof EtudiantController) {
                ((EtudiantController) controller).setUserRole(userRole);
            } else if(controller instanceof CoursController) {
                ((CoursController) controller).setUserRole(userRole);
            } else if(controller instanceof UserController) {
                ((UserController) controller).setUserRole(userRole);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @FXML private void handleEtudiants() { openPage("etudiants.fxml"); }
    @FXML private void handleCours() { openPage("cours.fxml"); }
    @FXML private void handleUsers() { openPage("users.fxml"); }
    @FXML private void handleLogout() { openPage("login.fxml"); }
}
