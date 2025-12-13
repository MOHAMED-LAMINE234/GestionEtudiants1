package controller;

import dao.UserDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;
import model.Utilisateur;

import java.util.List;

public class UserController {

    @FXML private TableView<Utilisateur> tableUsers;
    @FXML private TableColumn<Utilisateur, String> colUsername;
    @FXML private TableColumn<Utilisateur, String> colRole;
    @FXML private TextField tfUsername;
    @FXML private TextField tfPassword;
    @FXML private ComboBox<String> cbRole;

    private ObservableList<Utilisateur> userList;
    private String userRole; // rôle connecté

    public void setUserRole(String role){
        this.userRole = role;
        // Seul ADMIN peut ajouter/modifier/supprimer
        boolean editable = role.equals("ADMIN");
        tfUsername.setDisable(!editable);
        tfPassword.setDisable(!editable);
        cbRole.setDisable(!editable);
    }

    @FXML
    public void initialize() {
        cbRole.setItems(FXCollections.observableArrayList("ADMIN","PROF"));
        colUsername.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getUsername()));
        colRole.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getRole()));
        loadUsers();
    }

    private void loadUsers() {
        List<Utilisateur> users = UserDAO.getAllUsers();
        userList = FXCollections.observableArrayList(users);
        tableUsers.setItems(userList);
    }

    @FXML
    private void addUser() {
        if(!userRole.equals("ADMIN")) return;

        String username = tfUsername.getText();
        String password = tfPassword.getText();
        String role = cbRole.getValue();

        if(username.isEmpty() || password.isEmpty() || role == null){
            showAlert("Erreur", "Tous les champs doivent être remplis !");
            return;
        }

        Utilisateur user = new Utilisateur(0, username, password, role);
        if(UserDAO.addUser(user)){
            showAlert("Succès", "Utilisateur ajouté !");
            loadUsers(); clearFields();
        } else {
            showAlert("Erreur", "Impossible d'ajouter l'utilisateur !");
        }
    }

    @FXML
    private void updateUser() {
        if(!userRole.equals("ADMIN")) return;

        Utilisateur selected = tableUsers.getSelectionModel().getSelectedItem();
        if(selected == null){ showAlert("Erreur","Sélectionnez un utilisateur !"); return; }

        selected.setUsername(tfUsername.getText());
        selected.setPassword(tfPassword.getText());
        selected.setRole(cbRole.getValue());

        if(UserDAO.updateUser(selected)){
            showAlert("Succès","Utilisateur mis à jour !");
            loadUsers(); clearFields();
        }
    }

    @FXML
    private void deleteUser() {
        if(!userRole.equals("ADMIN")) return;

        Utilisateur selected = tableUsers.getSelectionModel().getSelectedItem();
        if(selected == null){ showAlert("Erreur","Sélectionnez un utilisateur !"); return; }
        if(UserDAO.deleteUser(selected.getId())){
            showAlert("Succès","Utilisateur supprimé !");
            loadUsers();
        }
    }

    @FXML
    private void selectUser() {
        Utilisateur selected = tableUsers.getSelectionModel().getSelectedItem();
        if(selected != null){
            tfUsername.setText(selected.getUsername());
            tfPassword.setText(selected.getPassword());
            cbRole.setValue(selected.getRole());
        }
    }

    private void clearFields() {
        tfUsername.clear();
        tfPassword.clear();
        cbRole.setValue(null);
    }

    private void showAlert(String title, String msg){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    private void handleRetour() { openPage("dashboard.fxml"); }

    private void openPage(String fxml){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/" + fxml));
            Parent root = loader.load();
            Stage stage = (Stage) tableUsers.getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);
            stage.setMaximized(true);

            // Pass role to dashboard
            if(fxml.equals("dashboard.fxml")){
                DashboardController controller = loader.getController();
                controller.setUserRole(this.userRole);
            }

        } catch(Exception e){ e.printStackTrace(); }
    }
}
