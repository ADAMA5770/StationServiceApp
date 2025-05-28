package com.stationservice.model;

/**
 * Classe représentant un utilisateur du système
 */
public class Utilisateur {
    private int id;
    private String nom;
    private String prenom;
    private String login;
    private String motDePasse;
    private int idRole;
    private Role role; // Objet Role associé

    // Constructeurs
    public Utilisateur() {}

    public Utilisateur(String nom, String prenom, String login, String motDePasse, int idRole) {
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasse = motDePasse;
        this.idRole = idRole;
    }

    public Utilisateur(int id, String nom, String prenom, String login, String motDePasse, int idRole) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasse = motDePasse;
        this.idRole = idRole;
    }

    public Utilisateur(String login, String motDePasse, String prenom, String nom, Role role) {
        this.login = login;
        this.motDePasse = motDePasse;
        this.prenom = prenom;
        this.nom = nom;
        this.role = role;
        if (role != null) {
            this.idRole = role.getId();
        }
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

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public int getIdRole() {
        return idRole;
    }

    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
        if (role != null) {
            this.idRole = role.getId();
        }
    }

    /**
     * Retourne le nom complet de l'utilisateur
     */
    public String getNomComplet() {
        return prenom + " " + nom;
    }

    /**
     * Vérifie si l'utilisateur a un rôle spécifique
     */
    public boolean hasRole(String nomRole) {
        return role != null && role.getNom().equalsIgnoreCase(nomRole);
    }

    /**
     * Vérifie si l'utilisateur est admin
     */
    public boolean isAdmin() {
        return hasRole("Admin");
    }

    /**
     * Vérifie si l'utilisateur est caissier
     */
    public boolean isCaissier() {
        return hasRole("Caissier");
    }

    /**
     * Vérifie si l'utilisateur est technicien
     */
    public boolean isTechnicien() {
        return hasRole("Technicien");
    }

    @Override
    public String toString() {
        return getNomComplet() + " (" + (role != null ? role.getNom() : "Aucun rôle") + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Utilisateur that = (Utilisateur) obj;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
