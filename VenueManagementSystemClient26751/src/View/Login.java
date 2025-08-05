/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import model.Staff;
import service.StaffService;
import session.UserSession;

/**
 *
 * @author habiy
 */
public class Login extends javax.swing.JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeCheckbox;
    private JButton signInButton;
    private JLabel forgotPasswordLink;
    private JLabel createAccountLink;
    
    /**
     * Creates new form Login with enhanced session management
     */
    public Login() {
        // Clear any existing session when creating new login
        UserSession.getInstance().logout();
        
        initializeUI();
        setupEventHandlers();
    }
    
    /**
     * Initialize the UI components
     */
    private void initializeUI() {
        setTitle("Login in venue management system");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Changed for proper session handling
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Add window closing event handler
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleWindowClosing();
            }
        });
        
        // Main panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        setContentPane(mainPanel);
        
        // Left panel with gradient background and decorative elements
        JPanel leftPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                
                // Enable antialiasing
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create gradient background
                int w = getWidth();
                int h = getHeight();
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(111, 66, 193), // Dark purple
                    w, h, new Color(159, 121, 238)  // Light purple
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, w, h);
                
                // Draw decorative contour lines
                g2d.setColor(new Color(255, 255, 255, 40));
                g2d.setStroke(new BasicStroke(2f));
                
                // First wave
                Path2D path1 = new Path2D.Double();
                path1.moveTo(0, h * 0.7);
                path1.curveTo(w * 0.3, h * 0.5, w * 0.6, h * 0.8, w, h * 0.6);
                g2d.draw(path1);
                
                // Second wave
                Path2D path2 = new Path2D.Double();
                path2.moveTo(0, h * 0.8);
                path2.curveTo(w * 0.4, h * 0.6, w * 0.7, h * 0.9, w, h * 0.7);
                g2d.draw(path2);
                
                // Draw small decorative elements
                g2d.setColor(new Color(255, 255, 255, 60));
                g2d.drawOval(w/10, h/3, 10, 10);
                g2d.drawLine(w/5, h/6, w/5+10, h/6);
                g2d.drawLine(w/5, h/6, w/5, h/6+10);
                
                g2d.drawOval(w*3/4, h/6, 15, 15);
                
                // Draw dots pattern in top right
                for (int i = 0; i < 5; i++) {
                    for (int j = 0; j < 3; j++) {
                        g2d.fillOval(w - 100 + i*15, 50 + j*15, 3, 3);
                    }
                }
                
                g2d.dispose();
            }
        };
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(40, 30, 40, 30));
        
        // Welcome text for left panel
        JLabel welcomeLabel = new JLabel("Welcome back!");
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("<html>You can sign in to access with your<br/>existing account.</html>");
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        leftPanel.add(welcomeLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(subtitleLabel);
        
        // Right panel with login form
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(60, 40, 40, 40));
        
        // Sign in header
        JLabel signInLabel = new JLabel("Sign In");
        signInLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        signInLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Username field
        JLabel usernameLabel = new JLabel("Username or email");
        usernameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        usernameLabel.setForeground(new Color(100, 100, 100));
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        usernameField = new JTextField();
        usernameField.setMaximumSize(new Dimension(300, 35));
        usernameField.setPreferredSize(new Dimension(300, 35));
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Password field
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        passwordLabel.setForeground(new Color(100, 100, 100));
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        passwordField = new JPasswordField();
        passwordField.setMaximumSize(new Dimension(300, 35));
        passwordField.setPreferredSize(new Dimension(300, 35));
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Remember me and forgot password row
        JPanel optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.X_AXIS));
        optionsPanel.setMaximumSize(new Dimension(300, 30));
        optionsPanel.setBackground(Color.WHITE);
        optionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        rememberMeCheckbox = new JCheckBox("Remember me");
        rememberMeCheckbox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        rememberMeCheckbox.setForeground(new Color(100, 100, 100));
        rememberMeCheckbox.setBackground(Color.WHITE);
        
        forgotPasswordLink = new JLabel("Forgot password?");
        forgotPasswordLink.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        forgotPasswordLink.setForeground(new Color(111, 66, 193));
        forgotPasswordLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        optionsPanel.add(rememberMeCheckbox);
        optionsPanel.add(Box.createHorizontalGlue());
        optionsPanel.add(forgotPasswordLink);
        
        // Sign in button
        signInButton = new JButton("Sign In");
        signInButton.setMaximumSize(new Dimension(300, 40));
        signInButton.setPreferredSize(new Dimension(300, 40));
        signInButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        signInButton.setForeground(Color.WHITE);
        signInButton.setBackground(new Color(111, 66, 193));
        signInButton.setBorder(new EmptyBorder(0, 0, 0, 0));
        signInButton.setFocusPainted(false);
        signInButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signInButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // New here? Create account link
        JPanel createAccountPanel = new JPanel();
        createAccountPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        createAccountPanel.setBackground(Color.WHITE);
        createAccountPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        createAccountPanel.setMaximumSize(new Dimension(300, 30));
        
        JLabel newHereLabel = new JLabel("New here? ");
        newHereLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        newHereLabel.setForeground(new Color(100, 100, 100));
        
        createAccountLink = new JLabel("Create an Account");
        createAccountLink.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        createAccountLink.setForeground(new Color(111, 66, 193));
        createAccountLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        createAccountPanel.add(newHereLabel);
        createAccountPanel.add(createAccountLink);
        
        // Add components to right panel
        rightPanel.add(signInLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        rightPanel.add(usernameLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        rightPanel.add(usernameField);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        rightPanel.add(passwordLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        rightPanel.add(passwordField);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        rightPanel.add(optionsPanel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        rightPanel.add(signInButton);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        rightPanel.add(createAccountPanel);
        
        // Add panels to main panel
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);
        
        // Set equal sizes for left and right panels
        leftPanel.setPreferredSize(new Dimension(getWidth() / 2, getHeight()));
    }
    
    /**
     * Setup event handlers
     */
    private void setupEventHandlers() {
        // Enhanced login button action
        signInButton.addActionListener(e -> performLogin());
        
        // Add Enter key support for password field
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        });
        
        // Add Enter key support for username field
        usernameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    passwordField.requestFocus();
                }
            }
        });
        
        // Add action listeners to links
        forgotPasswordLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(
                    Login.this,
                    "🔐 Forgot password functionality would be implemented here.\nPlease contact your administrator.",
                    "Forgot Password",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
        
        createAccountLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(
                    Login.this,
                    "👤 Create account functionality would be implemented here.\nPlease contact your administrator.",
                    "Create Account",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
    }
    
    /**
     * Enhanced login method with session management
     */
    private void performLogin() {
        String email = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        
        // Basic validation
        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "⚠️ Please enter both email and password",
                "Login Error",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        try {
            // Show loading cursor
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            signInButton.setEnabled(false);
            signInButton.setText("Signing in...");
            
            // Connect to the RMI registry
            Registry registry = LocateRegistry.getRegistry("127.0.0.1", 5000);
            StaffService staffService = (StaffService) registry.lookup("staff");
            
            // Attempt to authenticate the user
            Staff authenticatedStaff = staffService.authenticateStaff(email, password);
            
            // Reset cursor and button
            setCursor(Cursor.getDefaultCursor());
            signInButton.setEnabled(true);
            signInButton.setText("Sign In");
            
            if (authenticatedStaff != null) {
                // Send OTP
                boolean otpSent = staffService.sendOTP(email);
                if (!otpSent) {
                    handleLoginError("❌ Failed to send OTP. Try again.", "OTP Error");
                    return;
                }

                // Prompt user for OTP
                String enteredOtp = JOptionPane.showInputDialog(this, 
                    "📲 Enter the OTP sent to your email:", 
                    "Two-Factor Authentication", 
                    JOptionPane.PLAIN_MESSAGE);

                if (enteredOtp == null || enteredOtp.trim().isEmpty()) {
                    handleLoginError("⚠️ OTP entry cancelled.", "OTP Cancelled");
                    return;
                }

                boolean otpVerified = staffService.verifyOTP(email, enteredOtp.trim());

                if (!otpVerified) {
                    handleLoginError("❌ Incorrect OTP. Please try logging in again.", "OTP Verification Failed");
                    return;
                }

                // Successful login
                UserSession.getInstance().setUser(authenticatedStaff);

                JOptionPane.showMessageDialog(this,
                    "✅ Login successful!\nWelcome " + authenticatedStaff.getEmail(),
                    "Login Success",
                    JOptionPane.INFORMATION_MESSAGE);

                dispose();
                SwingUtilities.invokeLater(() -> {
                    if (UserSession.getInstance().isTicketSeller()) {
                        new SalerDashboad().setVisible(true);
                    } else if (UserSession.getInstance().isManager() || UserSession.getInstance().isAdmin()) {
                        new ManagerDashboard().setVisible(true);
                    } else {
                        UserSession.getInstance().logout();
                        JOptionPane.showMessageDialog(null,
                            "❌ Your account role is not recognized.\nPlease contact an administrator.",
                            "Role Error",
                            JOptionPane.ERROR_MESSAGE);
                        new Login().setVisible(true);
                    }
                });


                
            } else {
                // Authentication failed
                JOptionPane.showMessageDialog(
                    this,
                    "❌ Invalid email or password.\nPlease try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
                
                // Clear password field and focus
                passwordField.setText("");
                passwordField.requestFocus();
            }
            
        } catch (RemoteException rex) {
            handleLoginError("🌐 Error connecting to the server: " + rex.getMessage(), 
                           "Connection Error");
            rex.printStackTrace();
        } catch (NotBoundException nbex) {
            handleLoginError("🔧 Staff service not available.\nPlease ensure the server is running.", 
                           "Service Error");
            nbex.printStackTrace();
        } catch (Exception ex) {
            handleLoginError("💥 An unexpected error occurred: " + ex.getMessage(), 
                           "Login Error");
            ex.printStackTrace();
        }
    }
    
    /**
     * Handle login errors with proper UI reset
     */
    private void handleLoginError(String message, String title) {
        setCursor(Cursor.getDefaultCursor());
        signInButton.setEnabled(true);
        signInButton.setText("Sign In");
        
        JOptionPane.showMessageDialog(
            this,
            message,
            title,
            JOptionPane.ERROR_MESSAGE
        );
        
        // Clear password field
        passwordField.setText("");
        usernameField.requestFocus();
    }
    
    /**
     * Handle window closing event
     */
    private void handleWindowClosing() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "🚪 Are you sure you want to exit the application?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            // Clear session and exit
            UserSession.getInstance().logout();
            System.exit(0);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the look and feel */
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Clear any existing session before showing login
                UserSession.getInstance().logout();
                new Login().setVisible(true);
            }
        });
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 468, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
