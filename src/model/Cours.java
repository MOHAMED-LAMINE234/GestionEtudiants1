package model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Cours {

    private IntegerProperty id;
    private StringProperty nom;
    private StringProperty description;
    private ObjectProperty<LocalDate> dateDebut;
    private ObjectProperty<LocalDate> dateFin;
    private StringProperty pdfPath; // ✅ ajouter le PDF

    // Constructeur complet avec ID
    public Cours(int id, String nom, String description, LocalDate dateDebut, LocalDate dateFin, String pdfPath) {
        this.id = new SimpleIntegerProperty(id);
        this.nom = new SimpleStringProperty(nom);
        this.description = new SimpleStringProperty(description);
        this.dateDebut = new SimpleObjectProperty<>(dateDebut);
        this.dateFin = new SimpleObjectProperty<>(dateFin);
        this.pdfPath = new SimpleStringProperty(pdfPath);
    }

    // Constructeur sans ID (pour ajout)
    public Cours(String nom, String description, LocalDate dateDebut, LocalDate dateFin, String pdfPath) {
        this(0, nom, description, dateDebut, dateFin, pdfPath);
    }

    // Getters & Setters
    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    public String getNom() { return nom.get(); }
    public void setNom(String nom) { this.nom.set(nom); }
    public StringProperty nomProperty() { return nom; }

    public String getDescription() { return description.get(); }
    public void setDescription(String description) { this.description.set(description); }
    public StringProperty descriptionProperty() { return description; }

    public LocalDate getDateDebut() { return dateDebut.get(); }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut.set(dateDebut); }
    public ObjectProperty<LocalDate> dateDebutProperty() { return dateDebut; }

    public LocalDate getDateFin() { return dateFin.get(); }
    public void setDateFin(LocalDate dateFin) { this.dateFin.set(dateFin); }
    public ObjectProperty<LocalDate> dateFinProperty() { return dateFin; }

    public String getPdfPath() { return pdfPath.get(); }
    public void setPdfPath(String pdfPath) { this.pdfPath.set(pdfPath); }
    public StringProperty pdfPathProperty() { return pdfPath; }
}
