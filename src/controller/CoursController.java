package controller;

import dao.CoursDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Cours;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

public class CoursController {

    @FXML private TextField tfNom;
    @FXML private TextField tfDescription;
    @FXML private DatePicker dpDebut;
    @FXML private DatePicker dpFin;
    @FXML private TextField tfPdf;

    @FXML private TableView<Cours> tableCours;
    @FXML private TableColumn<Cours,String> colNom;
    @FXML private TableColumn<Cours,String> colDescription;
    @FXML private TableColumn<Cours,LocalDate> colDebut;
    @FXML private TableColumn<Cours,LocalDate> colFin;

    @FXML private Button btnAdd, btnUpdate, btnDelete;

    private ObservableList<Cours> coursList;
    private Cours selectedCours;
    private String userRole;

    // ---------- MÉTHODE CORRIGÉE UNIQUE ----------
    public void setUserRole(String role) {
        this.userRole = role;

        if ("ETUDIANT".equals(role)) {
            // Empêcher modification
            tfNom.setDisable(true);
            tfDescription.setDisable(true);
            dpDebut.setDisable(true);
            dpFin.setDisable(true);
            tfPdf.setDisable(true);

            // Désactiver les boutons
            btnAdd.setDisable(true);
            btnUpdate.setDisable(true);
            btnDelete.setDisable(true);
        }
    }
    // ------------------------------------------------------------------

    @FXML
    public void initialize() {
        colNom.setCellValueFactory(cell -> cell.getValue().nomProperty());
        colDescription.setCellValueFactory(cell -> cell.getValue().descriptionProperty());
        colDebut.setCellValueFactory(cell -> cell.getValue().dateDebutProperty());
        colFin.setCellValueFactory(cell -> cell.getValue().dateFinProperty());
        loadCours();
    }

    private void loadCours() {
        List<Cours> list = CoursDAO.getAll();
        coursList = FXCollections.observableArrayList(list);
        tableCours.setItems(coursList);
    }

    @FXML
    private void choosePdf() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files","*.pdf"));
        File file = fileChooser.showOpenDialog(new Stage());
        if(file != null){
            tfPdf.setText(file.getAbsolutePath());
        }
    }

    @FXML
    private void addCours() {
        if(userRole.equals("ETUDIANT")) return;

        if(tfNom.getText().isEmpty() || tfDescription.getText().isEmpty() ||
                dpDebut.getValue() == null || dpFin.getValue() == null){
            showAlert("Erreur","Remplissez tous les champs !");
            return;
        }

        Cours c = new Cours(tfNom.getText(), tfDescription.getText(),
                dpDebut.getValue(), dpFin.getValue(), tfPdf.getText());

        CoursDAO.add(c);
        loadCours();
        clearFields();
    }

    @FXML
    private void updateCours() {
        if(selectedCours == null || userRole.equals("ETUDIANT")) return;

        selectedCours.setNom(tfNom.getText());
        selectedCours.setDescription(tfDescription.getText());
        selectedCours.setDateDebut(dpDebut.getValue());
        selectedCours.setDateFin(dpFin.getValue());
        selectedCours.setPdfPath(tfPdf.getText());

        CoursDAO.update(selectedCours);
        loadCours();
        clearFields();
    }

    @FXML
    private void deleteCours() {
        if(selectedCours == null || userRole.equals("ETUDIANT")) return;

        CoursDAO.delete(selectedCours.getId());
        loadCours();
        clearFields();
    }

    @FXML
    private void selectCours() {
        selectedCours = tableCours.getSelectionModel().getSelectedItem();
        if(selectedCours != null){
            tfNom.setText(selectedCours.getNom());
            tfDescription.setText(selectedCours.getDescription());
            dpDebut.setValue(selectedCours.getDateDebut());
            dpFin.setValue(selectedCours.getDateFin());
            tfPdf.setText(selectedCours.getPdfPath());
        }
    }

    private void clearFields() {
        tfNom.clear();
        tfDescription.clear();
        dpDebut.setValue(null);
        dpFin.setValue(null);
        tfPdf.clear();
        selectedCours = null;
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // Retour au tableau de bord
    @FXML
    private void handleRetour() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) tfNom.getScene().getWindow();
            Scene scene = stage.getScene();
            scene.setRoot(root);
            stage.setMaximized(true);

            DashboardController controller = loader.getController();
            controller.setUserRole(this.userRole);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
