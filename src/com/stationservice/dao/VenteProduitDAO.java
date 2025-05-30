package com.stationservice.dao;

import com.stationservice.config.DBConnection;
import com.stationservice.exceptions.DAOException;

import java.math.BigDecimal;
import java.sql.*;

/**
 * DAO pour les ventes de produits
 */
public class VenteProduitDAO {

    private final Connection connection;

    public VenteProduitDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Retourne le montant total des ventes de produits du jour
     */
    public BigDecimal getVentesProduitsDuJour() throws DAOException {
        String sql = "SELECT SUM(montant_total) AS total FROM ventes_produits WHERE DATE(date_vente) = CURDATE()";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal("total") != null ? rs.getBigDecimal("total") : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            throw new DAOException("Erreur lors du calcul des ventes produits du jour", e);
        }

        return BigDecimal.ZERO;
    }
}
