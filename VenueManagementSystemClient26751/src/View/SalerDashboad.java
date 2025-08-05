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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import session.UserSession;

/**
 *
 * @author habiy
 */
public class SalerDashboad extends javax.swing.JFrame {

    /**
     * Creates new form SalerDashboad
     */
     // Colors from existing UI
    private final Color PURPLE_DARK = new Color(111, 66, 193);
    private final Color PURPLE_LIGHT = new Color(159, 121, 238);
    private final Color BLUE_BRIGHT = new Color(0, 204, 255);
    private final Color TEXT_LIGHT = new Color(255, 255, 255, 200);
    private final Color TEXT_DARK = new Color(80, 80, 80);
    private final Color CARD_BG = new Color(255, 255, 255);
    
    // UI Components
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private JLabel welcomeLabel;
    private JLabel dateTimeLabel;
    private Timer dateTimeTimer;
    private Timer animationTimer;
    private JPanel ticketStatsPanel;
    private int animationProgress = 0;
    
    // Dashboard stats
    private int totalTickets = 185;
    private int ticketsSoldToday = 12;
    private int revenue = 4750;
    private JLabel[] statValueLabels;
    
    /**
     * Constructor
     */
    public SalerDashboad() {
        // Check user session - comment out this section until UserSession is implemented
        /*
        if (!UserSession.getInstance().isLoggedIn() || 
            !UserSession.getInstance().isTicketSeller()) {
            JOptionPane.showMessageDialog(
                this,
                "You must be logged in as a Ticket Saler to access this dashboard.",
                "Access Denied",
                JOptionPane.ERROR_MESSAGE
            );
            dispose();
            SwingUtilities.invokeLater(() -> {
                new Login().setVisible(true);
            });
            return;
        }
        */
        
        setTitle("Venue Management System - Ticket Saler Dashboard");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create main layout
        setLayout(new BorderLayout());
        
        // Create and add sidebar
        createSidebar();
        add(sidebarPanel, BorderLayout.WEST);
        
        // Create and add content area
        createContentArea();
        add(contentPanel, BorderLayout.CENTER);
        
        // Setup timers
        setupDateTimeDisplay();
        startAnimations();
    }
    
    /**
     * Sets up the dynamic date/time display
     */
    private void setupDateTimeDisplay() {
        updateDateTime(); // Set initial text
        
        // Create a timer to update the date/time every second
        dateTimeTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDateTime();
            }
        });
        dateTimeTimer.start();
    }
    
    /**
     * Updates the date/time text
     */
    private void updateDateTime() {
        if (dateTimeLabel != null) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMMM d, yyyy HH:mm:ss");
            String formattedDate = dateFormat.format(new Date());
            dateTimeLabel.setText(formattedDate);
        }
    }
    
    /**
     * Starts animations for the dashboard
     */
    private void startAnimations() {
        // Stats counter animation
        animationTimer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                animationProgress += 4;
                if (animationProgress <= 100) {
                    // Update stat values based on animation progress
                    int tickets = (int)(totalTickets * (animationProgress / 100.0));
                    int todayTickets = (int)(ticketsSoldToday * (animationProgress / 100.0));
                    int rev = (int)(revenue * (animationProgress / 100.0));
                    
                    // Update labels
                    if (statValueLabels != null && statValueLabels.length >= 3) {
                        statValueLabels[0].setText(String.valueOf(tickets));
                        statValueLabels[1].setText(String.valueOf(todayTickets));
                        statValueLabels[2].setText("RWF" + rev);
                    }
                } else {
                    // Final values
                    if (statValueLabels != null && statValueLabels.length >= 3) {
                        statValueLabels[0].setText(String.valueOf(totalTickets));
                        statValueLabels[1].setText(String.valueOf(ticketsSoldToday));
                        statValueLabels[2].setText("RWF " + revenue);
                    }
                    animationTimer.stop();
                }
            }
        });
        animationTimer.start();
    }
    
    /**
     * Clean up resources when window is closed
     */
    @Override
    public void dispose() {
        if (dateTimeTimer != null && dateTimeTimer.isRunning()) {
            dateTimeTimer.stop();
        }
        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
        }
        super.dispose();
    }
    
    /**
     * Creates the sidebar panel with navigation options
     */
    private void createSidebar() {
        sidebarPanel = new JPanel() {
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
                    0, 0, PURPLE_LIGHT, 
                    w, h, new Color(0, 180, 220)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, w, h);
                
                // Draw decorative elements
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.setStroke(new BasicStroke(2f));
                
                // Draw waves
                Path2D path = new Path2D.Double();
                path.moveTo(0, h * 0.85);
                path.curveTo(w * 0.3, h * 0.7, w * 0.6, h * 0.9, w, h * 0.8);
                g2d.draw(path);
                
                // Add some floating particles
                g2d.setColor(new Color(255, 255, 255, 40));
                Random rand = new Random(12345); // Fixed seed for consistent pattern
                for (int i = 0; i < 15; i++) {
                    int x = rand.nextInt(w);
                    int y = rand.nextInt(h);
                    int size = rand.nextInt(5) + 2;
                    g2d.fillOval(x, y, size, size);
                }
                
                g2d.dispose();
            }
        };
        
        sidebarPanel.setPreferredSize(new Dimension(250, getHeight()));
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        
        // Logo
        JLabel logoLabel = new JLabel("BOOK ONLINE");
        logoLabel.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 24));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Venue Management System");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_LIGHT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // User info
        JPanel userInfoPanel = new JPanel();
        userInfoPanel.setLayout(new BoxLayout(userInfoPanel, BoxLayout.Y_AXIS));
        userInfoPanel.setOpaque(false);
        userInfoPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        
        // User avatar (circular)
        JPanel avatarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = Math.min(getWidth(), getHeight()) - 4;
                int x = (getWidth() - size) / 2;
                int y = (getHeight() - size) / 2;
                
                // Draw white circle background
                g2d.setColor(Color.WHITE);
                g2d.fillOval(x, y, size, size);
                
                // Draw user icon
                g2d.setColor(new Color(200, 200, 200));
                int headSize = size / 3;
                g2d.fillOval(x + size/2 - headSize/2, y + size/4, headSize, headSize);
                
                // Draw body
                g2d.fillOval(x + size/4, y + size/2, size/2, size/3);
                
                g2d.dispose();
            }
            
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(80, 80);
            }
        };
        avatarPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // User name
        String userName = "Sample User"; // Default name until UserSession is implemented
        /*
        if (UserSession.getInstance().isLoggedIn()) {
            userName = UserSession.getInstance().getUser().getName();
        }
        */
        
        JLabel userNameLabel = new JLabel(userName);
        userNameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        userNameLabel.setForeground(Color.WHITE);
        userNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Role label
        JLabel roleLabel = new JLabel("Ticket Saler");
        roleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        roleLabel.setForeground(new Color(255, 255, 255, 180));
        roleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        userInfoPanel.add(avatarPanel);
        userInfoPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        userInfoPanel.add(userNameLabel);
        userInfoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        userInfoPanel.add(roleLabel);
        
        // Add spacing
        sidebarPanel.add(logoLabel);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        sidebarPanel.add(subtitleLabel);
        sidebarPanel.add(userInfoPanel);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Navigation menu items
        String[] menuItems = {"HOME", "MANAGE TICKET", "LOGOUT"};
        
        for (String item : menuItems) {
            JPanel menuItemPanel = createMenuItem(item);
            sidebarPanel.add(menuItemPanel);
            sidebarPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        }
    }
    
    /**
     * Creates an individual menu item for the sidebar
     * @param text The menu item text
     * @return A styled JPanel containing the menu item
     */
    private JPanel createMenuItem(String text) {
        final JPanel menuItemPanel = new JPanel(new BorderLayout());
        menuItemPanel.setMaximumSize(new Dimension(220, 40));
        menuItemPanel.setOpaque(false);
        
        JLabel menuLabel = new JLabel(text);
        menuLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menuLabel.setForeground(Color.WHITE);
        menuLabel.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 10));
        
        menuItemPanel.add(menuLabel, BorderLayout.CENTER);
        
        // Add hover effect with just background change
        menuItemPanel.addMouseListener(new MouseAdapter() {
            @Override
                public void mouseEntered(MouseEvent e) {
                    SwingUtilities.invokeLater(() -> {
                        // Get the label from the panel
                        JLabel label = (JLabel) menuItemPanel.getComponent(0);
                        // Change the text color to a brighter white
                        label.setForeground(Color.BLUE);
                        menuItemPanel.repaint();
                    });
                    setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    SwingUtilities.invokeLater(() -> {
                        // Get the label from the panel
                        JLabel label = (JLabel) menuItemPanel.getComponent(0);
                        // Change the text color back to the semi-transparent white
                        label.setForeground(TEXT_LIGHT);
                        menuItemPanel.repaint();
                    });
                    setCursor(Cursor.getDefaultCursor());
                }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                // Handle menu item click
                if ("HOME".equals(text)) {
                    // Already on Home page
                    System.out.println("Already on Ticket Saler Dashboard");
                } else if ("MANAGE TICKET".equals(text)) {
                    System.out.println("Navigating to Ticket Management");
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new ManagerDashboadTicket().setVisible(true);
                    });
                } else if ("LOGOUT".equals(text)) {
                    // Logout functionality
                    System.out.println("Logging out");
                    // Temporarily commented out until UserSession is implemented
                    // UserSession.getInstance().logout();
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new Login().setVisible(true);
                    });
                }
            }
        });
        
        return menuItemPanel;
    }
    
    /**
     * Creates the main content area of the dashboard
     */
    private void createContentArea() {
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(245, 247, 250)); // Light gray background
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        // Header section
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        // Dashboard title
        JLabel dashboardTitle = new JLabel("Ticket Saler Dashboard");
        dashboardTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        dashboardTitle.setForeground(PURPLE_DARK);
        
        // Welcome message
        String userName = "Sample User"; // Default name until UserSession is implemented
        /*
        if (UserSession.getInstance().isLoggedIn()) {
            userName = UserSession.getInstance().getUser().getName();
        }
        */
        
        welcomeLabel = new JLabel("Welcome, " + userName + "! Here's your activity summary.");
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeLabel.setForeground(new Color(150, 150, 150));
        
        // Date and time
        dateTimeLabel = new JLabel();
        dateTimeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateTimeLabel.setForeground(new Color(120, 120, 120));
        dateTimeLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        // Put title and welcome in a panel
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        dashboardTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        titlePanel.add(dashboardTitle);
        titlePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        titlePanel.add(welcomeLabel);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        headerPanel.add(dateTimeLabel, BorderLayout.EAST);
        
        // Stats cards section
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        statsPanel.setOpaque(false);
        
        // Create stat cards
        statValueLabels = new JLabel[3];
        String[] cardTitles = {"Total Tickets Sold", "Today's Sales", "Total Revenue"};
        String[] cardValues = {"0", "0", "$0"};
        Color[] cardColors = {
            PURPLE_DARK,      // Purple
            BLUE_BRIGHT,      // Cyan
            new Color(46, 204, 113)  // Green
        };
        
        for (int i = 0; i < 3; i++) {
            JPanel card = createStatCard(cardTitles[i], cardValues[i], cardColors[i]);
            // Store reference to the value label (it's the third component in the card)
            statValueLabels[i] = (JLabel) card.getComponent(2);
            statsPanel.add(card);
        }
        
        // Ticket visualizations section
        JPanel mainContent = new JPanel(new BorderLayout(0, 20));
        mainContent.setOpaque(false);
        
        // Ticket illustration panel
        JPanel ticketPanel = new JPanel(new BorderLayout());
        ticketPanel.setBackground(Color.WHITE);
        ticketPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(20, 0, 0, 0),
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true)
        ));
        
        // Panel header
        JPanel ticketHeaderPanel = new JPanel(new BorderLayout());
        ticketHeaderPanel.setBackground(new Color(246, 246, 246));
        ticketHeaderPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel ticketTitle = new JLabel("Quick Ticket Management");
        ticketTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        ticketTitle.setForeground(TEXT_DARK);
        
        JButton viewAllButton = new JButton("Manage Tickets");
        viewAllButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        viewAllButton.setForeground(PURPLE_DARK);
        viewAllButton.setBackground(null);
        viewAllButton.setBorderPainted(false);
        viewAllButton.setFocusPainted(false);
        viewAllButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                SwingUtilities.invokeLater(() -> {
                    new ManagerDashboadTicket().setVisible(true);
                });
            }
        });
        
        ticketHeaderPanel.add(ticketTitle, BorderLayout.WEST);
        ticketHeaderPanel.add(viewAllButton, BorderLayout.EAST);
        
        // Ticket content - use a modern ticket illustration
        JPanel ticketContentPanel = new JPanel(new BorderLayout());
        ticketContentPanel.setBackground(Color.WHITE);
        ticketContentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Create fancy ticket illustration
        JPanel ticketIllustration = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth();
                int h = getHeight();
                
                // Draw ticket shape with shadow
                g2d.setColor(new Color(0, 0, 0, 20));
                RoundRectangle2D shadowShape = new RoundRectangle2D.Double(15, 15, w - 100, h - 30, 20, 20);
                g2d.fill(shadowShape);
                
                // Main ticket body
                GradientPaint ticketGradient = new GradientPaint(
                    0, 0, new Color(PURPLE_LIGHT.getRed(), PURPLE_LIGHT.getGreen(), PURPLE_LIGHT.getBlue(), 200),
                    w, h, new Color(BLUE_BRIGHT.getRed(), BLUE_BRIGHT.getGreen(), BLUE_BRIGHT.getBlue(), 200)
                );
                g2d.setPaint(ticketGradient);
                
                RoundRectangle2D ticketShape = new RoundRectangle2D.Double(10, 10, w - 100, h - 30, 20, 20);
                g2d.fill(ticketShape);
                
                // Draw perforated line
                g2d.setColor(Color.WHITE);
                g2d.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0f, new float[]{8.0f, 4.0f}, 0.0f));
                g2d.drawLine(w - 120, 10, w - 120, h - 20);
                
                // Draw circular punch holes
                g2d.setColor(contentPanel.getBackground());
                int holeY = 30;
                while (holeY < h - 30) {
                    g2d.fillOval(w - 125, holeY, 10, 10);
                    holeY += 30;
                }
                
                // Draw "TICKET" text
                g2d.setFont(new Font("Arial", Font.BOLD, 36));
                g2d.setColor(new Color(255, 255, 255, 180));
                FontMetrics fm = g2d.getFontMetrics();
                String ticketText = "TICKET";
                int textWidth = fm.stringWidth(ticketText);
                g2d.drawString(ticketText, (w - 120) / 2 - textWidth / 2, h / 2);
                
                // Draw some decoration circles
                g2d.setColor(new Color(255, 255, 255, 50));
                g2d.fillOval(40, 40, 30, 30);
                g2d.fillOval(w - 170, h - 70, 20, 20);
                
                // Stub section
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 14));
                g2d.drawString("ADMIT", w - 100, 50);
                g2d.drawString("ONE", w - 90, 70);
                
                g2d.dispose();
            }
            
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(600, 250);
            }
        };
        ticketIllustration.setBackground(Color.WHITE);
        
        ticketContentPanel.add(ticketIllustration, BorderLayout.CENTER);
        
        ticketPanel.add(ticketHeaderPanel, BorderLayout.NORTH);
        ticketPanel.add(ticketContentPanel, BorderLayout.CENTER);
        
        // Assemble all panels
        mainContent.add(statsPanel, BorderLayout.NORTH);
        mainContent.add(ticketPanel, BorderLayout.CENTER);
        
        // Add all sections to content panel
        contentPanel.add(headerPanel, BorderLayout.NORTH);
        contentPanel.add(mainContent, BorderLayout.CENTER);
    }
    
    /**
     * Creates a stat card with animation for the dashboard
     * @param title The card title
     * @param value The initial value
     * @param color The card accent color
     * @return A styled JPanel containing the stat card
     */
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw rounded rectangle background
                g2d.setColor(Color.WHITE);
                RoundRectangle2D roundedRectangle = new RoundRectangle2D.Float(
                    0, 0, getWidth(), getHeight(), 15, 15);
                g2d.fill(roundedRectangle);
                
                // Draw top colored strip
                g2d.setColor(color);
                g2d.fillRect(0, 0, getWidth(), 5);
                
                g2d.dispose();
            }
        };
        
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        card.setOpaque(false);
        
        // Create shadow border effect
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(5, 5, 5, 5),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 20), 1, true),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            )
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(new Color(120, 120, 120));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(TEXT_DARK);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        card.add(titleLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(valueLabel);
        
        // Add hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createEmptyBorder(5, 5, 5, 5),
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(color, 1, true),
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                    )
                )
                );
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createEmptyBorder(5, 5, 5, 5),
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(0, 0, 0, 20), 1, true),
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                    )
                ));
            }
        });
        
        return card;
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
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    // Set look and feel to system default
    try {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
        e.printStackTrace();
    }

    // Run the application
    SwingUtilities.invokeLater(new Runnable() {
        @Override
        public void run() {
            try {
                // Check user session
                UserSession session = UserSession.getInstance();
                if (!session.isSessionValid() || !session.isAdmin()) {
                    // Not logged in or not a saler
                    System.out.println("No valid session found or insufficient privileges. Redirecting to login.");

                    JOptionPane.showMessageDialog(null,
                        "🚫 Please login with saler credentials to access this dashboard.",
                        "Access Denied",
                        JOptionPane.WARNING_MESSAGE);

                    new Login().setVisible(true);
                    return;
                }

                // Valid session, open Saler dashboard
                new SalerDashboad().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "💥 Failed to start Saler Dashboard:\n" + e.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
