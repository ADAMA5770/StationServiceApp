package com.stationservice.view;

import com.stationservice.controller.AuthController;
import com.stationservice.model.Utilisateur;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginView extends JFrame {
    private JTextField loginField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel statusLabel;
    private AuthController authController;
    
    public LoginView() {
        authController = new AuthController();
        initComponents();
        setupLayout();
        setupEvents();
    }
    
    private void initComponents() {
        setTitle("🏪 Station Service - Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Style moderne
        getContentPane().setBackground(new Color(45, 52, 64));
        
        loginField = new JTextField(20);
        passwordField = new JPasswordField(20);
        loginButton = new JButton("🔑 Se connecter");
        statusLabel = new JLabel(" ");
        
        // Style des composants
        styleComponents();
    }
    
    private void styleComponents() {
        // Style du bouton
        loginButton.setBackground(new Color(46, 125, 50));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        loginButton.setFocusPainted(false);
        
        // Style des champs
        loginField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        
        loginField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        statusLabel.setForeground(Color.RED);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
    }
    
    private void setupLayout() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Titre
        JLabel titleLabel = new JLabel("🏪 STATION SERVICE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 30, 0);
        add(titleLabel, gbc);
        
        // Login
        JLabel loginLabel = new JLabel("👤 Identifiant :");
        loginLabel.setForeground(Color.WHITE);
        loginLabel.setFont(new Font("Arial", Font.BOLD, 12));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 0, 5, 10);
        gbc.anchor = GridBagConstraints.EAST;
        add(loginLabel, gbc);
        
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(loginField, gbc);
        
        // Password
        JLabel passwordLabel = new JLabel("🔒 Mot de passe :");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 12));
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        add(passwordLabel, gbc);
        
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        add(passwordField, gbc);
        
        // Bouton
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 0, 10, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        add(loginButton, gbc);
        
        // Status
        gbc.gridy = 4;
        gbc.insets = new Insets(10, 0, 0, 0);
        add(statusLabel, gbc);
        
        // Info utilisateurs
        JLabel infoLabel = new JLabel("<html><center>👥 Comptes de test :<br/>" +
                "admin/admin - jean/jean - pierre/pierre</center></html>");
        infoLabel.setForeground(new Color(200, 200, 200));
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        gbc.gridy = 5;
        gbc.insets = new Insets(20, 0, 0, 0);
        add(infoLabel, gbc);
    }
    
    private void setupEvents() {
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticate();
            }
        });
        
        // Enter sur password
        passwordField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticate();
            }
        });
    }
    
    private void authenticate() {
        String login = loginField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (login.isEmpty() || password.isEmpty()) {
            statusLabel.setText("❌ Veuillez remplir tous les champs");
            return;
        }
        
        try {
            Utilisateur user = authController.authenticate(login, password);
            if (user != null) {
                statusLabel.setForeground(Color.GREEN);
                statusLabel.setText("✅ Connexion réussie !");
                
                // Ouvrir le dashboard
                SwingUtilities.invokeLater(() -> {
                    new DashboardView(user).setVisible(true);
                    dispose();
                });
            } else {
                statusLabel.setForeground(Color.RED);
                statusLabel.setText("❌ Identifiants incorrects");
            }
        } catch (Exception ex) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("❌ Erreur de connexion");
            ex.printStackTrace();
        }
    }
}