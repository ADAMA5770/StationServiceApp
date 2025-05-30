package com.stationservice.view;

import com.stationservice.controller.AuthController;
import com.stationservice.model.Utilisateur;
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;

public class LoginView extends JFrame {
    private JTextField loginField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JLabel statusLabel;
    private AuthController authController;
    
    // Couleurs modernes
    private static final Color PRIMARY_COLOR = new Color(37, 99, 235);
    private static final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private static final Color BACKGROUND_COLOR = new Color(248, 250, 252);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    private static final Color ERROR_COLOR = new Color(239, 68, 68);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    
    public LoginView() {
        authController = new AuthController();
        initComponents();
        setupLayout();
        setupEvents();
    }
    
    private void initComponents() {
        setTitle("Station Service - Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(450, 600));
        setSize(500, 650);
        setLocationRelativeTo(null);
        
        // Interface moderne et redimensionnable
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Composants avec design moderne
        loginField = createStyledTextField("Entrez votre identifiant");
        passwordField = createStyledPasswordField("Entrez votre mot de passe");
        loginButton = createStyledButton("Se connecter");
        statusLabel = new JLabel(" ");
        
        styleComponents();
    }
    
    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                if (!isOpaque()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.dispose();
                }
                super.paintComponent(g);
            }
        };
        
        field.setOpaque(false);
        field.setBorder(new RoundedBorder(8, BORDER_COLOR));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(280, 45));
        
        // Placeholder effect
        addPlaceholderEffect(field, placeholder);
        
        return field;
    }
    
    private JPasswordField createStyledPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                if (!isOpaque()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(getBackground());
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.dispose();
                }
                super.paintComponent(g);
            }
        };
        
        field.setOpaque(false);
        field.setBorder(new RoundedBorder(8, BORDER_COLOR));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(280, 45));
        
        // Placeholder effect
        addPlaceholderEffect(field, placeholder);
        
        return field;
    }
    
    private void addPlaceholderEffect(JTextField field, String placeholder) {
        field.setForeground(TEXT_SECONDARY);
        field.setText(placeholder);
        
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_PRIMARY);
                }
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(TEXT_SECONDARY);
                    field.setText(placeholder);
                }
            }
        });
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Couleur de fond selon l'état
                if (getModel().isPressed()) {
                    g2.setColor(PRIMARY_HOVER.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(PRIMARY_HOVER);
                } else {
                    g2.setColor(PRIMARY_COLOR);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                
                // Texte
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 2;
                g2.drawString(getText(), x, y);
                
                g2.dispose();
            }
        };
        
        button.setOpaque(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setPreferredSize(new Dimension(280, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private void styleComponents() {
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel principal avec padding
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        // Card de connexion
        JPanel loginCard = createLoginCard();
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        mainPanel.add(loginCard, gbc);
        
        // Espaceur pour centrer verticalement
        gbc.gridy = 1;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(Box.createVerticalGlue(), gbc);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createLoginCard() {
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Ombre
                g2.setColor(new Color(0, 0, 0, 10));
                g2.fillRoundRect(4, 4, getWidth() - 4, getHeight() - 4, 16, 16);
                g2.setColor(new Color(0, 0, 0, 5));
                g2.fillRoundRect(2, 2, getWidth() - 2, getHeight() - 2, 16, 16);
                
                // Fond de la card
                g2.setColor(CARD_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 16, 16);
                g2.dispose();
            }
        };
        
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        card.setMaximumSize(new Dimension(400, 500));
        
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Icône et titre
        JPanel headerPanel = createHeaderPanel();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 30, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        card.add(headerPanel, gbc);
        
        // Champ identifiant
        JLabel loginLabel = createFieldLabel("Identifiant");
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 8, 0);
        gbc.anchor = GridBagConstraints.WEST;
        card.add(loginLabel, gbc);
        
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        card.add(loginField, gbc);
        
        // Champ mot de passe
        JLabel passwordLabel = createFieldLabel("Mot de passe");
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 8, 0);
        gbc.fill = GridBagConstraints.NONE;
        card.add(passwordLabel, gbc);
        
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 25, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        card.add(passwordField, gbc);
        
        // Bouton de connexion
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(loginButton, gbc);
        
        // Message de statut
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 20, 0);
        card.add(statusLabel, gbc);
        
        // Informations de test
        JPanel infoPanel = createInfoPanel();
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(infoPanel, gbc);
        
        return card;
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panel.setOpaque(false);
        
        // Icône
        JLabel iconLabel = new JLabel("⛽");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        
        JPanel iconPanel = new JPanel(new FlowLayout());
        iconPanel.setOpaque(false);
        iconPanel.add(iconLabel);
        
        // Titre et sous-titre
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Station Service");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Système de gestion");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitleLabel);
        
        panel.add(iconPanel);
        panel.add(textPanel);
        
        return panel;
    }
    
    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXT_PRIMARY);
        return label;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        JLabel titleLabel = new JLabel("Comptes de démonstration");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        titleLabel.setForeground(TEXT_SECONDARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel accountsLabel = new JLabel("<html><center>admin/admin<br/>jean/jean<br/>pierre/pierre</center></html>");
        accountsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        accountsLabel.setForeground(TEXT_SECONDARY);
        accountsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(accountsLabel);
        
        return panel;
    }
    
    private void setupEvents() {
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticate();
            }
        });
        
        // Enter sur les champs
        ActionListener enterAction = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticate();
            }
        };
        
        passwordField.addActionListener(enterAction);
        loginField.addActionListener(enterAction);
    }
    
    private void authenticate() {
        String login = getFieldText(loginField, "Entrez votre identifiant");
        String password = getFieldText(passwordField, "Entrez votre mot de passe");
        
        if (login.isEmpty() || password.isEmpty()) {
            showStatus("Veuillez remplir tous les champs", ERROR_COLOR);
            return;
        }
        
        try {
            Utilisateur user = authController.authenticate(login, password);
            if (user != null) {
                showStatus("Connexion réussie !", SUCCESS_COLOR);
                
                // Ouvrir le dashboard avec un délai pour voir le message
                Timer timer = new Timer(1000, e -> {
                    SwingUtilities.invokeLater(() -> {
                        new DashboardView(user).setVisible(true);
                        dispose();
                    });
                });
                timer.setRepeats(false);
                timer.start();
            } else {
                showStatus("Identifiants incorrects", ERROR_COLOR);
            }
        } catch (Exception ex) {
            showStatus("Erreur de connexion", ERROR_COLOR);
            ex.printStackTrace();
        }
    }
    
    private String getFieldText(JTextField field, String placeholder) {
        String text = field.getText().trim();
        return text.equals(placeholder) ? "" : text;
    }
    
    private void showStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
        
        // Animation de fade-out pour les messages d'erreur
        if (color == ERROR_COLOR) {
            Timer timer = new Timer(3000, e -> statusLabel.setText(" "));
            timer.setRepeats(false);
            timer.start();
        }
    }
    
    // Classe pour les bordures arrondies
    private static class RoundedBorder extends AbstractBorder {
        private final int radius;
        private final Color borderColor;
        
        public RoundedBorder(int radius, Color borderColor) {
            this.radius = radius;
            this.borderColor = borderColor;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1));
            g2.draw(new RoundRectangle2D.Float(x, y, width - 1, height - 1, radius, radius));
            g2.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(12, 16, 12, 16);
        }
    }
}