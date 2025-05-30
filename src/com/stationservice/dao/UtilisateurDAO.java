package com.stationservice.dao;

import com.stationservice.config.DBConnection;
import com.stationservice.exceptions.DAOException;
import com.stationservice.model.Role;
import com.stationservice.model.Utilisateur;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO pour la gestion des utilisateurs
 */
public class UtilisateurDAO {
    
    private Connection connection;
    
    public UtilisateurDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }
    
    /**
     * Authentification d'un utilisateur
     */
    public Utilisateur authentifier(String login, String motDePasse) throws DAOException {
        String sql = """
            SELECT u.id, u.nom, u.prenom, u.login, u.mot_de_passe, u.id_role,
                   r.nom as role_nom
            FROM utilisateurs u
            INNER JOIN roles r ON u.id_role = r.id
            WHERE u.login = ? AND u.mot_de_passe = ?
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, login);
            stmt.setString(2, motDePasse);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Utilisateur user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setLogin(rs.getString("login"));
                user.setMotDePasse(rs.getString("mot_de_passe"));
                user.setIdRole(rs.getInt("id_role"));
                
                Role role = new Role(rs.getInt("id_role"), rs.getString("role_nom"));
                user.setRole(role);
                
                return user;
            }
            
            return null;
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de l'authentification : " + e.getMessage(), e);
        }
    }
    
    /**
     * Récupérer tous les utilisateurs
     */
    public List<Utilisateur> listerTous() throws DAOException {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        
        String sql = """
            SELECT u.id, u.nom, u.prenom, u.login, u.mot_de_passe, u.id_role,
                   r.nom as role_nom
            FROM utilisateurs u
            INNER JOIN roles r ON u.id_role = r.id
            ORDER BY u.nom, u.prenom
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Utilisateur user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setLogin(rs.getString("login"));
                user.setMotDePasse(rs.getString("mot_de_passe"));
                user.setIdRole(rs.getInt("id_role"));
                
                Role role = new Role(rs.getInt("id_role"), rs.getString("role_nom"));
                user.setRole(role);
                
                utilisateurs.add(user);
            }
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération des utilisateurs : " + e.getMessage(), e);
        }
        
        return utilisateurs;
    }
    
    
    
    
    /**
 * Compter le nombre total d'utilisateurs
 */
public int getNombreUtilisateurs() throws DAOException {
    String sql = "SELECT COUNT(*) FROM utilisateurs";

    try (PreparedStatement stmt = connection.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        if (rs.next()) {
            return rs.getInt(1);
        }

    } catch (SQLException e) {
        throw new DAOException("Erreur lors du comptage des utilisateurs", e);
    }

    return 0;
}

    
    
    /**
     * Ajouter un nouvel utilisateur
     */
    public boolean ajouter(Utilisateur utilisateur) throws DAOException {
        String sql = "INSERT INTO utilisateurs (nom, prenom, login, mot_de_passe, id_role) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getPrenom());
            stmt.setString(3, utilisateur.getLogin());
            stmt.setString(4, utilisateur.getMotDePasse());
            stmt.setInt(5, utilisateur.getIdRole());
            
            int result = stmt.executeUpdate();
            
            if (result > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    utilisateur.setId(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de l'ajout de l'utilisateur : " + e.getMessage(), e);
        }
        
        return false;
    }
    
    /**
     * Modifier un utilisateur
     */
    public boolean modifier(Utilisateur utilisateur) throws DAOException {
        String sql = "UPDATE utilisateurs SET nom = ?, prenom = ?, login = ?, mot_de_passe = ?, id_role = ? WHERE id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, utilisateur.getNom());
            stmt.setString(2, utilisateur.getPrenom());
            stmt.setString(3, utilisateur.getLogin());
            stmt.setString(4, utilisateur.getMotDePasse());
            stmt.setInt(5, utilisateur.getIdRole());
            stmt.setInt(6, utilisateur.getId());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la modification de l'utilisateur : " + e.getMessage(), e);
        }
    }
    
    /**
     * Supprimer un utilisateur
     */
    public boolean supprimer(int id) throws DAOException {
        String sql = "DELETE FROM utilisateurs WHERE id = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la suppression de l'utilisateur : " + e.getMessage(), e);
        }
    }
    
    /**
     * Vérifier si un login existe déjà
     */
    public boolean loginExiste(String login) throws DAOException {
        String sql = "SELECT COUNT(*) FROM utilisateurs WHERE login = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la vérification du login : " + e.getMessage(), e);
        }
        
        return false;
    }
    
    /**
     * Récupérer tous les rôles disponibles
     */
    public List<Role> listerRoles() throws DAOException {
        List<Role> roles = new ArrayList<>();
        String sql = "SELECT id, nom FROM roles ORDER BY nom";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Role role = new Role(rs.getInt("id"), rs.getString("nom"));
                roles.add(role);
            }
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération des rôles : " + e.getMessage(), e);
        }
        
        return roles;
    }
    
    /**
     * Récupérer un utilisateur par login
     */
    public Utilisateur getUtilisateurParLogin(String login) throws DAOException {
        String sql = """
            SELECT u.id, u.nom, u.prenom, u.login, u.mot_de_passe, u.id_role,
                   r.nom as role_nom
            FROM utilisateurs u
            INNER JOIN roles r ON u.id_role = r.id
            WHERE u.login = ?
            """;
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Utilisateur user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setLogin(rs.getString("login"));
                user.setMotDePasse(rs.getString("mot_de_passe"));
                user.setIdRole(rs.getInt("id_role"));
                
                Role role = new Role(rs.getInt("id_role"), rs.getString("role_nom"));
                user.setRole(role);
                
                return user;
            }
            
            return null;
            
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération de l'utilisateur par login : " + e.getMessage(), e);
        }
    }
    
    /**
     * Ajouter un utilisateur (redirige vers ajouter)
     */
    public void ajouterUtilisateur(Utilisateur utilisateur) throws DAOException {
        ajouter(utilisateur);
    }
    
    /**
     * Trouver un utilisateur par username (redirige vers getUtilisateurParLogin)
     */
    public Utilisateur trouverParUsername(String username) throws DAOException {
        return getUtilisateurParLogin(username);
    }
}
