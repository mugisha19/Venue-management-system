// Create this file: src/session/UserSession.java
package session;

import model.Staff;

public class UserSession {
    private static UserSession instance;
    private Staff loggedInUser;
    private long loginTime;
    private long lastActivityTime;
    
    private UserSession() {
        // Private constructor to enforce singleton pattern
        this.loggedInUser = null;
        this.loginTime = 0;
        this.lastActivityTime = 0;
    }
    
    public static UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }
    
    /**
     * Enhanced login method with session management
     */
    public void setUser(Staff user) {
        this.loggedInUser = user;
        this.loginTime = System.currentTimeMillis();
        this.lastActivityTime = System.currentTimeMillis();
        System.out.println("User logged in: " + user.getEmail() + " (" + user.getRole() + ")");
    }
    
    /**
     * Alternative login method for compatibility
     */
    public void login(String username, String userRole) {
        // Create a temporary Staff object for compatibility
        Staff tempStaff = new Staff();
        tempStaff.setEmail(username);
        tempStaff.setRole(userRole);
        setUser(tempStaff);
    }
    
    public Staff getUser() {
        return loggedInUser;
    }
    
    public boolean isLoggedIn() {
        return loggedInUser != null && isSessionValid();
    }
    
    public boolean isManager() {
        return isLoggedIn() && 
               (loggedInUser.getRole().equals("Manager") || 
                loggedInUser.getRole().equals("Administrator"));
    }
    
    public boolean isAdmin() {
        return isLoggedIn() && loggedInUser.getRole().equals("Administrator");
    }
    
    public boolean isTicketSeller() {
        return isLoggedIn() && loggedInUser.getRole().equals("Ticket saler");
    }
    
    /**
     * Check if user has specific role
     */
    public boolean hasRole(String role) {
        return isLoggedIn() && loggedInUser.getRole() != null && 
               loggedInUser.getRole().equalsIgnoreCase(role);
    }
    
    /**
     * Get current username for display
     */
    public String getUsername() {
        return isLoggedIn() ? loggedInUser.getEmail() : "Guest";
    }
    
    /**
     * Get current user role
     */
    public String getUserRole() {
        return isLoggedIn() ? loggedInUser.getRole() : "None";
    }
    
    /**
     * Get login time
     */
    public long getLoginTime() {
        return loginTime;
    }
    
    /**
     * Check session validity with timeout
     */
    public boolean isSessionValid() {
        if (loggedInUser == null) {
            return false;
        }
        
        // Session timeout: 8 hours (configurable)
        long sessionTimeout = 8 * 60 * 60 * 1000; // 8 hours in milliseconds
        long currentTime = System.currentTimeMillis();
        
        // Check if session has expired
        if (currentTime - lastActivityTime > sessionTimeout) {
            System.out.println("Session expired for user: " + loggedInUser.getEmail());
            logout(); // Auto logout on timeout
            return false;
        }
        
        return true;
    }
    
    /**
     * Refresh session activity time
     */
    public void refreshSession() {
        if (loggedInUser != null) {
            this.lastActivityTime = System.currentTimeMillis();
        }
    }
    
    /**
     * Enhanced logout with cleanup
     */
    public void logout() {
        if (loggedInUser != null) {
            System.out.println("User logged out: " + loggedInUser.getEmail());
        }
        this.loggedInUser = null;
        this.loginTime = 0;
        this.lastActivityTime = 0;
    }
    
    /**
     * Get session duration in minutes
     */
    public long getSessionDurationMinutes() {
        if (!isLoggedIn()) {
            return 0;
        }
        return (System.currentTimeMillis() - loginTime) / (1000 * 60);
    }
    
    /**
     * Check if session will expire soon (within 30 minutes)
     */
    public boolean isSessionExpiringSoon() {
        if (!isLoggedIn()) {
            return false;
        }
        
        long sessionTimeout = 8 * 60 * 60 * 1000; // 8 hours
        long warningTime = 30 * 60 * 1000; // 30 minutes warning
        long currentTime = System.currentTimeMillis();
        long timeLeft = sessionTimeout - (currentTime - lastActivityTime);
        
        return timeLeft <= warningTime && timeLeft > 0;
    }
}