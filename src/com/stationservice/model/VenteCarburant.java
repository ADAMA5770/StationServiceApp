package com.stationservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Classe représentant une vente de carburant
 */
public class VenteCarburant {
    private int id;
    private int idPompe;
    private int idUtilisateur;
    private BigDecimal quantiteVendue;
    private BigDecimal montantTotal;
    private LocalDateTime dateVente;

    public VenteCarburant() {
    }

    public VenteCarburant(int idPompe, int idUtilisateur, BigDecimal quantiteVendue, BigDecimal montantTotal, LocalDateTime dateVente) {
        this.idPompe = idPompe;
        this.idUtilisateur = idUtilisateur;
        this.quantiteVendue = quantiteVendue;
        this.montantTotal = montantTotal;
        this.dateVente = dateVente;
    }

    public VenteCarburant(int id, int idPompe, int idUtilisateur, BigDecimal quantiteVendue, BigDecimal montantTotal, LocalDateTime dateVente) {
        this.id = id;
        this.idPompe = idPompe;
        this.idUtilisateur = idUtilisateur;
        this.quantiteVendue = quantiteVendue;
        this.montantTotal = montantTotal;
        this.dateVente = dateVente;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public int getIdPompe() {
        return idPompe;
    }

    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public BigDecimal getQuantiteVendue() {
        return quantiteVendue;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public LocalDateTime getDateVente() {
        return dateVente;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdPompe(int idPompe) {
        this.idPompe = idPompe;
    }

    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public void setQuantiteVendue(BigDecimal quantiteVendue) {
        this.quantiteVendue = quantiteVendue;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public void setDateVente(LocalDateTime dateVente) {
        this.dateVente = dateVente;
    }
}
