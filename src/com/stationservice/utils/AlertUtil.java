package com.stationservice.utils;

import javax.swing.*;
import java.awt.*;

public class AlertUtil {
    
    public static void showInfo(Component parent, String message) {
        showMessage(parent, message, "Information", JOptionPane.INFORMATION_MESSAGE, "ℹ️");
    }
    
    public static void showWarning(Component parent, String message) {
        showMessage(parent, message, "Attention", JOptionPane.WARNING_MESSAGE, "⚠️");
    }
    
    public static void showError(Component parent, String message) {
        showMessage(parent, message, "Erreur", JOptionPane.ERROR_MESSAGE, "❌");
    }
    
    public static void showSuccess(Component parent, String message) {
        showMessage(parent, message, "Succès", JOptionPane.INFORMATION_MESSAGE, "✅");
    }
    
    public static boolean showConfirmation(Component parent, String message) {
        int result = JOptionPane.showConfirmDialog(
            parent,
            "❓ " + message,
            "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        return result == JOptionPane.YES_OPTION;
    }
    
    public static String showInput(Component parent, String message, String title) {
        return JOptionPane.showInputDialog(parent, message, title, JOptionPane.QUESTION_MESSAGE);
    }
    
    private static void showMessage(Component parent, String message, String title, int messageType, String emoji) {
        // Créer un JLabel avec emoji et message
        JLabel label = new JLabel("<html><div style='text-align: center;'>" + 
                                 "<font size='5'>" + emoji + "</font><br><br>" + 
                                 message + "</div></html>");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        
        JOptionPane.showMessageDialog(parent, label, title, messageType);
    }
}