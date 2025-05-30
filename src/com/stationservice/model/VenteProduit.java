package com.stationservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Représente une vente d'article dans la boutique
 */
public class VenteProduit {

    private int id;
    private int idProduit;
    private int idUtilisateur;
    private int quantiteVendue;
    private BigDecimal montantTotal;
    private LocalDateTime dateVente;

    public VenteProduit() {}

    public VenteProduit(int idProduit, int idUtilisateur, int quantiteVendue, BigDecimal montantTotal, LocalDateTime dateVente) {
        this.idProduit = idProduit;
        this.idUtilisateur = idUtilisateur;
        this.quantiteVendue = quantiteVendue;
        this.montantTotal = montantTotal;
        this.dateVente = dateVente;
    }

    public VenteProduit(int id, int idProduit, int idUtilisateur, int quantiteVendue, BigDecimal montantTotal, LocalDateTime dateVente) {
        this.id = id;
        this.idProduit = idProduit;
        this.idUtilisateur = idUtilisateur;
        this.quantiteVendue = quantiteVendue;
        this.montantTotal = montantTotal;
        this.dateVente = dateVente;
    }

    // Getters / Setters
    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public int getIdProduit() { return idProduit; }

    public void setIdProduit(int idProduit) { this.idProduit = idProduit; }

    public int getIdUtilisateur() { return idUtilisateur; }

    public void setIdUtilisateur(int idUtilisateur) { this.idUtilisateur = idUtilisateur; }

    public int getQuantiteVendue() { return quantiteVendue; }

    public void setQuantiteVendue(int quantiteVendue) { this.quantiteVendue = quantiteVendue; }

    public BigDecimal getMontantTotal() { return montantTotal; }

    public void setMontantTotal(BigDecimal montantTotal) { this.montantTotal = montantTotal; }

    public LocalDateTime getDateVente() { return dateVente; }

    public void setDateVente(LocalDateTime dateVente) { this.dateVente = dateVente; }
}
