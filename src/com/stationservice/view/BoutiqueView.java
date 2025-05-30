package com.stationservice.view;

import com.stationservice.dao.ProduitDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * Système de Gestion Boutique Professionnel
 * Interface moderne pour la gestion des produits de station-service
 * @author Station Service Manager
 * @version 2.0
 */
public class BoutiqueView extends JPanel {
    
    // Composants principaux
    private JTable produitTable;
    private DefaultTableModel produitTableModel;
    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JLabel totalProductsLabel;
    private JLabel totalValueLabel;
    private JProgressBar stockAlert;
    
    // Données simulées (à remplacer par DAO)
    private List<Produit> produits = new ArrayList<>();
    private DecimalFormat currencyFormat = new DecimalFormat("#,##0.00 FCFA");
    
    // Couleurs du thème professionnel
    private static final Color PRIMARY_COLOR = new Color(41, 98, 255);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color WARNING_COLOR = new Color(251, 191, 36);
    private static final Color DANGER_COLOR = new Color(239, 68, 68);
    private static final Color BACKGROUND_COLOR = new Color(248, 250, 252);
    private static final Color CARD_COLOR = Color.WHITE;
    
    public BoutiqueView() {
       // initializeData();
       // setupFrame();
        initComponents();
        setupEventListeners();
        loadData();
        //setVisible(true);
    }
    
   /* private void setupFrame() {
        setTitle("🏪 Station Service - Gestion Boutique Pro");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setIconImage(createIcon());
        getContentPane().setBackground(BACKGROUND_COLOR);
    }
    */
    private Image createIcon() {
        // Création d'une icône simple
        return new ImageIcon(new byte[0]).getImage();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Panel principal avec marges
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(BACKGROUND_COLOR);
        
        // Header avec titre et statistiques
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Panel central avec recherche et tableau
        mainPanel.add(createCenterPanel(), BorderLayout.CENTER);
        
        // Panel des actions
        mainPanel.add(createActionPanel(), BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND_COLOR);
        
        // Titre principal
        JLabel titleLabel = new JLabel("🏪 Gestion Boutique Station-Service");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        // Panel des statistiques
        JPanel statsPanel = createStatsPanel();
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(statsPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 10, 5));
        statsPanel.setBackground(BACKGROUND_COLOR);
        
        // Cartes de statistiques
        totalProductsLabel = createStatCard("📦", "Total Produits", "0", PRIMARY_COLOR);
        totalValueLabel = createStatCard("💰", "Valeur Stock", "0 FCFA", SUCCESS_COLOR);

        statsPanel.add((JPanel) totalProductsLabel.getParent().getParent());
        statsPanel.add((JPanel) totalValueLabel.getParent().getParent());

        
        return statsPanel;
    }
    
private JLabel createStatCard(String icon, String title, String value, Color color) {
    JPanel card = new JPanel(new BorderLayout(5, 2));
    card.setBackground(CARD_COLOR);
    card.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(color.brighter(), 1),
        BorderFactory.createEmptyBorder(10, 15, 10, 15)
    ));

    JLabel iconLabel = new JLabel(icon);
    iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

    JLabel titleLabel = new JLabel(title);
    titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
    titleLabel.setForeground(Color.GRAY);

    JLabel valueLabel = new JLabel(value);
    valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    valueLabel.setForeground(color);

    JPanel textPanel = new JPanel(new GridLayout(2, 1));
    textPanel.setBackground(CARD_COLOR);
    textPanel.add(titleLabel);
    textPanel.add(valueLabel);

    card.add(iconLabel, BorderLayout.WEST);
    card.add(textPanel, BorderLayout.CENTER);

    return valueLabel;
}

    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(0, 15));
        centerPanel.setBackground(BACKGROUND_COLOR);
        
        // Panel de recherche et filtres
        centerPanel.add(createSearchPanel(), BorderLayout.NORTH);
        
        // Tableau des produits
        centerPanel.add(createTablePanel(), BorderLayout.CENTER);
        
        return centerPanel;
    }
    
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
        searchPanel.setBackground(CARD_COLOR);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        
        // Zone de recherche
        JPanel searchInputPanel = new JPanel(new BorderLayout(5, 0));
        searchInputPanel.setBackground(CARD_COLOR);
        
        JLabel searchIcon = new JLabel("🔍");
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        
        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        searchField.setToolTipText("Rechercher un produit...");
        
        // SUPPRESSION DES EFFETS DE SURVOL POUR LE CHAMP DE RECHERCHE
        searchField.setFocusable(true);
        searchField.putClientProperty("JTextField.showClearButton", Boolean.FALSE);
        
        searchInputPanel.add(searchIcon, BorderLayout.WEST);
        searchInputPanel.add(searchField, BorderLayout.CENTER);
        
        // Filtre par catégorie
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        filterPanel.setBackground(CARD_COLOR);
        
        JLabel filterLabel = new JLabel("Catégorie: ");
        filterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        categoryFilter = new JComboBox<>(new String[]{
            "Toutes", "Alimentation", "Boissons", "Tabac", "Accessoires Auto", "Hygiène"
        });
        categoryFilter.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        categoryFilter.setPreferredSize(new Dimension(150, 35));
        
        // SUPPRESSION DES EFFETS DE SURVOL POUR LA COMBOBOX
        categoryFilter.setFocusable(false);
        categoryFilter.putClientProperty("JComboBox.isPopDown", Boolean.FALSE);
        
        filterPanel.add(filterLabel);
        filterPanel.add(categoryFilter);
        
        searchPanel.add(searchInputPanel, BorderLayout.CENTER);
        searchPanel.add(filterPanel, BorderLayout.EAST);
        
        return searchPanel;
    }
    
    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(CARD_COLOR);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            "Liste des Produits",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 14),
            PRIMARY_COLOR
        ));
        
        // Configuration du tableau
        String[] columns = {
            "ID", "Code Barre", "Nom du Produit", "Catégorie", 
            "Prix Unitaire", "Stock", "Stock Min", "Fournisseur", "Statut"
        };
        
        produitTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tableau en lecture seule
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 4) return Double.class; // Prix
                if (columnIndex == 5 || columnIndex == 6) return Integer.class; // Stock
                return String.class;
            }
        };
        
        produitTable = new JTable(produitTableModel);
        setupTableAppearance();
        
        JScrollPane scrollPane = new JScrollPane(produitTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    private void setupTableAppearance() {
        // Style du header
        JTableHeader header = produitTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));
        
        // Style des cellules
        produitTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        produitTable.setRowHeight(35);
        produitTable.setGridColor(new Color(240, 240, 240));
        
        // SUPPRESSION DES EFFETS DE SURVOL DU TABLEAU
        // Couleurs de sélection fixes sans effet de survol
        produitTable.setSelectionBackground(new Color(230, 240, 255));
        produitTable.setSelectionForeground(Color.BLACK);
        
        // Désactivation des effets de survol du tableau
        produitTable.putClientProperty("Table.isFileList", Boolean.FALSE);
        produitTable.setFillsViewportHeight(false);
        
        // Largeurs des colonnes
        int[] columnWidths = {50, 100, 200, 120, 100, 80, 80, 150, 100};
        for (int i = 0; i < columnWidths.length && i < produitTable.getColumnCount(); i++) {
            produitTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }
        
        // Centrage de certaines colonnes
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        produitTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // ID
        produitTable.getColumnModel().getColumn(5).setCellRenderer(centerRenderer); // Stock
        produitTable.getColumnModel().getColumn(6).setCellRenderer(centerRenderer); // Stock Min
        
        // Renderer personnalisé pour le statut
        produitTable.getColumnModel().getColumn(8).setCellRenderer(new StatusRenderer());
        
        // Renderer pour les prix
        produitTable.getColumnModel().getColumn(4).setCellRenderer(new CurrencyRenderer());
    }
    
    private JPanel createActionPanel() {
        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setBackground(BACKGROUND_COLOR);
        
        // Panel des boutons principaux
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        
        // Boutons avec style simple et clair
        JButton ajouterBtn = createStyledButton("➕ Nouveau Produit", SUCCESS_COLOR);
        JButton modifierBtn = createStyledButton("✏️ Modifier", PRIMARY_COLOR);
        JButton supprimerBtn = createStyledButton("🗑️ Supprimer", DANGER_COLOR);
        JButton vendreBtn = createStyledButton("💰 Vendre", new Color(168, 85, 247));
        JButton inventaireBtn = createStyledButton("📊 Inventaire", new Color(59, 130, 246));
        JButton rapportBtn = createStyledButton("📈 Rapport", new Color(16, 185, 129));
        
        buttonPanel.add(ajouterBtn);
        buttonPanel.add(modifierBtn);
        buttonPanel.add(supprimerBtn);
        buttonPanel.add(vendreBtn);
        buttonPanel.add(inventaireBtn);
        buttonPanel.add(rapportBtn);
        
        // Panel d'alerte stock
        JPanel alertPanel = createStockAlertPanel();
        
        actionPanel.add(alertPanel, BorderLayout.WEST);
        actionPanel.add(buttonPanel, BorderLayout.EAST);
        
        return actionPanel;
    }
    
    private JPanel createStockAlertPanel() {
        JPanel alertPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        alertPanel.setBackground(BACKGROUND_COLOR);
        
        JLabel alertLabel = new JLabel("⚠️ Alertes Stock:");
        alertLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        alertLabel.setForeground(WARNING_COLOR);
        
        stockAlert = new JProgressBar(0, 100);
        stockAlert.setPreferredSize(new Dimension(200, 20));
        stockAlert.setStringPainted(true);
        stockAlert.setString("Stock OK");
        stockAlert.setForeground(SUCCESS_COLOR);
        
        alertPanel.add(alertLabel);
        alertPanel.add(stockAlert);
        
        return alertPanel;
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        
        // SUPPRESSION DE TOUS LES EFFETS DE SURVOL
        // Plus d'effet hover, boutons clairs et simples
        
        return button;
    }
    
    private void setupEventListeners() {
        // Recherche en temps réel
        searchField.addActionListener(e -> filterTable());
        
        // Filtre par catégorie
        categoryFilter.addActionListener(e -> filterTable());
        
        // SUPPRESSION DU DOUBLE-CLIC ET EFFETS DE SURVOL
        // Plus d'événements de souris pour éviter les effets de survol
    }
    
    private void filterTable() {
        // Implémentation du filtrage (à développer avec DAO)
        String searchText = searchField.getText().toLowerCase();
        String category = (String) categoryFilter.getSelectedItem();
        
        // TODO: Implémenter le filtrage réel
        System.out.println("Filtrage: " + searchText + " - Catégorie: " + category);
    }
    
    private void showProductDetails(int row) {
        // Affichage des détails du produit
        String productName = (String) produitTableModel.getValueAt(row, 2);
        JOptionPane.showMessageDialog(this, 
            "Détails du produit: " + productName + "\n(Fonctionnalité à implémenter)",
            "Détails Produit", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void initializeData() {
        // Données de test (à remplacer par DAO)
        produits.add(new Produit(1, "8901030825471", "Coca-Cola 33cl", "Boissons", 500.0, 45, 10, "Coca-Cola SARL"));
        produits.add(new Produit(2, "8901030825472", "Pain de mie", "Alimentation", 750.0, 5, 15, "Boulangerie Moderne"));
        produits.add(new Produit(3, "8901030825473", "Huile moteur 5W30", "Accessoires Auto", 15000.0, 25, 5, "Total Sénégal"));
        produits.add(new Produit(4, "8901030825474", "Marlboro Rouge", "Tabac", 2500.0, 8, 20, "Philip Morris"));
        produits.add(new Produit(5, "8901030825475", "Dentifrice Signal", "Hygiène", 1200.0, 30, 10, "Unilever"));
    }
    
   private void loadData() {
    try {
        ProduitDAO dao = new ProduitDAO();
        List<com.stationservice.model.Produit> produits = dao.getAllProduits();

        produitTableModel.setRowCount(0);
        int totalProduits = 0;
        double valeurTotale = 0;
        int produitsEnRupture = 0;

        for (com.stationservice.model.Produit p : produits) {
            String statut = p.getStock() <= p.getStockMin() ? "⚠️ Stock Faible" : "✅ Stock OK";
            if (p.getStock() <= p.getStockMin()) produitsEnRupture++;

            produitTableModel.addRow(new Object[]{
                p.getId(),
                "—", // Pas de code barre en base
                p.getNom(),
                "—", // Pas de catégorie en base
                p.getPrix().doubleValue(),
                p.getStock(),
                p.getStockMin(),
                "—", // Pas de fournisseur en base
                statut
            });

            totalProduits++;
            valeurTotale += p.getPrix().doubleValue() * p.getStock();
        }

        updateStats(totalProduits, valeurTotale, produitsEnRupture);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Erreur chargement des produits :\n" + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

    
    private void updateStats(int totalProduits, double valeurTotale, int produitsEnRupture) {
        totalProductsLabel.setText(String.valueOf(totalProduits));
        totalValueLabel.setText(currencyFormat.format(valeurTotale));
        
        // Mise à jour de l'alerte stock
        if (produitsEnRupture > 0) {
            stockAlert.setValue((produitsEnRupture * 100) / totalProduits);
            stockAlert.setString(produitsEnRupture + " produit(s) en alerte");
            stockAlert.setForeground(DANGER_COLOR);
        } else {
            stockAlert.setValue(100);
            stockAlert.setString("Stock OK");
            stockAlert.setForeground(SUCCESS_COLOR);
        }
    }
    
    // Classes internes pour le rendu des cellules
    private class StatusRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, 
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (!isSelected) {
                if (value.toString().contains("Stock Faible")) {
                    c.setBackground(new Color(254, 242, 242));
                    setForeground(DANGER_COLOR);
                } else {
                    c.setBackground(new Color(240, 253, 244));
                    setForeground(SUCCESS_COLOR);
                }
            }
            
            setHorizontalAlignment(CENTER);
            setFont(getFont().deriveFont(Font.BOLD));
            return c;
        }
    }
    
    private class CurrencyRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, 
                boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof Double) {
                value = currencyFormat.format((Double) value);
            }
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setHorizontalAlignment(RIGHT);
            setFont(getFont().deriveFont(Font.BOLD));
            return c;
        }
    }
    
    // Classe modèle Produit
   private static class Produit {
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

        private Produit(int i, String string, String cocaCola_33cl, String boissons, double d, int i0, int i1, String cocaCola_SARL) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public BigDecimal getPrix() { return prix; }
    public int getStock() { return stock; }
    public int getStockMin() { return stockMin; }
    }

        
        // Getters
        public int getId() {  int id = 0;
return id; }
        public String getCodeBarre() {  String codeBarre = null;
return codeBarre; }
        public String getNom() {  String nom = null;
return nom; }
        public String getCategorie() {  String categorie = null;
return categorie; }
        public double getPrix() {  double prix = 0;
return prix; }
        public int getStock() {  int stock = 0;
return stock; }
        public int getStockMin() {  int stockMin = 0;
return stockMin; }
        public String getFournisseur() {  String fournisseur = null;
return fournisseur; }
    }
    
    // Point d'entrée pour test