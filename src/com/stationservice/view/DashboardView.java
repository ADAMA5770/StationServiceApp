package com.stationservice.view;

import com.stationservice.model.Utilisateur;
import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {
    private Utilisateur utilisateurConnecte;
    private JLabel welcomeLabel;
    private JPanel mainPanel;
    private JPanel menuPanel;

    public DashboardView(Utilisateur user) {
        this.utilisateurConnecte = user;
        initComponents();
        setupLayout();
    }

    private void initComponents() {
        setTitle("🏪 Station Service - Tableau de Bord");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(240, 242, 245));
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        menuPanel = createMenuPanel();
        add(menuPanel, BorderLayout.WEST);
        mainPanel = createMainPanel();
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(33, 150, 243));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("🏪 STATION SERVICE - GESTION");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);

        String userInfo = utilisateurConnecte != null ?
            "👤 Bienvenue, " + utilisateurConnecte.getPrenom() + " " + utilisateurConnecte.getNom() +
            " (" + utilisateurConnecte.getRole().getNom() + ")" : "👤 Bienvenue";

        welcomeLabel = new JLabel(userInfo);
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        welcomeLabel.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("🚪 Déconnexion");
        logoutButton.setBackground(new Color(244, 67, 54));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        logoutButton.setFocusPainted(false);

        logoutButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this,
                "Êtes-vous sûr de vouloir vous déconnecter ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                new LoginView().setVisible(true);
                dispose();
            }
        });

        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(welcomeLabel, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.EAST);

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(55, 71, 79));
        panel.setPreferredSize(new Dimension(250, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        if (utilisateurConnecte != null && utilisateurConnecte.getRole() != null) {
            String role = utilisateurConnecte.getRole().getNom();

            if (role.equals("Admin")) {
                addMenuButton(panel, "⛽ Gestion Carburants", "carburant");
                addMenuButton(panel, "🛍️ Gestion Boutique", "boutique");
                addMenuButton(panel, "🔧 Gestion Pompes", "pompes");
                addMenuButton(panel, "👥 Gestion Utilisateurs", "utilisateurs");
                addMenuButton(panel, "📊 Rapports", "rapports");
            } else if (role.equals("Caissier")) {
                addMenuButton(panel, "⛽ Ventes Carburant", "vente-carburant");
                addMenuButton(panel, "🛍️ Ventes Boutique", "vente-boutique");
                addMenuButton(panel, "📋 Stocks", "stocks");
            } else if (role.equals("Technicien")) {
                addMenuButton(panel, "🔧 Entretien Pompes", "entretien");
                addMenuButton(panel, "⚙️ Maintenance", "maintenance");
            }
        }

        return panel;
    }

    private void addMenuButton(JPanel panel, String text, String action) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(220, 50));
        button.setPreferredSize(new Dimension(220, 50));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createLineBorder(new Color(255, 193, 7), 3)); // Bordure jaune vif
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        if (text.equals("⛽ Gestion Carburants")) {
            // Bouton Gestion Carburants très visible
            button.setBackground(new Color(255, 193, 7));  // jaune vif
            button.setForeground(Color.BLACK);
        } else {
            // Autres boutons style standard
            button.setBackground(new Color(69, 90, 100));
            button.setForeground(Color.WHITE);
        }

        // Plus d'effet au survol (suppression des MouseListener)

        button.addActionListener(e -> handleMenuAction(action));

        panel.add(Box.createVerticalStrut(10));
        panel.add(button);
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel welcomeMessage = new JLabel("<html><center>" +
                "<h1>🏪 Bienvenue dans votre Station Service</h1>" +
                "<p>Sélectionnez une option dans le menu de gauche pour commencer.</p>" +
                "<br/><br/>" +
                "<p><b>📊 Tableau de bord - Résumé du jour</b></p>" +
                "<p>🕐 " + java.time.LocalDateTime.now().format(
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) + "</p>" +
                "</center></html>");
        welcomeMessage.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeMessage.setFont(new Font("Arial", Font.PLAIN, 16));

        panel.add(welcomeMessage, BorderLayout.CENTER);

        return panel;
    }

    private void handleMenuAction(String action) {
        mainPanel.removeAll();

        JLabel moduleLabel = new JLabel("🚧 Module " + action + " - En développement", SwingConstants.CENTER);
        moduleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        mainPanel.add(moduleLabel, BorderLayout.CENTER);

        mainPanel.revalidate();
        mainPanel.repaint();
    }
}
