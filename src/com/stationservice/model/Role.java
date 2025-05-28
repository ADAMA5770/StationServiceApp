package com.stationservice.model;

/**
 * Classe représentant un rôle utilisateur dans le système
 * (Admin, Caissier, Technicien)
 */
public class Role {
    private int id;
    private String nom;
    
    // Constructeurs
    public Role() {}
    
    public Role(String nom) {
        this.nom = nom;
    }
    
    public Role(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    @Override
    public String toString() {
        return nom; // Pour l'affichage dans les ComboBox
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Role role = (Role) obj;
        return id == role.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}