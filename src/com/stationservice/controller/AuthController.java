package com.stationservice.controller;

import com.stationservice.dao.UtilisateurDAO;
import com.stationservice.model.Utilisateur;

public class AuthController {

    public static Utilisateur getUtilisateurConnecte() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private UtilisateurDAO utilisateurDAO;

    public AuthController() {
        this.utilisateurDAO = new UtilisateurDAO();
    }

    public Utilisateur authenticate(String login, String password) {
        try {
            return utilisateurDAO.authentifier(login, password);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'authentification : " + e.getMessage());
            return null;
        }
    }

    public void logout() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
