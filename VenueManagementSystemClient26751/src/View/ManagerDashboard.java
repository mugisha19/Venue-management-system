/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.text.JTextComponent;
import javax.swing.border.AbstractBorder;
import session.UserSession;


/**
 *
 * @author habiy
 */
public class ManagerDashboard extends javax.swing.JFrame {
    private Timer dateTimeTimer;
    
    // Enhanced Modern Color Palette (matching ManagerDashboardVenue)
    private final Color PRIMARY_DARK = new Color(15, 23, 42);
    private final Color PRIMARY_BLUE = new Color(59, 130, 246);
    private final Color PRIMARY_PURPLE = new Color(139, 92, 246);
    private final Color ACCENT_GREEN = new Color(34, 197, 94);
    private final Color ACCENT_RED = new Color(239, 68, 68);
    private final Color ACCENT_ORANGE = new Color(251, 146, 60);
    private final Color ACCENT_PINK = new Color(236, 72, 153);
    private final Color BACKGROUND_LIGHT = new Color(248, 250, 252);
    private final Color SURFACE_WHITE = new Color(255, 255, 255);
    private final Color TEXT_PRIMARY = new Color(30, 41, 59);
    private final Color TEXT_SECONDARY = new Color(100, 116, 139);
    private final Color BORDER_LIGHT = new Color(226, 232, 240);
    private final Color HOVER_BACKGROUND = new Color(241, 245, 249);
    
    // Glassmorphism colors
    private final Color GLASS_WHITE = new Color(255, 255, 255, 180);
    private final Color GLASS_DARK = new Color(0, 0, 0, 20);
    private final Color SHADOW_LIGHT = new Color(0, 0, 0, 10);
    
    // Original colors (keeping for compatibility)
    private final Color PURPLE_DARK = new Color(111, 66, 193);
    private final Color PURPLE_LIGHT = new Color(159, 121, 238);
    private final Color BLUE_BRIGHT = new Color(0, 204, 255);
    private final Color TEXT_LIGHT = new Color(255, 255, 255, 200);
    private final Color TEXT_DARK = new Color(80, 80, 80);
    private final Color CARD_BG = new Color(255, 255, 255);
    
    // Dashboard stats (keeping original)
    private int totalVenues = 12;
    private int activeStaff = 24;
    private int bookingsToday = 8;
    private int totalRevenue = 25600;
    
    // Animation timers
    private Timer statsAnimTimer;
    private Timer fadeInTimer;
    private Timer hoverTimer;
    private int animProgress = 0;
    private int fadeProgress = 0;
    private int animationFrame = 0;
    
    // UI Components
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private JPanel[] statCards;
    private JLabel welcomeLabel;
    private JLabel dateTimeLabel;
    private JLabel[] statValueLabels;

    /**
     * Enhanced Glassmorphism Border
     */
    private class GlassmorphismBorder extends AbstractBorder {
        private final int radius;
        private final Color shadowColor;
        private final boolean isElevated;
        
        public GlassmorphismBorder(int radius, Color shadowColor, boolean isElevated) {
            this.radius = radius;
            this.shadowColor = shadowColor;
            this.isElevated = isElevated;
        }
        
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            if (isElevated) {
                // Drop shadow
                g2d.setColor(new Color(0, 0, 0, 15));
                g2d.fillRoundRect(x + 2, y + 4, width - 2, height - 4, radius, radius);
            }
            
            // Glass border effect
            g2d.setColor(new Color(255, 255, 255, 100));
            g2d.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            
            // Inner highlight
            g2d.setColor(new Color(255, 255, 255, 60));
            g2d.drawRoundRect(x + 1, y + 1, width - 3, height - 3, radius - 1, radius - 1);
            
            g2d.dispose();
        }
        
        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(radius/2 + 2, radius/2 + 2, radius/2 + 4, radius/2 + 2);
        }
    }
    
    /**
     * Enhanced Glassmorphism Panel with gradient backgrounds
     */
    private class GlassmorphismPanel extends JPanel {
        private final int radius;
        private final Color backgroundColor;
        private final boolean hasGradient;
        private final Color gradientEnd;
        
        public GlassmorphismPanel(int radius, Color backgroundColor) {
            this(radius, backgroundColor, false, null);
        }
        
        public GlassmorphismPanel(int radius, Color backgroundColor, boolean hasGradient, Color gradientEnd) {
            this.radius = radius;
            this.backgroundColor = backgroundColor;
            this.hasGradient = hasGradient;
            this.gradientEnd = gradientEnd;
            setOpaque(false);
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int width = getWidth();
            int height = getHeight();
            
            // Drop shadow
            g2d.setColor(new Color(0, 0, 0, 8));
            g2d.fillRoundRect(2, 4, width - 2, height - 4, radius, radius);
            
            // Main background
            if (hasGradient && gradientEnd != null) {
                GradientPaint gradient = new GradientPaint(0, 0, backgroundColor, width, height, gradientEnd);
                g2d.setPaint(gradient);
            } else {
                g2d.setColor(backgroundColor);
            }
            g2d.fillRoundRect(0, 0, width, height, radius, radius);
            
            // Glassmorphism overlay
            g2d.setColor(new Color(255, 255, 255, 40));
            g2d.fillRoundRect(0, 0, width, height/3, radius, radius);
            
            // Subtle border highlight
            g2d.setColor(new Color(255, 255, 255, 80));
            g2d.drawRoundRect(0, 0, width - 1, height - 1, radius, radius);
            
            g2d.dispose();
            super.paintComponent(g);
        }
    }
    
    /**
     * Constructor
     */
    public ManagerDashboard() {
        setTitle("🏢 Venue Management System - Manager Dashboard");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Enhanced look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Enhanced UI properties
            UIManager.put("ScrollBar.thumbArc", 8);
            UIManager.put("ScrollBar.thumbInsets", new Insets(2, 2, 2, 2));
            UIManager.put("ScrollBar.track", BACKGROUND_LIGHT);
            UIManager.put("ScrollBar.thumb", PRIMARY_BLUE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create main layout with enhanced background
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND_LIGHT);
        
        // Create and add enhanced sidebar
        createEnhancedSidebar();
        add(sidebarPanel, BorderLayout.WEST);
        
        // Create and add enhanced content area
        createEnhancedContentArea();
        add(contentPanel, BorderLayout.CENTER);
        
        // Start enhanced animations
        startEnhancedAnimations();
    }
    
    /**
     * Starts enhanced animations including background animation
     */
    private void startEnhancedAnimations() {
        // Background animation timer
        hoverTimer = new Timer(50, e -> {
            animationFrame = (animationFrame + 1) % 360;
            repaint();
        });
        hoverTimer.start();
        
        // Original fade-in animation for welcome text
        fadeInTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fadeProgress += 5;
                if (fadeProgress <= 100) {
                    float alpha = fadeProgress / 100.0f;
                    welcomeLabel.setForeground(new Color(100, 116, 139, (int)(alpha * 255)));
                    dateTimeLabel.setForeground(new Color(120, 120, 120, (int)(alpha * 255)));
                } else {
                    fadeInTimer.stop();
                }
            }
        });
        fadeInTimer.start();
        
        // Enhanced stats counter animation
        statsAnimTimer = new Timer(30, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                animProgress += 4;
                if (animProgress <= 100) {
                    // Update stat values based on animation progress
                    int venues = (int)(totalVenues * (animProgress / 100.0));
                    int staff = (int)(activeStaff * (animProgress / 100.0));
                    int bookings = (int)(bookingsToday * (animProgress / 100.0));
                    int revenue = (int)(totalRevenue * (animProgress / 100.0));
                    
                    // Update labels using the stored references
                    if (statValueLabels != null && statValueLabels.length >= 4) {
                        statValueLabels[0].setText(String.valueOf(venues));
                        statValueLabels[1].setText(String.valueOf(staff));
                        statValueLabels[2].setText(String.valueOf(bookings));
                        statValueLabels[3].setText("RWF " + revenue);
                    }
                } else {
                    // Final values
                    if (statValueLabels != null && statValueLabels.length >= 4) {
                        statValueLabels[0].setText(String.valueOf(totalVenues));
                        statValueLabels[1].setText(String.valueOf(activeStaff));
                        statValueLabels[2].setText(String.valueOf(bookingsToday));
                        statValueLabels[3].setText("RWF " + totalRevenue);
                    }
                    statsAnimTimer.stop();
                }
            }
        });
        statsAnimTimer.start();
    }
    
    private void updateDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, MMMM d, yyyy HH:mm:ss");
        String formattedDate = dateFormat.format(new Date());
        dateTimeLabel.setText(formattedDate);
    }

    /**
     * Creates enhanced sidebar with animated gradient background
     */
    private void createEnhancedSidebar() {
        sidebarPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int w = getWidth();
                int h = getHeight();
                
                // Animated gradient background
                float offset = (float)(Math.sin(animationFrame * 0.02) * 0.1 + 0.5);
                Color color1 = new Color(
                    (int)(PRIMARY_DARK.getRed() + (PRIMARY_PURPLE.getRed() - PRIMARY_DARK.getRed()) * offset),
                    (int)(PRIMARY_DARK.getGreen() + (PRIMARY_PURPLE.getGreen() - PRIMARY_DARK.getGreen()) * offset),
                    (int)(PRIMARY_DARK.getBlue() + (PRIMARY_PURPLE.getBlue() - PRIMARY_DARK.getBlue()) * offset)
                );
                
                GradientPaint gradient = new GradientPaint(0, 0, color1, w, h, PRIMARY_DARK);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, w, h);
                
                // Floating orbs animation
                float time = animationFrame * 0.05f;
                
                // Large orb
                g2d.setColor(new Color(255, 255, 255, 15));
                int orb1X = (int)(w * 0.7 + Math.sin(time) * 20);
                int orb1Y = (int)(h * 0.3 + Math.cos(time * 0.7) * 30);
                g2d.fillOval(orb1X, orb1Y, 60, 60);
                
                // Medium orb
                g2d.setColor(new Color(59, 130, 246, 25));
                int orb2X = (int)(w * 0.2 + Math.cos(time * 1.2) * 15);
                int orb2Y = (int)(h * 0.6 + Math.sin(time * 0.8) * 25);
                g2d.fillOval(orb2X, orb2Y, 40, 40);
                
                // Small orbs
                g2d.setColor(new Color(236, 72, 153, 30));
                for (int i = 0; i < 3; i++) {
                    int orbX = (int)(w * (0.3 + i * 0.2) + Math.sin(time + i) * 10);
                    int orbY = (int)(h * (0.8 - i * 0.1) + Math.cos(time + i) * 15);
                    g2d.fillOval(orbX, orbY, 20 + i * 5, 20 + i * 5);
                }
                
                // Flowing lines
                g2d.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2d.setColor(new Color(255, 255, 255, 8));
                
                Path2D flowPath = new Path2D.Double();
                flowPath.moveTo(0, h * 0.2);
                for (int x = 0; x < w; x += 10) {
                    float y = (float)(h * 0.3 + Math.sin((x + time * 10) * 0.02) * 20);
                    flowPath.lineTo(x, y);
                }
                g2d.draw(flowPath);
                
                g2d.dispose();
            }
        };
        
        sidebarPanel.setPreferredSize(new Dimension(300, getHeight()));
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBorder(BorderFactory.createEmptyBorder(30, 25, 30, 25));
        
        // Enhanced logo section with glow effect
        JPanel logoPanel = new JPanel();
        logoPanel.setOpaque(false);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Animated logo icon
        JLabel logoIcon = new JLabel("🏢") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glow effect
                float glow = (float)(Math.sin(animationFrame * 0.1) * 0.3 + 0.7);
                g2d.setColor(new Color(255, 255, 255, (int)(50 * glow)));
                FontMetrics fm = g2d.getFontMetrics(getFont());
                int textWidth = fm.stringWidth(getText());
                int textHeight = fm.getHeight();
                g2d.fillOval(-5, -5, textWidth + 10, textHeight + 10);
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        logoIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        logoIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel logoLabel = new JLabel("BOOK ONLINE");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Enhanced Venue Management System");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(255, 255, 255, 180));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        logoPanel.add(logoIcon);
        logoPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        logoPanel.add(logoLabel);
        logoPanel.add(Box.createRigidArea(new Dimension(0, 6)));
        logoPanel.add(subtitleLabel);
        
        sidebarPanel.add(logoPanel);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 50)));
        
        // Enhanced navigation menu with glassmorphism cards
        String[] menuItems = {"🏠 HOME", "🏢 MANAGE VENUE", "👥 MANAGE STAFF", "🚪 LOGOUT"};
        Color[] menuColors = {ACCENT_GREEN, PRIMARY_BLUE, PRIMARY_PURPLE, ACCENT_RED};
        
        for (int i = 0; i < menuItems.length; i++) {
            JPanel menuItemPanel = createEnhancedMenuItem(menuItems[i], menuColors[i]);
            sidebarPanel.add(menuItemPanel);
            sidebarPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        }
        
        // Add flexible space
        sidebarPanel.add(Box.createVerticalGlue());
        
        // Enhanced stats card
        JPanel statsCard = createEnhancedStatsCard();
        sidebarPanel.add(statsCard);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Enhanced version info with subtle animation
        JLabel versionLabel = new JLabel("Version 3.0 • Enhanced UI") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                float alpha = (float)(Math.sin(animationFrame * 0.05) * 0.2 + 0.8);
                g2d.setColor(new Color(255, 255, 255, (int)(120 * alpha)));
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2;
                g2d.drawString(getText(), x, y);
                g2d.dispose();
            }
        };
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        versionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidebarPanel.add(versionLabel);
    }
    
    /**
     * Creates enhanced menu items with glassmorphism and hover animations
     */
    private JPanel createEnhancedMenuItem(String text, Color accentColor) {
        final JPanel menuItemPanel = new GlassmorphismPanel(12, new Color(255, 255, 255, 0));
        menuItemPanel.setLayout(new BorderLayout());
        menuItemPanel.setMaximumSize(new Dimension(250, 50));
        menuItemPanel.setPreferredSize(new Dimension(250, 50));
        
        // Icon and text container
        JPanel contentPanel = new JPanel(new BorderLayout(12, 0));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        
        // Extract emoji and text
        String[] parts = text.split(" ", 2);
        String emoji = parts[0];
        String menuText = parts.length > 1 ? parts[1] : "";
        
        JLabel iconLabel = new JLabel(emoji);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        
        JLabel textLabel = new JLabel(menuText);
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textLabel.setForeground(new Color(255, 255, 255, 200));
        
        contentPanel.add(iconLabel, BorderLayout.WEST);
        contentPanel.add(textLabel, BorderLayout.CENTER);
        
        // Create a custom accent indicator class
        class AccentIndicator extends JPanel {
            private float intensity = 0.0f;
            private Timer pulseTimer;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (intensity > 0) {
                    g2d.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), 
                                         accentColor.getBlue(), (int)(255 * intensity)));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                g2d.dispose();
            }
            
            public void animateIntensity(boolean fadeIn) {
                if (pulseTimer != null) pulseTimer.stop();
                
                pulseTimer = new Timer(20, e -> {
                    if (fadeIn) {
                        intensity = Math.min(0.8f, intensity + 0.05f);
                    } else {
                        intensity = Math.max(0.0f, intensity - 0.05f);
                    }
                    repaint();
                    
                    if ((fadeIn && intensity >= 0.8f) || (!fadeIn && intensity <= 0.0f)) {
                        pulseTimer.stop();
                    }
                });
                pulseTimer.start();
            }
        }

        AccentIndicator accentIndicator = new AccentIndicator();
        
        accentIndicator.setPreferredSize(new Dimension(4, 50));
        accentIndicator.setOpaque(false);
        
        menuItemPanel.add(accentIndicator, BorderLayout.WEST);
        menuItemPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Enhanced hover effects with animations
        menuItemPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                SwingUtilities.invokeLater(() -> {
                    menuItemPanel.setBackground(new Color(255, 255, 255, 40));
                    textLabel.setForeground(Color.WHITE);
                    accentIndicator.animateIntensity(true);
                    menuItemPanel.repaint();
                });
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                SwingUtilities.invokeLater(() -> {
                    menuItemPanel.setBackground(new Color(255, 255, 255, 0));
                    textLabel.setForeground(new Color(255, 255, 255, 200));
                    accentIndicator.animateIntensity(false);
                    menuItemPanel.repaint();
                });
                setCursor(Cursor.getDefaultCursor());
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                // Handle menu item click (keeping original functionality)
                if (text.contains("HOME")) {
                    // Already on Home page
                    System.out.println("Already on Home");
                } else if (text.contains("LOGOUT")) {
                    System.out.println("Logout clicked");
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new Login().setVisible(true);
                    });
                } else if (text.contains("MANAGE VENUE")) {
                    System.out.println("Manage Venue clicked");
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new ManagerDashboardVenue().setVisible(true);
                    });
                } else if (text.contains("MANAGE TICKET")) {
                    System.out.println("Manage Ticket clicked");
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new ManagerDashboadTicket().setVisible(true);
                    });
                } else if (text.contains("MANAGE STAFF")) {
                    System.out.println("Manage Staff clicked");
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new ManagerDashboadStaff().setVisible(true);
                    });
                }
            }
        });
        
        return menuItemPanel;
    }
    
    /**
     * Creates enhanced stats card for sidebar
     */
    private JPanel createEnhancedStatsCard() {
        JPanel statsCard = new GlassmorphismPanel(16, new Color(255, 255, 255, 30));
        statsCard.setLayout(new BoxLayout(statsCard, BoxLayout.Y_AXIS));
        statsCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        statsCard.setMaximumSize(new Dimension(250, 120));
        
        JLabel statsTitle = new JLabel("📈 Quick Stats");
        statsTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statsTitle.setForeground(Color.WHITE);
        statsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel venueCount = new JLabel("Total Venues: " + totalVenues);
        venueCount.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        venueCount.setForeground(new Color(255, 255, 255, 180));
        venueCount.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel systemStatus = new JLabel("System: Online");
        systemStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        systemStatus.setForeground(new Color(255, 255, 255, 180));
        systemStatus.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        statsCard.add(statsTitle);
        statsCard.add(Box.createRigidArea(new Dimension(0, 12)));
        statsCard.add(venueCount);
        statsCard.add(Box.createRigidArea(new Dimension(0, 6)));
        statsCard.add(systemStatus);
        
        return statsCard;
    }
    
    /**
     * Creates enhanced content area of the dashboard
     */
    private void createEnhancedContentArea() {
        contentPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                
                // Subtle animated background pattern
                g2d.setColor(new Color(255, 255, 255, 5));
                for (int i = 0; i < getWidth(); i += 60) {
                    for (int j = 0; j < getHeight(); j += 60) {
                        float offset = (float)(Math.sin((i + j + animationFrame) * 0.01) * 3);
                        g2d.fillOval(i + (int)offset, j + (int)offset, 2, 2);
                    }
                }
                g2d.dispose();
            }
        };
        contentPanel.setBackground(BACKGROUND_LIGHT);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Enhanced header section
        JPanel headerPanel = createEnhancedHeaderPanel();
        
        // Enhanced stats section
        JPanel statsSection = createEnhancedStatsSection();
        
        // Enhanced activity section
        JPanel activitySection = createEnhancedActivitySection();
        
        // Assemble the main content
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setOpaque(false);
        
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsSection.setAlignmentX(Component.LEFT_ALIGNMENT);
        activitySection.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        mainContent.add(headerPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 30)));
        mainContent.add(statsSection);
        mainContent.add(Box.createRigidArea(new Dimension(0, 30)));
        mainContent.add(activitySection);
        
        contentPanel.add(mainContent, BorderLayout.CENTER);
    }
    
    /**
     * Creates enhanced header panel with breadcrumbs
     */
    private JPanel createEnhancedHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        // Enhanced title section
        JPanel titleSection = new JPanel();
        titleSection.setOpaque(false);
        titleSection.setLayout(new BoxLayout(titleSection, BoxLayout.Y_AXIS));
        
        // Animated breadcrumb
        JLabel breadcrumb = new JLabel("Dashboard / Manager Portal / Home") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                float pulse = (float)(Math.sin(animationFrame * 0.03) * 0.1 + 0.9);
                g2d.setColor(new Color(TEXT_SECONDARY.getRed(), TEXT_SECONDARY.getGreen(), 
                                     TEXT_SECONDARY.getBlue(), (int)(255 * pulse)));
                g2d.setFont(getFont());
                g2d.drawString(getText(), 0, g2d.getFontMetrics().getAscent());
                g2d.dispose();
            }
        };
        breadcrumb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel dashboardTitle = new JLabel("🏠 Enhanced Manager Dashboard");
        dashboardTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        dashboardTitle.setForeground(TEXT_PRIMARY);
        
        welcomeLabel = new JLabel("Welcome to the enhanced staff dashboard with modern features");
        welcomeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcomeLabel.setForeground(TEXT_SECONDARY);
        
        titleSection.add(breadcrumb);
        titleSection.add(Box.createRigidArea(new Dimension(0, 8)));
        titleSection.add(dashboardTitle);
        titleSection.add(Box.createRigidArea(new Dimension(0, 6)));
        titleSection.add(welcomeLabel);
        
        // Enhanced date and time section
        JPanel dateTimeSection = new JPanel();
        dateTimeSection.setOpaque(false);
        dateTimeSection.setLayout(new BoxLayout(dateTimeSection, BoxLayout.Y_AXIS));
        
        dateTimeLabel = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Subtle glow effect
                float glow = (float)(Math.sin(animationFrame * 0.08) * 0.2 + 0.8);
                g2d.setColor(new Color(TEXT_SECONDARY.getRed(), TEXT_SECONDARY.getGreen(), 
                                     TEXT_SECONDARY.getBlue(), (int)(255 * glow)));
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int x = getWidth() - fm.stringWidth(getText());
                int y = g2d.getFontMetrics().getAscent();
                g2d.drawString(getText(), x, y);
                g2d.dispose();
            }
        };
        dateTimeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateTimeLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        updateDateTime(); // Set initial text

        // Start a timer to update the date and time every second
        dateTimeTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDateTime();
            }
        });
        dateTimeTimer.start();
        
        JLabel statusLabel = new JLabel("🟢 System Online");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(ACCENT_GREEN);
        statusLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        dateTimeSection.add(dateTimeLabel);
        dateTimeSection.add(Box.createRigidArea(new Dimension(0, 4)));
        dateTimeSection.add(statusLabel);
        
        headerPanel.add(titleSection, BorderLayout.WEST);
        headerPanel.add(dateTimeSection, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    /**
     * Creates enhanced stats section with glassmorphism cards
     */
    private JPanel createEnhancedStatsSection() {
        JPanel statsContainer = new JPanel();
        statsContainer.setOpaque(false);
        statsContainer.setLayout(new BoxLayout(statsContainer, BoxLayout.Y_AXIS));
        
        // Section header
        JLabel sectionTitle = new JLabel("📊 Dashboard Analytics");
        sectionTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        sectionTitle.setForeground(TEXT_PRIMARY);
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel sectionSubtitle = new JLabel("Real-time overview of your venue management system");
        sectionSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sectionSubtitle.setForeground(TEXT_SECONDARY);
        sectionSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        statsContainer.add(sectionTitle);
        statsContainer.add(Box.createRigidArea(new Dimension(0, 6)));
        statsContainer.add(sectionSubtitle);
        statsContainer.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Enhanced stats cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 25, 0));
        statsPanel.setOpaque(false);
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create enhanced stat cards
        statCards = new JPanel[4];
        statValueLabels = new JLabel[4];
        String[] cardTitles = {"Total Venues", "Active Staff", "Today's Bookings", "Total Revenue"};
        String[] cardValues = {"0", "0", "0", "RWF 0"};
        String[] cardIcons = {"🏢", "👥", "📅", "💰"};
        Color[] cardColors = {PRIMARY_BLUE, ACCENT_GREEN, ACCENT_ORANGE, PRIMARY_PURPLE};
        
        for (int i = 0; i < 4; i++) {
            statCards[i] = createEnhancedStatCard(cardTitles[i], cardValues[i], cardIcons[i], cardColors[i]);
            // Store reference to the value label
            Component[] components = statCards[i].getComponents();
            for (Component comp : components) {
                if (comp instanceof JPanel) {
                    Component[] subComponents = ((JPanel) comp).getComponents();
                    for (Component subComp : subComponents) {
                        if (subComp instanceof JLabel && ((JLabel) subComp).getFont().getSize() == 28) {
                            statValueLabels[i] = (JLabel) subComp;
                            break;
                        }
                    }
                }
            }
            statsPanel.add(statCards[i]);
        }
        
        statsContainer.add(statsPanel);
        return statsContainer;
    }
    
    /**
     * Creates enhanced stat card with glassmorphism and animations
     */
    private JPanel createEnhancedStatCard(String title, String value, String icon, Color accentColor) {
        // Create a custom panel class that extends GlassmorphismPanel
        class AnimatedStatCard extends GlassmorphismPanel {
            private float hoverIntensity = 0.0f;
            private Timer hoverTimer;
            
            public AnimatedStatCard(int radius, Color backgroundColor, boolean hasGradient, Color gradientEnd) {
                super(radius, backgroundColor, hasGradient, gradientEnd);
            }
            
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                
                if (hoverIntensity > 0) {
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    // Hover glow effect
                    g2d.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), 
                                         accentColor.getBlue(), (int)(30 * hoverIntensity)));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                    
                    g2d.dispose();
                }
            }
            
            public void animateHover(boolean entering) {
                if (hoverTimer != null) hoverTimer.stop();
                
                hoverTimer = new Timer(20, e -> {
                    if (entering) {
                        hoverIntensity = Math.min(1.0f, hoverIntensity + 0.1f);
                    } else {
                        hoverIntensity = Math.max(0.0f, hoverIntensity - 0.1f);
                    }
                    repaint();
                    
                    if ((entering && hoverIntensity >= 1.0f) || (!entering && hoverIntensity <= 0.0f)) {
                        hoverTimer.stop();
                    }
                });
                hoverTimer.start();
            }
        }
        
        AnimatedStatCard card = new AnimatedStatCard(20, SURFACE_WHITE, true, new Color(248, 250, 252));
        
        card.setLayout(new BorderLayout());
        card.setBorder(new GlassmorphismBorder(20, SHADOW_LIGHT, true));
        card.setPreferredSize(new Dimension(280, 140));
        
        // Card content
        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        
        // Header with icon and title
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(TEXT_SECONDARY);
        titleLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        headerPanel.add(iconLabel, BorderLayout.WEST);
        headerPanel.add(titleLabel, BorderLayout.EAST);
        
        // Value with enhanced styling
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(TEXT_PRIMARY);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Accent line
        JPanel accentLine = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint gradient = new GradientPaint(0, 0, accentColor, getWidth(), 0, 
                                                         new Color(accentColor.getRed(), accentColor.getGreen(), 
                                                                 accentColor.getBlue(), 100));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 3, 3);
                g2d.dispose();
            }
        };
        accentLine.setPreferredSize(new Dimension(80, 4));
        accentLine.setMaximumSize(new Dimension(80, 4));
        accentLine.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        contentPanel.add(headerPanel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        contentPanel.add(valueLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        contentPanel.add(accentLine);
        
        card.add(contentPanel, BorderLayout.CENTER);
        
        // Enhanced hover effects
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.animateHover(true);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                card.animateHover(false);
                setCursor(Cursor.getDefaultCursor());
            }
        });
        
        return card;
    }
    
    /**
     * Creates enhanced activity section with glassmorphism
     */
    private JPanel createEnhancedActivitySection() {
        JPanel activityContainer = new GlassmorphismPanel(20, SURFACE_WHITE, true, new Color(248, 250, 252));
        activityContainer.setLayout(new BorderLayout());
        activityContainer.setBorder(new GlassmorphismBorder(20, SHADOW_LIGHT, true));
        
        // Enhanced activity header
        JPanel activityHeaderPanel = new JPanel(new BorderLayout());
        activityHeaderPanel.setOpaque(false);
        activityHeaderPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));
        
        JPanel titleGroup = new JPanel();
        titleGroup.setOpaque(false);
        titleGroup.setLayout(new BoxLayout(titleGroup, BoxLayout.Y_AXIS));
        
        JLabel activityTitle = new JLabel("📈 Recent Activity");
        activityTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        activityTitle.setForeground(TEXT_PRIMARY);
        
        JLabel activitySubtitle = new JLabel("Latest system activities and updates");
        activitySubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        activitySubtitle.setForeground(TEXT_SECONDARY);
        
        titleGroup.add(activityTitle);
        titleGroup.add(Box.createRigidArea(new Dimension(0, 4)));
        titleGroup.add(activitySubtitle);
        
        // Enhanced view all button
        JButton viewAllButton = new JButton("View All →") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isRollover()) {
                    g2d.setColor(new Color(PRIMARY_BLUE.getRed(), PRIMARY_BLUE.getGreen(), 
                                         PRIMARY_BLUE.getBlue(), 30));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        viewAllButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        viewAllButton.setForeground(PRIMARY_BLUE);
        viewAllButton.setBackground(null);
        viewAllButton.setBorderPainted(false);
        viewAllButton.setFocusPainted(false);
        viewAllButton.setContentAreaFilled(false);
        viewAllButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        viewAllButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        
        activityHeaderPanel.add(titleGroup, BorderLayout.WEST);
        activityHeaderPanel.add(viewAllButton, BorderLayout.EAST);
        
        // Enhanced activity content
        JPanel activityContentPanel = new JPanel();
        activityContentPanel.setLayout(new BoxLayout(activityContentPanel, BoxLayout.Y_AXIS));
        activityContentPanel.setOpaque(false);
        activityContentPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        
        String[] activityTimes = {"2 hours ago", "4 hours ago", "Yesterday", "Yesterday", "2 days ago"};
        String[] activityDesc = {
            "New booking at Main Hall by John Smith",
            "Staff member Sarah Johnson checked in",
            "Monthly revenue report generated",
            "New venue 'Blue Room' added to the system",
            "System maintenance performed"
        };
        String[] activityIcons = {"📅", "👤", "📊", "🏢", "🔧"};
        Color[] activityColors = {ACCENT_ORANGE, ACCENT_GREEN, PRIMARY_BLUE, PRIMARY_PURPLE, TEXT_SECONDARY};
        
        for (int i = 0; i < activityTimes.length; i++) {
            JPanel activityItem = createEnhancedActivityItem(activityDesc[i], activityTimes[i], 
                                                           activityIcons[i], activityColors[i]);
            activityContentPanel.add(activityItem);
            if (i < activityTimes.length - 1) {
                activityContentPanel.add(Box.createRigidArea(new Dimension(0, 18)));
            }
        }
        
        activityContainer.add(activityHeaderPanel, BorderLayout.NORTH);
        activityContainer.add(activityContentPanel, BorderLayout.CENTER);
        
        return activityContainer;
    }
    
    /**
     * Creates enhanced activity item with glassmorphism
     */
    private JPanel createEnhancedActivityItem(String description, String time, String icon, Color accentColor) {
        JPanel item = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Subtle background on hover
                if (getClientProperty("hover") == Boolean.TRUE) {
                    g2d.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), 
                                         accentColor.getBlue(), 15));
                    g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                }
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        item.setOpaque(false);
        item.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        
        // Icon container
        JPanel iconContainer = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2d.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), 
                                     accentColor.getBlue(), 30));
                g2d.fillOval(0, 0, getWidth(), getHeight());
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        iconContainer.setOpaque(false);
        iconContainer.setPreferredSize(new Dimension(40, 40));
        iconContainer.setLayout(new BorderLayout());
        
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        iconContainer.add(iconLabel, BorderLayout.CENTER);
        
        // Content container
        JPanel contentContainer = new JPanel();
        contentContainer.setOpaque(false);
        contentContainer.setLayout(new BoxLayout(contentContainer, BoxLayout.Y_AXIS));
        contentContainer.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));
        
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLabel.setForeground(TEXT_PRIMARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel timeLabel = new JLabel(time);
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        timeLabel.setForeground(TEXT_SECONDARY);
        timeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        contentContainer.add(descLabel);
        contentContainer.add(Box.createRigidArea(new Dimension(0, 3)));
        contentContainer.add(timeLabel);
        
        item.add(iconContainer, BorderLayout.WEST);
        item.add(contentContainer, BorderLayout.CENTER);
        
        // Enhanced hover effect
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                item.putClientProperty("hover", Boolean.TRUE);
                item.repaint();
                descLabel.setForeground(accentColor);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                item.putClientProperty("hover", Boolean.FALSE);
                item.repaint();
                descLabel.setForeground(TEXT_PRIMARY);
            }
        });
        
        return item;
    }
    
    /**
     * Main method to run the application
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Set look and feel to system default with enhanced properties
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Enhanced system properties for better rendering
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");
            System.setProperty("sun.java2d.d3d", "false");
            System.setProperty("sun.java2d.opengl", "true");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Run the application
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               try {
                    // Check if user is logged in
                    UserSession session = UserSession.getInstance();
                    if (!session.isSessionValid() || (!session.isManager() && !session.isAdmin())) {
                        // If not logged in or not a manager, redirect to login
                        System.out.println("No valid session found or insufficient privileges. Redirecting to login.");
                        
                        JOptionPane.showMessageDialog(null, 
                            "🚫 Please login with manager credentials to access this dashboard.",
                            "Access Denied", 
                            JOptionPane.WARNING_MESSAGE);
                        
                        new Login().setVisible(true);
                        return;
                    }
                    
                    // If logged in and has manager privileges, show dashboard
                    new ManagerDashboard().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, 
                        "💥 Failed to start Enhanced Manager Dashboard:\n" + e.getMessage(),
                        "Startup Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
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
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
