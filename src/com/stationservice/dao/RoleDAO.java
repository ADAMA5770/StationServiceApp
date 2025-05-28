package com.stationservice.dao;

import com.stationservice.config.DBConnection;
import com.stationservice.exceptions.DAOException;
import com.stationservice.model.Role;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RoleDAO {

    private Connection connection;

    public RoleDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    public Role trouverParNom(String nomRole) throws DAOException {
        String sql = "SELECT id, nom FROM roles WHERE nom = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, nomRole);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Role(rs.getInt("id"), rs.getString("nom"));
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la recherche du rôle : " + e.getMessage(), e);
        }
        return null;
    }

    public void initialiserRoles() throws DAOException {
        // Rôles à ajouter s'ils n'existent pas déjà
        String[] roles = {"Admin", "Caissier", "Technicien"};

        String checkSql = "SELECT COUNT(*) FROM roles WHERE nom = ?";
        String insertSql = "INSERT INTO roles (nom) VALUES (?)";

        try {
            for (String roleNom : roles) {
                try (PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {
                    checkStmt.setString(1, roleNom);
                    ResultSet rs = checkStmt.executeQuery();
                    rs.next();
                    int count = rs.getInt(1);

                    // Si le rôle n'existe pas, on l'insère
                    if (count == 0) {
                        try (PreparedStatement insertStmt = connection.prepareStatement(insertSql)) {
                            insertStmt.setString(1, roleNom);
                            insertStmt.executeUpdate();
                        }
                    }
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de l'initialisation des rôles : " + e.getMessage(), e);
        }
    }

    public Role getRoleParNom(String nomRole) throws DAOException {
        return trouverParNom(nomRole);
    }
}
