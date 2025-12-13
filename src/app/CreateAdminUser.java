package app;

import dao.UserDAO;
import model.Utilisateur;
import utils.PasswordUtils;

public class CreateAdminUser {
    public static void main(String[] args) {
        // Création de l'admin
        String adminUsername = "admin";
        String adminPassword = "admin123";
        String adminHashed = PasswordUtils.hash(adminPassword);
        Utilisateur admin = new Utilisateur(0, adminUsername, adminHashed, "ADMIN");
        if (UserDAO.addUser(admin)) {
            System.out.println("Admin créé avec succès !");
        } else {
            System.out.println("Erreur lors de la création de l'admin.");
        }

        // Création d'un utilisateur normal
        String userUsername = "user";
        String userPassword = "user123"; // mot de passe de ton choix
        String userHashed = PasswordUtils.hash(userPassword);
        Utilisateur user = new Utilisateur(0, userUsername, userHashed, "USER");
        if (UserDAO.addUser(user)) {
            System.out.println("Utilisateur créé avec succès !");
        } else {
            System.out.println("Erreur lors de la création de l'utilisateur.");
        }
    }
}
