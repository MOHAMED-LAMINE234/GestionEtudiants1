package model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Etudiant {

    private IntegerProperty id;
    private StringProperty nom;
    private StringProperty prenom;
    private StringProperty email;
    private StringProperty filiere;
    private ObjectProperty<LocalDate> dateInscription;

    // Constructeur pour nouvel étudiant (id auto-généré)
    public Etudiant(String nom, String prenom, String email, String filiere, LocalDate dateInscription) {
        this.id = new SimpleIntegerProperty();
        this.nom = new SimpleStringProperty(nom);
        this.prenom = new SimpleStringProperty(prenom);
        this.email = new SimpleStringProperty(email);
        this.filiere = new SimpleStringProperty(filiere);
        this.dateInscription = new SimpleObjectProperty<>(dateInscription);
    }

    // Constructeur avec id (lecture depuis DB)
    public Etudiant(int id, String nom, String prenom, String email, String filiere, LocalDate dateInscription) {
        this.id = new SimpleIntegerProperty(id);
        this.nom = new SimpleStringProperty(nom);
        this.prenom = new SimpleStringProperty(prenom);
        this.email = new SimpleStringProperty(email);
        this.filiere = new SimpleStringProperty(filiere);
        this.dateInscription = new SimpleObjectProperty<>(dateInscription);
    }

    // Getters et setters
    public int getId() { return id.get(); }
    public void setId(int id) { this.id.set(id); }
    public IntegerProperty idProperty() { return id; }

    public String getNom() { return nom.get(); }
    public void setNom(String nom) { this.nom.set(nom); }
    public StringProperty nomProperty() { return nom; }

    public String getPrenom() { return prenom.get(); }
    public void setPrenom(String prenom) { this.prenom.set(prenom); }
    public StringProperty prenomProperty() { return prenom; }

    public String getEmail() { return email.get(); }
    public void setEmail(String email) { this.email.set(email); }
    public StringProperty emailProperty() { return email; }

    public String getFiliere() { return filiere.get(); }
    public void setFiliere(String filiere) { this.filiere.set(filiere); }
    public StringProperty filiereProperty() { return filiere; }

    public LocalDate getDateInscription() { return dateInscription.get(); }
    public void setDateInscription(LocalDate date) { this.dateInscription.set(date); }
    public ObjectProperty<LocalDate> dateInscriptionProperty() { return dateInscription; }
}
