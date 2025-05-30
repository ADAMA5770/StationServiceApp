package com.stationservice.view;

import com.stationservice.config.DBConnection;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

/**
 * Vue pour afficher le graphique des ventes de produits par jour
 */
public class VenteProduitChartView extends JFrame {
    
    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);
    
    public VenteProduitChartView() {
        initializeComponents();
        setupChart();
    }
    
    private void initializeComponents() {
        setTitle("📦 Graphique des Ventes Produits par Jour");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Icône de la fenêtre
        try {
            setIconImage(Toolkit.getDefaultToolkit().createImage("resources/chart-icon.png"));
        } catch (Exception e) {
            // Ignorer si l'icône n'existe pas
        }
    }
    
    private void setupChart() {
        try {
            // Créer le dataset avec les données de la base
            CategoryDataset dataset = createDataset();
            
            // Créer le graphique
            JFreeChart chart = ChartFactory.createBarChart(
                "Ventes de Produits par Jour",           // Titre
                "Date",                                   // Axe X
                "Montant Total (FCFA)",                  // Axe Y
                dataset                                   // Données
            );
            
            // Personnaliser l'apparence
            customizeChart(chart);
            
            // Créer le panel du graphique
            ChartPanel chartPanel = new ChartPanel(chart);
            chartPanel.setPreferredSize(new Dimension(950, 520));
            chartPanel.setBackground(BACKGROUND_COLOR);
            chartPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            
            // Ajouter à la fenêtre
            add(chartPanel, BorderLayout.CENTER);
            
            // Panel des boutons
            JPanel buttonPanel = createButtonPanel();
            add(buttonPanel, BorderLayout.SOUTH);
            
        } catch (Exception e) {
            showError("Erreur lors de la création du graphique", e);
        }
    }
    
    private CategoryDataset createDataset() throws SQLException {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        String query = """
            SELECT DATE(date_vente) as date_vente, 
                   SUM(montant_total) as total_ventes
            FROM ventes_produits 
            WHERE date_vente >= DATE_SUB(CURDATE(), INTERVAL 30 DAY)
            GROUP BY DATE(date_vente)
            ORDER BY DATE(date_vente)
            """;
        
        try (Connection conn = DBConnection.getInstance().getConnection();

             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM");
            
            while (rs.next()) {
                String date = dateFormat.format(rs.getDate("date_vente"));
                double montant = rs.getDouble("total_ventes");
                
                dataset.addValue(montant, "Ventes", date);
            }
            
            // Si pas de données, ajouter des données d'exemple
            if (dataset.getColumnCount() == 0) {
                dataset.addValue(0, "Ventes", "Aucune donnée");
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des données: " + e.getMessage());
            throw e;
        }
        
        return dataset;
    }
    
    private void customizeChart(JFreeChart chart) {
        // Style général
        chart.setBackgroundPaint(BACKGROUND_COLOR);
        chart.getTitle().setFont(TITLE_FONT);
        chart.getTitle().setPaint(new Color(44, 62, 80));
        
        // Style du plot
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setDomainGridlinePaint(new Color(230, 230, 230));
        plot.setRangeGridlinePaint(new Color(230, 230, 230));
        plot.setOutlineVisible(false);
        
        // Style des barres
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, PRIMARY_COLOR);
        renderer.setDrawBarOutline(false);
        
        // Gradient pour les barres
        GradientPaint gradient = new GradientPaint(
            0, 0, PRIMARY_COLOR,
            0, 300, PRIMARY_COLOR.darker()
        );
        renderer.setSeriesPaint(0, gradient);
        
        // Style des axes
        plot.getDomainAxis().setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 11));
        plot.getRangeAxis().setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 11));
        plot.getDomainAxis().setLabelFont(new Font("Segoe UI", Font.BOLD, 12));
        plot.getRangeAxis().setLabelFont(new Font("Segoe UI", Font.BOLD, 12));
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        // Bouton Actualiser
        JButton refreshButton = new JButton("🔄 Actualiser");
        refreshButton.setBackground(PRIMARY_COLOR);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        refreshButton.addActionListener(e -> {
            dispose();
            new VenteProduitChartView().setVisible(true);
        });
        
        // Bouton Fermer
        JButton closeButton = new JButton("❌ Fermer");
        closeButton.setBackground(new Color(231, 76, 60));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        closeButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        closeButton.addActionListener(e -> dispose());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(closeButton);
        
        return buttonPanel;
    }
    
    private void showError(String message, Exception e) {
        String errorMsg = message + "\n\nDétails: " + e.getMessage();
        
        JPanel errorPanel = new JPanel(new BorderLayout());
        errorPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        errorPanel.setBackground(BACKGROUND_COLOR);
        
        JLabel errorLabel = new JLabel("<html><div style='text-align: center;'>" +
                "<h2>❌ Erreur</h2>" +
                "<p>" + message + "</p>" +
                "<p style='color: #7f8c8d; font-size: 11px;'>" + e.getMessage() + "</p>" +
                "</div></html>");
        errorLabel.setHorizontalAlignment(JLabel.CENTER);
        errorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        errorPanel.add(errorLabel, BorderLayout.CENTER);
        add(errorPanel, BorderLayout.CENTER);
        
        System.err.println("Erreur VenteProduitChartView: " + errorMsg);
    }
    
    /**
     * Méthode statique pour ouvrir le graphique
     */
    public static void showChart() {
        SwingUtilities.invokeLater(() -> {
            try {
                new VenteProduitChartView().setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, 
                    "Erreur lors de l'ouverture du graphique des ventes produits:\n" + e.getMessage(),
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
    
    // Test de la classe
    public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        showChart();
    });
}

}