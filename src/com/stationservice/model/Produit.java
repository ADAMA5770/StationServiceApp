package com.stationservice.model;

import java.math.BigDecimal;

public class Produit {
    private int id;
    private String nom;
    private BigDecimal prix;
    private int stock;
    private int stockMin;

    public Produit(int id, String nom, BigDecimal prix, int stock, int stockMin) {
        this.id = id;
        this.nom = nom;
        this.prix = prix;
        this.stock = stock;
        this.stockMin = stockMin;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public BigDecimal getPrix() { return prix; }
    public int getStock() { return stock; }
    public int getStockMin() { return stockMin; }
}
