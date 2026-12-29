package com.stationservice.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe de gestion de la connexion à la base de données MySQL
 */
public class DBConnection {
    
    // Paramètres de connexion, lus dans les variables d'environnement
    private static final String URL = lire("DB_URL", "jdbc:mysql://localhost:3306/station_service");
    private static final String USERNAME = lire("DB_USERNAME", "root");
    private static final String PASSWORD = lire("DB_PASSWORD", "");
    
    private static String lire(String nom, String defaut) {
        String valeur = System.getenv(nom);
        return valeur == null || valeur.isBlank() ? defaut : valeur;
    }

    // Instance unique (Singleton)
    private static DBConnection instance;
    private Connection connection;
    
    // Constructeur privé
    private DBConnection() {
        try {
            // Chargement du driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Établissement de la connexion
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            System.out.println("✅ Connexion à la base de données réussie !");
            
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver MySQL non trouvé : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("❌ Erreur de connexion à la base : " + e.getMessage());
        }
    }
    
    /**
     * Méthode pour obtenir l'instance unique
     */
    public static DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }
    
    /**
     * Méthode pour obtenir la connexion
     */
    public Connection getConnection() {
        try {
            // Vérifier si la connexion est toujours valide
            if (connection == null || connection.isClosed()) {
                // Recréer la connexion si nécessaire
                this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la vérification de connexion : " + e.getMessage());
        }
        return connection;
    }
    
    /**
     * Méthode pour fermer la connexion
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔐 Connexion fermée.");
            }
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la fermeture : " + e.getMessage());
        }
    }
    
    /**
     * Méthode pour tester la connexion
     */
    public boolean testConnection() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}