package com.stationservice.dao;

import com.stationservice.model.Produit;
import com.stationservice.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class ProduitDAO {

    public List<Produit> getAllProduits() throws SQLException {
        List<Produit> produits = new ArrayList<>();

        String sql = "SELECT id, nom, prix, stock, stock_min FROM produits_boutique";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Produit produit = new Produit(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    new BigDecimal(rs.getDouble("prix")),
                    rs.getInt("stock"),
                    rs.getInt("stock_min")
                );
                produits.add(produit);
            }
        }

        return produits;
    }
}
