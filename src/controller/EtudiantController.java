package controller;

import dao.EtudiantDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import model.Etudiant;

import java.time.LocalDate;
import java.util.List;

public class EtudiantController {

    @FXML private TableView<Etudiant> tableEtudiants;
    @FXML private TableColumn<Etudiant,String> colNom;
    @FXML private TableColumn<Etudiant,String> colPrenom;
    @FXML private TableColumn<Etudiant,String> colEmail;
    @FXML private TableColumn<Etudiant,String> colFiliere;
    @FXML private TableColumn<Etudiant,LocalDate> colDate;

    @FXML private TextField tfNom, tfPrenom, tfEmail, tfFiliere;
    @FXML private DatePicker dpDate;

    private ObservableList<Etudiant> etudiantsList;
    private String userRole; // rôle connecté

    public void setUserRole(String role){
        this.userRole = role;
        boolean editable = role.equals("PROF") || role.equals("ADMIN");
        tfNom.setDisable(!editable);
        tfPrenom.setDisable(!editable);
        tfEmail.setDisable(!editable);
        tfFiliere.setDisable(!editable);
        dpDate.setDisable(!editable);
    }

    @FXML
    public void initialize(){
        colNom.setCellValueFactory(data -> data.getValue().nomProperty());
        colPrenom.setCellValueFactory(data -> data.getValue().prenomProperty());
        colEmail.setCellValueFactory(data -> data.getValue().emailProperty());
        colFiliere.setCellValueFactory(data -> data.getValue().filiereProperty());
        colDate.setCellValueFactory(data -> data.getValue().dateInscriptionProperty());
        loadEtudiants();
    }

    private void loadEtudiants(){
        List<Etudiant> list = EtudiantDAO.getAll();
        etudiantsList = FXCollections.observableArrayList(list);
        tableEtudiants.setItems(etudiantsList);
    }

    @FXML private void addEtudiant(){
        if(!userRole.equals("PROF") && !userRole.equals("ADMIN")) return;

        Etudiant e = new Etudiant(0, tfNom.getText(), tfPrenom.getText(),
                tfEmail.getText(), tfFiliere.getText(), dpDate.getValue());
        EtudiantDAO.add(e);
        loadEtudiants(); clearFields();
    }

    @FXML private void updateEtudiant(){
        if(!userRole.equals("PROF") && !userRole.equals("ADMIN")) return;

        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();
        if(selected != null){
            selected.setNom(tfNom.getText());
            selected.setPrenom(tfPrenom.getText());
            selected.setEmail(tfEmail.getText());
            selected.setFiliere(tfFiliere.getText());
            selected.setDateInscription(dpDate.getValue());
            EtudiantDAO.update(selected);
            loadEtudiants(); clearFields();
        } else showAlert("Sélectionnez un étudiant à modifier !");
    }

    @FXML private void deleteEtudiant(){
        if(!userRole.equals("PROF") && !userRole.equals("ADMIN")) return;

        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();
        if(selected != null){
            EtudiantDAO.delete(selected.getId());
            loadEtudiants(); clearFields();
        } else showAlert("Sélectionnez un étudiant à supprimer !");
    }

    @FXML private void selectEtudiant(MouseEvent event){
        Etudiant selected = tableEtudiants.getSelectionModel().getSelectedItem();
        if(selected != null){
            tfNom.setText(selected.getNom());
            tfPrenom.setText(selected.getPrenom());
            tfEmail.setText(selected.getEmail());
            tfFiliere.setText(selected.getFiliere());
            dpDate.setValue(selected.getDateInscription());
        }
    }

    private void clearFields(){
        tfNom.clear(); tfPrenom.clear(); tfEmail.clear(); tfFiliere.clear(); dpDate.setValue(null);
    }

    private void showAlert(String msg){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML private void handleRetour(){ openPage("dashboard.fxml"); }

    private void openPage(String fxml){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/" + fxml));
            Parent root = loader.load();
            Stage stage = (Stage) tableEtudiants.getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);
            stage.setMaximized(true);

            // Pass role
            if(fxml.equals("dashboard.fxml")){
                DashboardController controller = loader.getController();
                controller.setUserRole(this.userRole);
            }
        } catch(Exception e){ e.printStackTrace(); }
    }

}
