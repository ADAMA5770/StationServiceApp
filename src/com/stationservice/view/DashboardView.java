package com.stationservice.view;

import com.stationservice.dao.*;
import com.stationservice.exceptions.DAOException;
import com.stationservice.model.Utilisateur;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DashboardView extends JFrame {
    private Utilisateur utilisateurConnecte;
    private JPanel mainPanel;
    private JPanel menuPanel;

    private JLabel carburantLabel;
    private JLabel venteCarburantLabel;
    private JLabel venteProduitLabel;
    private JLabel utilisateursLabel;

    // Couleurs modernes et professionnelles
    private static final Color PRIMARY_COLOR = new Color(24, 119, 242);
    private static final Color SECONDARY_COLOR = new Color(66, 103, 178);
    private static final Color ACCENT_COLOR = new Color(40, 167, 69);
    private static final Color WARNING_COLOR = new Color(255, 193, 7);
    private static final Color DANGER_COLOR = new Color(220, 53, 69);
    private static final Color SIDEBAR_COLOR = new Color(52, 58, 64);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color CARD_BACKGROUND = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(33, 37, 41);
    private static final Color TEXT_SECONDARY = new Color(108, 117, 125);

    public DashboardView(Utilisateur user) {
        this.utilisateurConnecte = user;
        initComponents();
        setupLayout();
        chargerStatistiques();
    }

    private void initComponents() {
        setTitle("Station Service - Tableau de Bord");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Définir l'icône de la fenêtre
        try {
            setIconImage(createIcon());
        } catch (Exception e) {
            // Icône par défaut si erreur
        }
    }

    private Image createIcon() {
        // Créer une icône simple pour l'application
        BufferedImage icon = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = icon.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(PRIMARY_COLOR);
        g2.fillOval(2, 2, 28, 28);
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        FontMetrics fm = g2.getFontMetrics();
        String text = "S";
        int x = (32 - fm.stringWidth(text)) / 2;
        int y = ((32 - fm.getHeight()) / 2) + fm.getAscent();
        g2.drawString(text, x, y);
        g2.dispose();
        return icon;
    }

    private void setupLayout() {
        setLayout(new BorderLayout(0, 0));
        add(createHeaderPanel(), BorderLayout.NORTH);
        menuPanel = createMenuPanel();
        add(menuPanel, BorderLayout.WEST);
        mainPanel = createMainPanel();
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panel.setPreferredSize(new Dimension(0, 80));

        // Logo et titre
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        leftPanel.setOpaque(false);
        
        JLabel logoLabel = new JLabel("⛽");
        logoLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        logoLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 15));
        
        JLabel titleLabel = new JLabel("STATION SERVICE");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        leftPanel.add(logoLabel);
        leftPanel.add(titleLabel);

        // Informations utilisateur
        String userInfo = utilisateurConnecte != null ?
                utilisateurConnecte.getPrenom() + " " + utilisateurConnecte.getNom() +
                        " • " + utilisateurConnecte.getRole().getNom() : "Utilisateur";

        JLabel welcomeLabel = new JLabel("Bienvenue, " + userInfo);
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeLabel.setForeground(new Color(255, 255, 255, 200));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Bouton déconnexion moderne
        JButton logoutButton = createModernButton("Déconnexion", DANGER_COLOR);
        logoutButton.setPreferredSize(new Dimension(120, 40));
        logoutButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this,
                    "Êtes-vous sûr de vouloir vous déconnecter ?",
                    "Confirmation de déconnexion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (result == JOptionPane.YES_OPTION) {
                new LoginView().setVisible(true);
                dispose();
            }
        });

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(welcomeLabel, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.EAST);

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(SIDEBAR_COLOR);
        panel.setPreferredSize(new Dimension(280, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        // Titre du menu
        JLabel menuTitle = new JLabel("NAVIGATION");
        menuTitle.setForeground(new Color(255, 255, 255, 150));
        menuTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        menuTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        menuTitle.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 0));
        panel.add(menuTitle);

        if (utilisateurConnecte != null && utilisateurConnecte.getRole() != null) {
            String role = utilisateurConnecte.getRole().getNom();

            if (role.equalsIgnoreCase("Admin")) {
                addMenuButton(panel, "⛽", "Gestion Carburants", "carburant", true);
                addMenuButton(panel, "🛍️", "Gestion Boutique", "boutique", false);
                addMenuButton(panel, "🔧", "Gestion Pompes", "pompes", false);
                addMenuButton(panel, "👥", "Gestion Utilisateurs", "utilisateurs", false);
                addMenuButton(panel, "📊", "Rapports & Analytics", "rapports", false);
            } else if (role.equalsIgnoreCase("Caissier")) {
                addMenuButton(panel, "⛽", "Ventes Carburant", "vente-carburant", true);
                addMenuButton(panel, "🛍️", "Ventes Boutique", "vente-boutique", false);
                addMenuButton(panel, "📋", "Gestion Stocks", "stocks", false);
            } else if (role.equalsIgnoreCase("Technicien")) {
                addMenuButton(panel, "🔧", "Entretien Pompes", "entretien", true);
                addMenuButton(panel, "⚙️", "Maintenance", "maintenance", false);
            }
        }

        // Spacer
        panel.add(Box.createVerticalGlue());

        // Footer du menu
        JLabel footerLabel = new JLabel("Version 2.0");
        footerLabel.setForeground(new Color(255, 255, 255, 100));
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(footerLabel);

        return panel;
    }

    private void addMenuButton(JPanel panel, String icon, String text, String action, boolean isActive) {
        JPanel buttonContainer = new JPanel(new BorderLayout());
        buttonContainer.setOpaque(false);
        buttonContainer.setMaximumSize(new Dimension(240, 55));
        buttonContainer.setPreferredSize(new Dimension(240, 55));

        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (isActive) {
            button.setBackground(new Color(PRIMARY_COLOR.getRed(), PRIMARY_COLOR.getGreen(), PRIMARY_COLOR.getBlue(), 30));
            button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY_COLOR, 1),
                BorderFactory.createEmptyBorder(11, 14, 11, 14)
            ));
        } else {
            button.setBackground(new Color(0, 0, 0, 0));
            button.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        }

        // Icône
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        iconLabel.setPreferredSize(new Dimension(30, 30));

        // Texte
        JLabel textLabel = new JLabel(text);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textLabel.setForeground(Color.WHITE);
        textLabel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));

        button.add(iconLabel, BorderLayout.WEST);
        button.add(textLabel, BorderLayout.CENTER);

        // Effet hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (!isActive) {
                    button.setBackground(new Color(255, 255, 255, 10));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (!isActive) {
                    button.setBackground(new Color(0, 0, 0, 0));
                }
            }
        });

        button.addActionListener(e -> handleMenuAction(action));
        
        buttonContainer.add(button, BorderLayout.CENTER);
        panel.add(Box.createVerticalStrut(5));
        panel.add(buttonContainer);
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header avec titre et bouton refresh
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JLabel dashboardTitle = new JLabel("Tableau de Bord");
        dashboardTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        dashboardTitle.setForeground(TEXT_PRIMARY);

        JButton refreshButton = createModernButton("🔄 Actualiser", ACCENT_COLOR);
        refreshButton.setPreferredSize(new Dimension(140, 45));
        refreshButton.addActionListener(e -> {
            chargerStatistiques();
            showNotification("Données actualisées avec succès");
        });

        headerPanel.add(dashboardTitle, BorderLayout.WEST);
        headerPanel.add(refreshButton, BorderLayout.EAST);

        // Cartes statistiques avec dimensions parfaitement carrées
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 25, 25));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        carburantLabel = new JLabel("...", SwingConstants.CENTER);
        venteCarburantLabel = new JLabel("...", SwingConstants.CENTER);
        venteProduitLabel = new JLabel("...", SwingConstants.CENTER);
        utilisateursLabel = new JLabel("...", SwingConstants.CENTER);

        cardsPanel.add(createProfessionalStatCard("Stock Carburant", carburantLabel, "⛽", new Color(52, 152, 219)));
        cardsPanel.add(createProfessionalStatCard("Ventes du Jour", venteCarburantLabel, "💰", new Color(46, 204, 113)));
        cardsPanel.add(createProfessionalStatCard("Produits Vendus", venteProduitLabel, "🛍️", new Color(155, 89, 182)));
        cardsPanel.add(createProfessionalStatCard("Utilisateurs Actifs", utilisateursLabel, "👥", new Color(230, 126, 34)));

        // Panel inférieur avec date et actions
        JPanel bottomPanel = createBottomPanel();

        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(cardsPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createProfessionalStatCard(String title, JLabel valueLabel, String icon, Color accentColor) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Ombre portée
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fillRoundRect(2, 2, getWidth() - 2, getHeight() - 2, 15, 15);
                
                // Fond de la carte
                g2.setColor(CARD_BACKGROUND);
                g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 12, 12);
                
                g2.dispose();
            }
        };
        
        card.setOpaque(false);
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(200, 200)); // Dimensions parfaitement carrées
        card.setMinimumSize(new Dimension(200, 200));
        card.setMaximumSize(new Dimension(200, 200));
        card.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Header de la carte avec icône
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        iconLabel.setHorizontalAlignment(SwingConstants.LEFT);

        JPanel indicatorPanel = new JPanel();
        indicatorPanel.setBackground(accentColor);
        indicatorPanel.setPreferredSize(new Dimension(4, 25));
        indicatorPanel.setOpaque(true);

        headerPanel.add(iconLabel, BorderLayout.WEST);
        headerPanel.add(indicatorPanel, BorderLayout.EAST);

        // Titre
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT_SECONDARY);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setHorizontalAlignment(SwingConstants.LEFT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(8, 0, 15, 0));

        // Valeur
        valueLabel.setForeground(TEXT_PRIMARY);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setHorizontalAlignment(SwingConstants.LEFT);

        card.add(headerPanel, BorderLayout.NORTH);
        card.add(titleLabel, BorderLayout.CENTER);
        card.add(valueLabel, BorderLayout.SOUTH);

        // Effet hover
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        });

        return card;
    }

// [...] toutes tes importations précédentes
// PAS DE CHANGEMENTS ici

// Dans la méthode createBottomPanel()
private JPanel createBottomPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setOpaque(false);
    panel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(0, 0, 0, 10)),
        BorderFactory.createEmptyBorder(25, 0, 0, 0)
    ));

    // Informations de session
    JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
    infoPanel.setOpaque(false);

    JLabel dateLabel = new JLabel("🕐 " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy • HH:mm")));
    dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    dateLabel.setForeground(TEXT_SECONDARY);

    infoPanel.add(dateLabel);

    // Actions rapides
    JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
    actionsPanel.setOpaque(false);

    // 📥 Export
    JButton exportButton = createModernButton("📥 Exporter", new Color(108, 117, 125));
    exportButton.setPreferredSize(new Dimension(120, 40));
    exportButton.addActionListener(e -> showNotification("Fonction d'export en développement"));
    actionsPanel.add(exportButton);

    // 📊 Carburant
    JButton chartButton = createModernButton("📊 Analytics", SECONDARY_COLOR);
    chartButton.setPreferredSize(new Dimension(130, 40));
    chartButton.addActionListener(e -> new VenteCarburantChartView());
    actionsPanel.add(chartButton);

    // ✅ 📦 Produit
    JButton produitChartButton = createModernButton("📦 Voir Graphique Produits", new Color(52, 152, 219));
    produitChartButton.setPreferredSize(new Dimension(200, 40));
    produitChartButton.addActionListener(e -> VenteProduitChartView.showChart());

    actionsPanel.add(produitChartButton);

    panel.add(infoPanel, BorderLayout.WEST);
    panel.add(actionsPanel, BorderLayout.EAST);

    return panel;
}


    private JButton createModernButton(String text, Color backgroundColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(backgroundColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(
                        Math.min(255, backgroundColor.getRed() + 20),
                        Math.min(255, backgroundColor.getGreen() + 20),
                        Math.min(255, backgroundColor.getBlue() + 20)
                    ));
                } else {
                    g2.setColor(backgroundColor);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }

    private void chargerStatistiques() {
        try {
            BigDecimal stockCarburant = new CarburantDAO().getTotalStockRestant();
            BigDecimal ventesCarburant = new VenteCarburantDAO().getVentesDuJour();
            BigDecimal ventesProduits = new VenteProduitDAO().getVentesProduitsDuJour();
            int nbUtilisateurs = new UtilisateurDAO().getNombreUtilisateurs();

            carburantLabel.setText(formatValue(stockCarburant) + " L");
            venteCarburantLabel.setText(formatValue(ventesCarburant) + " FCFA");
            venteProduitLabel.setText(formatValue(ventesProduits) + " FCFA");
            utilisateursLabel.setText(String.valueOf(nbUtilisateurs));

        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this,
                    "Erreur lors du chargement des données :\n" + e.getMessage(),
                    "Erreur de données", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String formatValue(BigDecimal value) {
        if (value == null) return "0";
        
        if (value.compareTo(new BigDecimal("1000000")) >= 0) {
            return String.format("%.1fM", value.divide(new BigDecimal("1000000")).doubleValue());
        } else if (value.compareTo(new BigDecimal("1000")) >= 0) {
            return String.format("%.1fK", value.divide(new BigDecimal("1000")).doubleValue());
        } else {
            return value.toString();
        }
    }

    private void showNotification(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

   private void handleMenuAction(String action) {
    mainPanel.removeAll();

  if (action.equalsIgnoreCase("rapports")) {
    new VenteCarburantChartView();
} else if (action.equalsIgnoreCase("boutique")) {
    mainPanel.add(new BoutiqueView(), BorderLayout.CENTER);
} else {
    JPanel modulePanel = new JPanel(new BorderLayout());
    modulePanel.setBackground(BACKGROUND_COLOR);
    modulePanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

    JLabel moduleLabel = new JLabel("🚧 Module " + action.toUpperCase() + " en développement", SwingConstants.CENTER);
    moduleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
    moduleLabel.setForeground(TEXT_SECONDARY);

    modulePanel.add(moduleLabel, BorderLayout.CENTER);
    mainPanel.add(modulePanel, BorderLayout.CENTER);
}


    mainPanel.revalidate();
    mainPanel.repaint();
}

}