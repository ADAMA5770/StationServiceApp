package com.stationservice.model;

import java.math.BigDecimal;

/**
 * Classe représentant un type de carburant
 */
public class Carburant {
    private int id;
    private String type;
    private BigDecimal prixUnitaire;
    private BigDecimal seuilAlerte;
    private BigDecimal stockActuel; // Calculé à partir des entrées/sorties
    
    // Constructeurs
    public Carburant() {}
    
    public Carburant(String type, BigDecimal prixUnitaire, BigDecimal seuilAlerte) {
        this.type = type;
        this.prixUnitaire = prixUnitaire;
        this.seuilAlerte = seuilAlerte;
        this.stockActuel = BigDecimal.ZERO;
    }
    
    public Carburant(int id, String type, BigDecimal prixUnitaire, BigDecimal seuilAlerte) {
        this.id = id;
        this.type = type;
        this.prixUnitaire = prixUnitaire;
        this.seuilAlerte = seuilAlerte;
        this.stockActuel = BigDecimal.ZERO;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }
    
    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
    
    public BigDecimal getSeuilAlerte() {
        return seuilAlerte;
    }
    
    public void setSeuilAlerte(BigDecimal seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }
    
    public BigDecimal getStockActuel() {
        return stockActuel;
    }
    
    public void setStockActuel(BigDecimal stockActuel) {
        this.stockActuel = stockActuel;
    }
    
    /**
     * Vérifie si le stock est en dessous du seuil d'alerte
     */
    public boolean isStockFaible() {
        return stockActuel.compareTo(seuilAlerte) < 0;
    }
    
    /**
     * Calcule le montant pour une quantité donnée
     */
    public BigDecimal calculerMontant(BigDecimal quantite) {
        return prixUnitaire.multiply(quantite);
    }
    
    /**
     * Retourne le prix formaté
     */
    public String getPrixFormate() {
        return String.format("%.2f €/L", prixUnitaire);
    }
    
    /**
     * Retourne le stock formaté
     */
    public String getStockFormate() {
        return String.format("%.2f L", stockActuel);
    }
    
    /**
     * Retourne le statut du stock
     */
    public String getStatutStock() {
        if (isStockFaible()) {
            return "⚠️ STOCK FAIBLE";
        } else if (stockActuel.compareTo(seuilAlerte.multiply(BigDecimal.valueOf(2))) > 0) {
            return "✅ STOCK OK";
        } else {
            return "🔶 STOCK MOYEN";
        }
    }
    
    @Override
    public String toString() {
        return type + " - " + getPrixFormate();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Carburant carburant = (Carburant) obj;
        return id == carburant.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}