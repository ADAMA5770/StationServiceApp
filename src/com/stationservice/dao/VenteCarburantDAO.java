package com.stationservice.dao;

import com.stationservice.config.DBConnection;
import com.stationservice.exceptions.DAOException;

import java.math.BigDecimal;
import java.sql.*;


 import java.util.LinkedHashMap;
 import java.util.Map;


/**
 * DAO pour les ventes de carburant
 */
public class VenteCarburantDAO {

    private Connection connection;

    public VenteCarburantDAO() {
        this.connection = DBConnection.getInstance().getConnection();
    }

    /**
     * Récupère le total des ventes du jour (carburant uniquement)
     */
    public BigDecimal getVentesDuJour() throws DAOException {
        String sql = "SELECT SUM(montant_total) AS total FROM ventes_carburant WHERE DATE(date_vente) = CURDATE()";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal("total") != null ? rs.getBigDecimal("total") : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            throw new DAOException("Erreur lors du calcul des ventes de carburant du jour", e);
        }

        return BigDecimal.ZERO;
    }
    
    
    
   
public Map<String, BigDecimal> getVentesParJour() throws DAOException {
    String sql = "SELECT DATE(date_vente) as jour, SUM(montant_total) as total " +
                 "FROM ventes_carburant GROUP BY DATE(date_vente) ORDER BY jour ASC";

    Map<String, BigDecimal> resultats = new LinkedHashMap<>();

    try (PreparedStatement stmt = connection.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            String jour = rs.getDate("jour").toString();
            BigDecimal total = rs.getBigDecimal("total");
            resultats.put(jour, total);
        }

    } catch (SQLException e) {
        throw new DAOException("Erreur lors de la récupération des ventes par jour", e);
    }

    return resultats;
}

    
}


