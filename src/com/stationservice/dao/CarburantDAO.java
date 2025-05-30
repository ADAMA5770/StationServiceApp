package com.stationservice.dao;

import com.stationservice.config.DBConnection;
import com.stationservice.model.Carburant;
import com.stationservice.exceptions.DAOException;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CarburantDAO {

    private Connection connection;

    public CarburantDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Récupère tous les types de carburants
     */
    public List<Carburant> getAll() throws DAOException {
        List<Carburant> carburants = new ArrayList<>();
        String sql = "SELECT * FROM carburants";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Carburant c = new Carburant(
                    rs.getInt("id"),
                    rs.getString("type"),
                    rs.getBigDecimal("prix_unitaire"),
                    rs.getBigDecimal("seuil_alerte")
                );
                carburants.add(c);
            }

        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération des carburants", e);
        }

        return carburants;
    }

    /**
     * Recherche un carburant par ID
     */
    public Carburant getById(int id) throws DAOException {
        String sql = "SELECT * FROM carburants WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Carburant(
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getBigDecimal("prix_unitaire"),
                        rs.getBigDecimal("seuil_alerte")
                    );
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la recherche du carburant", e);
        }
        return null;
    }

    /**
     * Ajoute un nouveau carburant
     */
    public boolean insert(Carburant carburant) throws DAOException {
        String sql = "INSERT INTO carburants (type, prix_unitaire, seuil_alerte) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, carburant.getType());
            stmt.setBigDecimal(2, carburant.getPrixUnitaire());
            stmt.setBigDecimal(3, carburant.getSeuilAlerte());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de l'insertion du carburant", e);
        }
    }

    /**
     * Met à jour un carburant
     */
    public boolean update(Carburant carburant) throws DAOException {
        String sql = "UPDATE carburants SET type = ?, prix_unitaire = ?, seuil_alerte = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, carburant.getType());
            stmt.setBigDecimal(2, carburant.getPrixUnitaire());
            stmt.setBigDecimal(3, carburant.getSeuilAlerte());
            stmt.setInt(4, carburant.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la mise à jour du carburant", e);
        }
    }

    /**
     * Supprime un carburant par ID
     */
    public boolean delete(int id) throws DAOException {
        String sql = "DELETE FROM carburants WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la suppression du carburant", e);
        }
    }

    /**
     * Obtenir le stock total (en litres) à partir de la table stock_carburants
     */
    public BigDecimal getTotalStockRestant() throws DAOException {
        String sql = "SELECT SUM(quantite_ajoutee) AS total FROM stock_carburants";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getBigDecimal("total") != null ? rs.getBigDecimal("total") : BigDecimal.ZERO;
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors du calcul du stock total", e);
        }
        return BigDecimal.ZERO;
    }
}
