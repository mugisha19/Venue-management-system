// Updated SessionManager.java (place in View package)
package View;

import javax.swing.*;
import java.awt.Window;
import session.UserSession;

/**
 * SessionManager utility class for session validation
 * Updated to work with existing UserSession
 * @author habiy
 */
public class SessionManager {
    
    /**
     * Check if user is authenticated and authorized for manager functions
     * @return true if user is authenticated and authorized, false otherwise
     */
    public static boolean validateManagerAccess() {
        UserSession session = UserSession.getInstance();
        
        if (!session.isSessionValid()) {
            showUnauthorizedMessage("Session expired or invalid. Please login again.");
            redirectToLogin();
            return false;
        }
        
        if (!session.isManager()) {
            showUnauthorizedMessage("Access denied. Manager privileges required.");
            return false;
        }
        
        // Refresh session on successful access
        session.refreshSession();
        return true;
    }
    
    /**
     * Check if user is authenticated for staff functions
     * @return true if user is authenticated, false otherwise
     */
    public static boolean validateStaffAccess() {
        UserSession session = UserSession.getInstance();
        
        if (!session.isSessionValid()) {
            showUnauthorizedMessage("Session expired or invalid. Please login again.");
            redirectToLogin();
            return false;
        }
        
        // Refresh session on successful access
        session.refreshSession();
        return true;
    }
    
    /**
     * Check if user is authenticated for ticket seller functions
     * @return true if user is authenticated and is ticket seller, false otherwise
     */
    public static boolean validateTicketSellerAccess() {
        UserSession session = UserSession.getInstance();
        
        if (!session.isSessionValid()) {
            showUnauthorizedMessage("Session expired or invalid. Please login again.");
            redirectToLogin();
            return false;
        }
        
        if (!session.isTicketSeller()) {
            showUnauthorizedMessage("Access denied. Ticket seller privileges required.");
            return false;
        }
        
        // Refresh session on successful access
        session.refreshSession();
        return true;
    }
    
    /**
     * Show unauthorized access message
     * @param message The message to display
     */
    private static void showUnauthorizedMessage(String message) {
        JOptionPane.showMessageDialog(
            null,
            "🚫 " + message,
            "Access Denied",
            JOptionPane.WARNING_MESSAGE
        );
    }
    
    /**
     * Redirect to login screen
     */
    public static void redirectToLogin() {
        // Close all existing windows
        for (Window window : Window.getWindows()) {
            if (window instanceof JFrame) {
                window.dispose();
            }
        }
        
        // Open login screen
        SwingUtilities.invokeLater(() -> {
            try {
                new Login().setVisible(true);
            } catch (Exception e) {
                System.err.println("Error opening login screen: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
    
    /**
     * Perform secure logout
     */
    public static void performLogout() {
        UserSession session = UserSession.getInstance();
        
        if (session.isLoggedIn()) {
            int choice = JOptionPane.showConfirmDialog(
                null,
                "🚪 Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (choice == JOptionPane.YES_OPTION) {
                session.logout();
                
                // Show logout success message
                JOptionPane.showMessageDialog(
                    null,
                    "✅ You have been successfully logged out.",
                    "Logout Successful",
                    JOptionPane.INFORMATION_MESSAGE
                );
                
                redirectToLogin();
            }
        } else {
            redirectToLogin();
        }
    }
    
    /**
     * Get current user display name for UI
     * @return formatted display name
     */
    public static String getCurrentUserDisplay() {
        UserSession session = UserSession.getInstance();
        if (session.isLoggedIn()) {
            return session.getUsername() + " (" + session.getUserRole() + ")";
        }
        return "Guest";
    }
    
    /**
     * Check and warn about session expiry
     */
    public static void checkSessionExpiry() {
        UserSession session = UserSession.getInstance();
        
        if (session.isSessionExpiringSoon()) {
            int choice = JOptionPane.showConfirmDialog(
                null,
                "⚠️ Your session will expire soon.\nDo you want to extend your session?",
                "Session Expiry Warning",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (choice == JOptionPane.YES_OPTION) {
                session.refreshSession();
                JOptionPane.showMessageDialog(
                    null,
                    "✅ Session extended successfully!",
                    "Session Extended",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }
}