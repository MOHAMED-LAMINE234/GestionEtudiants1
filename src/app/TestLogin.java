package app;

import dao.UserDAO;
import model.Utilisateur;

public class TestLogin {
    public static void main(String[] args) {
        Utilisateur admin = UserDAO.login("admin", "admin123");
        if (admin != null) System.out.println("Connexion réussie ! Role: " + admin.getRole());
        else System.out.println("Utilisateur ou mot de passe incorrect !");

        Utilisateur user = UserDAO.login("user", "user123");
        if (user != null) System.out.println("Connexion réussie ! Role: " + user.getRole());
        else System.out.println("Utilisateur ou mot de passe incorrect !");
    }
}
