package com.stationservice.main;

import com.stationservice.config.DBConnection;
import com.stationservice.dao.RoleDAO;
import com.stationservice.dao.UtilisateurDAO;
import com.stationservice.exceptions.DAOException;
import com.stationservice.model.Role;
import com.stationservice.model.Utilisateur;
import com.stationservice.view.LoginView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 === APPLICATION STATION-SERVICE GUI ===");

        // Test de connexion à la base de données
        try {
            System.out.println("🔗 Test de connexion à la base de données...");
            DBConnection.getInstance().getConnection();

            System.out.println("✅ Connexion réussie !");

            // Initialisation des données de base
            initialiserDonnees();

        } catch (Exception e) {
            System.err.println("❌ Erreur de connexion : " + e.getMessage());
            e.printStackTrace();
            return;
        }

        // Configuration du Look and Feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            System.out.println("✅ Look and Feel configuré");
        } catch (Exception e) {
            System.err.println("⚠️ Impossible de configurer le Look and Feel : " + e.getMessage());
        }

        // Lancement de l'interface graphique
        System.out.println("🎨 Lancement de l'interface graphique...");
        SwingUtilities.invokeLater(() -> {
            try {
                new LoginView().setVisible(true);
                System.out.println("✅ Interface de connexion affichée");
            } catch (Exception e) {
                System.err.println("❌ Erreur lors du lancement de l'interface : " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    /**
     * Initialise les rôles et utilisateurs par défaut
     */
    private static void initialiserDonnees() {
        try {
            System.out.println("📋 Initialisation des données...");

            RoleDAO roleDAO = new RoleDAO();
            UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

            // Création des rôles
            roleDAO.initialiserRoles();

            // Ajout des utilisateurs de test s'ils n'existent pas
            creerUtilisateurSiInexistant(utilisateurDAO, roleDAO, "admin", "admin", "Super", "Admin", "Admin");
            creerUtilisateurSiInexistant(utilisateurDAO, roleDAO, "jean", "jean", "Jean", "Dupont", "Caissier");
            creerUtilisateurSiInexistant(utilisateurDAO, roleDAO, "pierre", "pierre", "Pierre", "Martin", "Technicien");

            System.out.println("✅ Données initialisées avec succès !");
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'initialisation : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Crée un utilisateur uniquement s’il n’existe pas déjà
     */
    private static void creerUtilisateurSiInexistant(UtilisateurDAO utilisateurDAO, RoleDAO roleDAO,
                                                     String login, String password, String prenom, String nom, String nomRole) throws DAOException {
        Utilisateur existant = utilisateurDAO.getUtilisateurParLogin(login);
        if (existant == null) {
            Role role = roleDAO.getRoleParNom(nomRole);
            Utilisateur nouvelUtilisateur = new Utilisateur(login, password, prenom, nom, role);
            utilisateurDAO.ajouterUtilisateur(nouvelUtilisateur);
            System.out.println("👤 Utilisateur '" + login + "' créé avec le rôle '" + nomRole + "'");
        } else {
            System.out.println("👤 Utilisateur '" + login + "' déjà existant");
        }
    }
}
