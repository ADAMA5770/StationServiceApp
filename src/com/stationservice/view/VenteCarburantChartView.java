package com.stationservice.view;

import com.stationservice.dao.VenteCarburantDAO;
import com.stationservice.exceptions.DAOException;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.title.TextTitle;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.ui.HorizontalAlignment;
import org.jfree.ui.RectangleInsets;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RectangularShape;
import java.awt.geom.RoundRectangle2D;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

/**
 * Fenêtre moderne affichant le graphique des ventes carburant par jour
 */
public class VenteCarburantChartView extends JFrame {
    
    // Couleurs modernes cohérentes
    private static final Color PRIMARY_COLOR = new Color(37, 99, 235);
    private static final Color BACKGROUND_COLOR = new Color(248, 250, 252);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(17, 24, 39);
    private static final Color TEXT_SECONDARY = new Color(107, 114, 128);
    private static final Color BORDER_COLOR = new Color(229, 231, 235);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color CHART_GRADIENT_START = new Color(59, 130, 246);
    private static final Color CHART_GRADIENT_END = new Color(147, 197, 253);
    
    private JFreeChart chart;
    private ChartPanel chartPanel;
    private JLabel totalLabel;
    private JLabel countLabel;
    
    public VenteCarburantChartView() {
        initComponents();
        loadChartData();
        setupLayout();
        setVisible(true);
    }
    
    private void initComponents() {
        setTitle("Station Service - Analyse des Ventes");
        setMinimumSize(new Dimension(900, 650));
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        // Interface moderne
        getContentPane().setBackground(BACKGROUND_COLOR);
        
        // Labels pour les statistiques
        totalLabel = new JLabel("Total: 0 FCFA");
        countLabel = new JLabel("Nombre de jours: 0");
    }
    
    private void loadChartData() {
        try {
            VenteCarburantDAO dao = new VenteCarburantDAO();
            Map<String, BigDecimal> ventesParJour = dao.getVentesParJour();
            
            // Création du dataset
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            BigDecimal total = BigDecimal.ZERO;
            
            for (Map.Entry<String, BigDecimal> entry : ventesParJour.entrySet()) {
                dataset.addValue(entry.getValue(), "Ventes", entry.getKey());
                total = total.add(entry.getValue());
            }
            
            // Création du graphique
            createStyledChart(dataset);
            
            // Mise à jour des statistiques
            updateStatistics(total, ventesParJour.size());
            
        } catch (DAOException e) {
            showErrorDialog("Erreur lors du chargement des données : " + e.getMessage());
        }
    }
    
    private void createStyledChart(DefaultCategoryDataset dataset) {
        // Création du graphique de base
        chart = ChartFactory.createBarChart(
                "", // Pas de titre ici, on l'ajoutera manuellement
                "Date",
                "Montant (FCFA)",
                dataset,
                PlotOrientation.VERTICAL,
                false, // Pas de légende
                true,  // Tooltips
                false  // URLs
        );
        
        // Style moderne du graphique
        styleChart();
        
        // Création du panel de graphique
        chartPanel = new ChartPanel(chart);
        chartPanel.setBackground(CARD_COLOR);
        chartPanel.setBorder(new RoundedBorder(12, BORDER_COLOR));
        chartPanel.setPreferredSize(new Dimension(800, 400));
        
        // Configuration des interactions
        chartPanel.setMouseWheelEnabled(true);
        chartPanel.setZoomAroundAnchor(true);
    }
    
    private void styleChart() {
        // Fond du graphique
        chart.setBackgroundPaint(CARD_COLOR);
        chart.setBorderVisible(false);
        chart.setPadding(new RectangleInsets(20, 20, 20, 20));
        
        // Titre personnalisé
        TextTitle title = new TextTitle("📊 Ventes Carburant par Jour", 
                new Font("Segoe UI", Font.BOLD, 20));
        title.setPaint(TEXT_PRIMARY);
        title.setHorizontalAlignment(HorizontalAlignment.LEFT);
        title.setPadding(0, 0, 20, 0);
        chart.setTitle(title);
        
        // Style du plot
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(CARD_COLOR);
        plot.setDomainGridlinesVisible(false);
        plot.setRangeGridlinesVisible(true);
        plot.setRangeGridlinePaint(new Color(229, 231, 235));
        plot.setOutlineVisible(false);
        plot.setInsets(new RectangleInsets(10, 10, 10, 10));
        
        // Style des barres avec gradient
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        GradientPaint gradient = new GradientPaint(
                0, 0, CHART_GRADIENT_START,
                0, 300, CHART_GRADIENT_END
        );
        renderer.setSeriesPaint(0, gradient);
        renderer.setBarPainter(new StandardBarPainter());
        renderer.setItemMargin(0.1);
        
        // Style des axes
        styleAxes(plot);
    }
    
    private void styleAxes(CategoryPlot plot) {
        // Axe X (dates)
        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setLabelFont(new Font("Segoe UI", Font.BOLD, 12));
        domainAxis.setLabelPaint(TEXT_PRIMARY);
        domainAxis.setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 10));
        domainAxis.setTickLabelPaint(TEXT_SECONDARY);
        domainAxis.setAxisLineVisible(false);
        domainAxis.setTickMarksVisible(false);
        domainAxis.setCategoryLabelPositions(
                org.jfree.chart.axis.CategoryLabelPositions.UP_45);
        
        // Axe Y (montants)
        NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
        rangeAxis.setLabelFont(new Font("Segoe UI", Font.BOLD, 12));
        rangeAxis.setLabelPaint(TEXT_PRIMARY);
        rangeAxis.setTickLabelFont(new Font("Segoe UI", Font.PLAIN, 10));
        rangeAxis.setTickLabelPaint(TEXT_SECONDARY);
        rangeAxis.setAxisLineVisible(false);
        rangeAxis.setTickMarksVisible(false);
        
        // Format des nombres avec séparateurs
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.FRANCE);
        rangeAxis.setNumberFormatOverride(formatter);
    }
    
    private void updateStatistics(BigDecimal total, int count) {
        NumberFormat formatter = NumberFormat.getNumberInstance(Locale.FRANCE);
        
        totalLabel.setText("💰 Total des ventes: " + formatter.format(total) + " FCFA");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        totalLabel.setForeground(SUCCESS_COLOR);
        
        countLabel.setText("📅 Nombre de jours: " + count);
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        countLabel.setForeground(TEXT_SECONDARY);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel principal avec padding
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // En-tête avec statistiques et boutons
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Panel du graphique avec card design
        JPanel chartCard = createChartCard();
        mainPanel.add(chartCard, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Statistiques à gauche
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        statsPanel.setOpaque(false);
        
        JPanel totalPanel = createStatCard(totalLabel);
        JPanel countPanel = createStatCard(countLabel);
        
        statsPanel.add(totalPanel);
        statsPanel.add(Box.createHorizontalStrut(20));
        statsPanel.add(countPanel);
        
        // Boutons à droite
        JPanel buttonPanel = createButtonPanel();
        
        panel.add(statsPanel, BorderLayout.WEST);
        panel.add(buttonPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createStatCard(JLabel label) {
        JPanel card = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Ombre légère
                g2.setColor(new Color(0, 0, 0, 5));
                g2.fillRoundRect(2, 2, getWidth() - 2, getHeight() - 2, 8, 8);
                
                // Fond
                g2.setColor(CARD_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 2, 8, 8);
                
                // Bordure
                g2.setColor(BORDER_COLOR);
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth() - 3, getHeight() - 3, 8, 8);
                
                g2.dispose();
            }
        };
        
        card.setOpaque(false);
        card.add(label);
        
        return card;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panel.setOpaque(false);
        
        JButton refreshButton = createStyledButton("🔄 Actualiser");
        JButton exportButton = createStyledButton("💾 Exporter");
        
        refreshButton.addActionListener(e -> {
            loadChartData();
            chartPanel.repaint();
        });
        
        exportButton.addActionListener(e -> {
            // TODO: Implémenter l'export
            JOptionPane.showMessageDialog(this, 
                "Fonction d'export à implémenter", 
                "Information", 
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        panel.add(refreshButton);
        panel.add(exportButton);
        
        return panel;
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Couleur selon l'état
                Color bgColor = PRIMARY_COLOR;
                if (getModel().isPressed()) {
                    bgColor = PRIMARY_COLOR.darker();
                } else if (getModel().isRollover()) {
                    bgColor = new Color(29, 78, 216);
                }
                
                g2.setColor(bgColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                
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
        button.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        button.setPreferredSize(new Dimension(110, 32));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    private JPanel createChartCard() {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Ombre
                g2.setColor(new Color(0, 0, 0, 8));
                g2.fillRoundRect(4, 4, getWidth() - 4, getHeight() - 4, 12, 12);
                g2.setColor(new Color(0, 0, 0, 4));
                g2.fillRoundRect(2, 2, getWidth() - 2, getHeight() - 2, 12, 12);
                
                // Fond
                g2.setColor(CARD_COLOR);
                g2.fillRoundRect(0, 0, getWidth() - 4, getHeight() - 4, 12, 12);
                
                g2.dispose();
            }
        };
        
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        if (chartPanel != null) {
            chartPanel.setBorder(null);
            card.add(chartPanel, BorderLayout.CENTER);
        }
        
        return card;
    }
    
    private void showErrorDialog(String message) {
        JOptionPane.showMessageDialog(this,
                message,
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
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
            return new Insets(5, 5, 5, 5);
        }
    }
    
    // Painter pour les barres sans effet 3D
    private static class StandardBarPainter implements org.jfree.chart.renderer.category.BarPainter {
        @Override
        public void paintBar(Graphics2D g2, BarRenderer renderer, int row, int column, 
                           RectangularShape bar, org.jfree.ui.RectangleEdge base) {
            Paint itemPaint = renderer.getItemPaint(row, column);
            g2.setPaint(itemPaint);
            g2.fill(bar);
            
            // Bordure subtile
            g2.setStroke(new BasicStroke(1.0f));
            g2.setPaint(new Color(0, 0, 0, 30));
            g2.draw(bar);
        }
        
        @Override
        public void paintBarShadow(Graphics2D g2, BarRenderer renderer, int row, int column, 
                                 RectangularShape bar, org.jfree.ui.RectangleEdge base, boolean pegShadow) {
            // Pas d'ombre
        }
    }
}