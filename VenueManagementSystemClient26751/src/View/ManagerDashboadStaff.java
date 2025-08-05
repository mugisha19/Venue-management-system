/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Path2D;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import model.Staff;
import service.StaffService;
import java.util.List;
import session.UserSession;

/**
 *
 * @author habiy
 */
public class ManagerDashboadStaff extends javax.swing.JFrame {

    // Enhanced Modern Color Palette with Gradients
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
    
    // UI Components
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private JTextField idField;
    private JTextField nameField;
    private JTextField emailField;
    private JComboBox<String> roleComboBox;
    private JPasswordField passwordField;
    private JTable staffTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    // Animation timer for smooth effects
    private Timer hoverTimer;
    private int animationFrame = 0;
    
    /**
     * Constructor with enhanced initialization
     */
    public ManagerDashboadStaff() {
        setTitle("🎫 Venue Management System - Advanced Staff Management");
        setSize(1900, 1500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Set modern look and feel with enhanced properties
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
        
        // Create animated background
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND_LIGHT);
        
        // Create enhanced sidebar and content
        createEnhancedSidebar();
        add(sidebarPanel, BorderLayout.WEST);
        
        createEnhancedContentArea();
        add(contentPanel, BorderLayout.CENTER);
        
        // Setup interactions and load data
        setupTableSelectionListener();
        loadInitialData();
        
        // Start background animation
        startBackgroundAnimation();
    }
    
    /**
     * Starts subtle background animation for modern feel
     */
    private void startBackgroundAnimation() {
        hoverTimer = new Timer(50, e -> {
            animationFrame = (animationFrame + 1) % 360;
            repaint();
        });
        hoverTimer.start();
    }
    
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
     * Enhanced Modern Button with animations and gradients
     */
    private JButton createEnhancedButton(String text, Color bgColor, Color textColor, boolean isPrimary) {
        JButton button = new JButton(text) {
            private float glowIntensity = 0.0f;
            private Timer glowTimer;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                
                // Animated glow effect for primary buttons
                if (isPrimary && glowIntensity > 0) {
                    int glowSize = (int)(4 * glowIntensity);
                    Color glowColor = new Color(bgColor.getRed(), bgColor.getGreen(), bgColor.getBlue(), 
                                              (int)(30 * glowIntensity));
                    g2d.setColor(glowColor);
                    g2d.fillRoundRect(-glowSize, -glowSize, width + 2*glowSize, height + 2*glowSize, 
                                    12 + glowSize, 12 + glowSize);
                }
                
                // Button shadow
                g2d.setColor(new Color(0, 0, 0, isPrimary ? 20 : 10));
                g2d.fillRoundRect(1, 2, width - 1, height - 2, 10, 10);
                
                // Main button background with gradient
                if (isPrimary) {
                    Color startColor = getModel().isPressed() ? 
                        new Color(Math.max(0, bgColor.getRed() - 30), 
                                 Math.max(0, bgColor.getGreen() - 30), 
                                 Math.max(0, bgColor.getBlue() - 30)) : bgColor;
                    Color endColor = new Color(Math.min(255, startColor.getRed() + 20),
                                             Math.min(255, startColor.getGreen() + 20),
                                             Math.min(255, startColor.getBlue() + 20));
                    
                    GradientPaint gradient = new GradientPaint(0, 0, startColor, 0, height, endColor);
                    g2d.setPaint(gradient);
                } else {
                    g2d.setColor(getModel().isRollover() ? HOVER_BACKGROUND : bgColor);
                }
                
                g2d.fillRoundRect(0, 0, width, height, 10, 10);
                
                // Highlight overlay
                g2d.setColor(new Color(255, 255, 255, isPrimary ? 40 : 20));
                g2d.fillRoundRect(0, 0, width, height/2, 10, 10);
                
                // Border
                g2d.setColor(new Color(255, 255, 255, isPrimary ? 60 : 40));
                g2d.drawRoundRect(0, 0, width - 1, height - 1, 10, 10);
                
                g2d.dispose();
                super.paintComponent(g);
            }
            
            private void startGlowAnimation(boolean fadeIn) {
                if (glowTimer != null) glowTimer.stop();
                
                glowTimer = new Timer(20, e -> {
                    if (fadeIn) {
                        glowIntensity = Math.min(1.0f, glowIntensity + 0.1f);
                    } else {
                        glowIntensity = Math.max(0.0f, glowIntensity - 0.1f);
                    }
                    repaint();
                    
                    if ((fadeIn && glowIntensity >= 1.0f) || (!fadeIn && glowIntensity <= 0.0f)) {
                        glowTimer.stop();
                    }
                });
                glowTimer.start();
            }
            
            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        if (isPrimary) startGlowAnimation(true);
                    }
                    
                    @Override
                    public void mouseExited(MouseEvent e) {
                        if (isPrimary) startGlowAnimation(false);
                    }
                });
            }
        };
        
        button.setForeground(textColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(14, 28, 14, 28));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Enhanced hover effects
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.repaint();
            }
        });
        
        return button;
    }
    
    /**
     * Enhanced Modern Text Field with floating label effect
     */
    private JTextField createEnhancedTextField(String placeholder) {
        JTextField field = new JTextField() {
            private boolean focused = false;
            private float labelPosition = 1.0f;
            private Timer labelTimer;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                
                // Field shadow
                g2d.setColor(new Color(0, 0, 0, 5));
                g2d.fillRoundRect(1, 2, width - 1, height - 2, 10, 10);
                
                // Field background with subtle gradient
                GradientPaint bgGradient = new GradientPaint(0, 0, getBackground(), 
                                                           0, height, new Color(248, 250, 252));
                g2d.setPaint(bgGradient);
                g2d.fillRoundRect(0, 0, width, height, 10, 10);
                
                // Inner highlight
                g2d.setColor(new Color(255, 255, 255, 80));
                g2d.fillRoundRect(1, 1, width - 2, height/2, 9, 9);
                
                g2d.dispose();
                super.paintComponent(g);
                
                // Floating placeholder effect
                if (!focused && getText().isEmpty()) {
                    g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(new Color(100, 116, 139, (int)(150 * labelPosition)));
                    g2d.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                    FontMetrics fm = g2d.getFontMetrics();
                    int y = (height + fm.getAscent()) / 2;
                    g2d.drawString(placeholder, 16, y);
                    g2d.dispose();
                }
            }
            
            private void animateLabel(boolean moveUp) {
                if (labelTimer != null) labelTimer.stop();
                
                labelTimer = new Timer(20, e -> {
                    if (moveUp) {
                        labelPosition = Math.max(0.0f, labelPosition - 0.1f);
                    } else {
                        labelPosition = Math.min(1.0f, labelPosition + 0.1f);
                    }
                    repaint();
                    
                    if ((moveUp && labelPosition <= 0.0f) || (!moveUp && labelPosition >= 1.0f)) {
                        labelTimer.stop();
                    }
                });
                labelTimer.start();
            }
            
            {
                addFocusListener(new FocusAdapter() {
                    @Override
                    public void focusGained(FocusEvent e) {
                        focused = true;
                        setBorder(new CompoundBorder(
                            new GlassmorphismBorder(10, PRIMARY_BLUE, false),
                            BorderFactory.createEmptyBorder(8, 16, 8, 16)
                        ));
                        animateLabel(true);
                    }
                    
                    @Override
                    public void focusLost(FocusEvent e) {
                        focused = false;
                        setBorder(new CompoundBorder(
                            new GlassmorphismBorder(10, BORDER_LIGHT, false),
                            BorderFactory.createEmptyBorder(8, 16, 8, 16)
                        ));
                        if (getText().isEmpty()) {
                            animateLabel(false);
                        }
                    }
                });
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(
            new GlassmorphismBorder(10, BORDER_LIGHT, false),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));
        field.setBackground(SURFACE_WHITE);
        field.setForeground(TEXT_PRIMARY);
        
        return field;
    }
    
    /**
     * Enhanced Modern Password Field
     */
    private JPasswordField createEnhancedPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            private boolean focused = false;
            private float labelPosition = 1.0f;
            private Timer labelTimer;
            
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                
                // Field shadow
                g2d.setColor(new Color(0, 0, 0, 5));
                g2d.fillRoundRect(1, 2, width - 1, height - 2, 10, 10);
                
                // Field background with subtle gradient
                GradientPaint bgGradient = new GradientPaint(0, 0, getBackground(), 
                                                           0, height, new Color(248, 250, 252));
                g2d.setPaint(bgGradient);
                g2d.fillRoundRect(0, 0, width, height, 10, 10);
                
                // Inner highlight
                g2d.setColor(new Color(255, 255, 255, 80));
                g2d.fillRoundRect(1, 1, width - 2, height/2, 9, 9);
                
                g2d.dispose();
                super.paintComponent(g);
                
                // Floating placeholder effect
                if (!focused && getPassword().length == 0) {
                    g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(new Color(100, 116, 139, (int)(150 * labelPosition)));
                    g2d.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                    FontMetrics fm = g2d.getFontMetrics();
                    int y = (height + fm.getAscent()) / 2;
                    g2d.drawString(placeholder, 16, y);
                    g2d.dispose();
                }
            }
            
            private void animateLabel(boolean moveUp) {
                if (labelTimer != null) labelTimer.stop();
                
                labelTimer = new Timer(20, e -> {
                    if (moveUp) {
                        labelPosition = Math.max(0.0f, labelPosition - 0.1f);
                    } else {
                        labelPosition = Math.min(1.0f, labelPosition + 0.1f);
                    }
                    repaint();
                    
                    if ((moveUp && labelPosition <= 0.0f) || (!moveUp && labelPosition >= 1.0f)) {
                        labelTimer.stop();
                    }
                });
                labelTimer.start();
            }
            
            {
                addFocusListener(new FocusAdapter() {
                    @Override
                    public void focusGained(FocusEvent e) {
                        focused = true;
                        setBorder(new CompoundBorder(
                            new GlassmorphismBorder(10, PRIMARY_BLUE, false),
                            BorderFactory.createEmptyBorder(8, 16, 8, 16)
                        ));
                        animateLabel(true);
                    }
                    
                    @Override
                    public void focusLost(FocusEvent e) {
                        focused = false;
                        setBorder(new CompoundBorder(
                            new GlassmorphismBorder(10, BORDER_LIGHT, false),
                            BorderFactory.createEmptyBorder(8, 16, 8, 16)
                        ));
                        if (getPassword().length == 0) {
                            animateLabel(false);
                        }
                    }
                });
            }
        };
        
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(
            new GlassmorphismBorder(10, BORDER_LIGHT, false),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));
        field.setBackground(SURFACE_WHITE);
        field.setForeground(TEXT_PRIMARY);
        
        return field;
    }

    // Keep all the original methods for loading data and functionality
    private void loadInitialData() {
        try {
            System.out.println("Loading staff for all roles...");
            
            while (tableModel.getRowCount() > 0) {
                tableModel.removeRow(0);
            }
            
            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 5000);
            StaffService service = (StaffService) theRegistry.lookup("staff");
            
            List<Staff> staffList = service.getAllStaff();
            
            if (staffList != null && !staffList.isEmpty()) {
                System.out.println("Found " + staffList.size() + " staff members in total");
                
                for (Staff staff : staffList) {
                    Object[] rowData = {
                        staff.getId(),
                        staff.getName(),
                        staff.getEmail(),
                        staff.getRole(),
                        "********" // Masked password for security
                    };
                    
                    tableModel.addRow(rowData);
                    System.out.println("Added staff to table: " + staff.getName() + ", " + staff.getRole());
                }
            } else {
                System.out.println("No staff found in database");
            }
        } catch (Exception ex) {
            System.err.println("Error loading staff data: " + ex.getMessage());
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                this,
                "Error loading staff data: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void setupTableSelectionListener() {
        staffTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = staffTable.getSelectedRow();
                if (selectedRow >= 0) {
                    populateFormFromSelectedRow(selectedRow);
                }
            }
        });
    }
    
    private void populateFormFromSelectedRow(int selectedRow) {
        try {
            Object id = staffTable.getValueAt(selectedRow, 0);
            Object name = staffTable.getValueAt(selectedRow, 1);
            Object email = staffTable.getValueAt(selectedRow, 2);
            Object role = staffTable.getValueAt(selectedRow, 3);
            
            idField.setText(id.toString());
            nameField.setText(name.toString());
            emailField.setText(email.toString());
            roleComboBox.setSelectedItem(role.toString());
            passwordField.setText("");
            
        } catch (Exception ex) {
            System.err.println("Error populating form: " + ex.getMessage());
            ex.printStackTrace();
        }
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
        JLabel logoIcon = new JLabel("👥") {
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
        
        JLabel subtitleLabel = new JLabel("Enhanced Staff Management");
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
        String[] menuItems = {"🏠 HOME", "🏢 MANAGE VENUE", "🚪 LOGOUT"};
        Color[] menuColors = {ACCENT_GREEN, PRIMARY_BLUE, ACCENT_RED};
        
        for (int i = 0; i < menuItems.length; i++) {
            JPanel menuItemPanel = createEnhancedMenuItem(menuItems[i], menuColors[i]);
            sidebarPanel.add(menuItemPanel);
            sidebarPanel.add(Box.createRigidArea(new Dimension(0, 12)));
        }
        
        // Add flexible space
        sidebarPanel.add(Box.createVerticalGlue());
        
        // Enhanced stats card
        JPanel statsCard = createStatsCard();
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
        
        // Accent indicator with proper method access
        JPanel accentIndicator = new JPanel() {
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
        };
        
        // Create animation method outside the panel definition
        class AccentAnimator {
            private float intensity = 0.0f;
            private Timer pulseTimer;
            
            public void animateIntensity(boolean fadeIn) {
                if (pulseTimer != null) pulseTimer.stop();
                
                pulseTimer = new Timer(20, e -> {
                    if (fadeIn) {
                        intensity = Math.min(0.8f, intensity + 0.05f);
                    } else {
                        intensity = Math.max(0.0f, intensity - 0.05f);
                    }
                    accentIndicator.repaint();
                    
                    if ((fadeIn && intensity >= 0.8f) || (!fadeIn && intensity <= 0.0f)) {
                        pulseTimer.stop();
                    }
                });
                pulseTimer.start();
            }
        }
        
        AccentAnimator animator = new AccentAnimator();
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
                    animator.animateIntensity(true);
                    menuItemPanel.repaint();
                });
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                SwingUtilities.invokeLater(() -> {
                    menuItemPanel.setBackground(new Color(255, 255, 255, 0));
                    textLabel.setForeground(new Color(255, 255, 255, 200));
                    animator.animateIntensity(false);
                    menuItemPanel.repaint();
                });
                setCursor(Cursor.getDefaultCursor());
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                // Handle menu item click (keeping original functionality)
                if (text.contains("HOME")) {
                    System.out.println("Home clicked");
                    dispose();
                    SwingUtilities.invokeLater(() -> {
                        new ManagerDashboard().setVisible(true);
                    });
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
                }
            }
        });
        
        return menuItemPanel;
    }
    
    /**
     * Creates animated stats card for sidebar
     */
    private JPanel createStatsCard() {
        JPanel statsCard = new GlassmorphismPanel(16, new Color(255, 255, 255, 30));
        statsCard.setLayout(new BoxLayout(statsCard, BoxLayout.Y_AXIS));
        statsCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        statsCard.setMaximumSize(new Dimension(250, 120));
        
        JLabel statsTitle = new JLabel("📈 Quick Stats");
        statsTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statsTitle.setForeground(Color.WHITE);
        statsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel staffCount = new JLabel("Active Staff: " + (tableModel != null ? tableModel.getRowCount() : 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                if (tableModel != null) {
                    setText("Active Staff: " + tableModel.getRowCount());
                }
                super.paintComponent(g);
            }
        };
        staffCount.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        staffCount.setForeground(new Color(255, 255, 255, 180));
        staffCount.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel systemStatus = new JLabel("System: Online");
        systemStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        systemStatus.setForeground(new Color(255, 255, 255, 180));
        systemStatus.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        statsCard.add(statsTitle);
        statsCard.add(Box.createRigidArea(new Dimension(0, 12)));
        statsCard.add(staffCount);
        statsCard.add(Box.createRigidArea(new Dimension(0, 6)));
        statsCard.add(systemStatus);
        
        return statsCard;
    }
    
    /**
     * Creates enhanced content area with modern layout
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
        JPanel headerSection = createEnhancedHeaderSection();
        
        // Enhanced main content
        JPanel mainContent = createEnhancedMainContentSection();
        
        contentPanel.add(headerSection, BorderLayout.NORTH);
        contentPanel.add(mainContent, BorderLayout.CENTER);
    }
    
    /**
     * Creates enhanced header with breadcrumbs and search
     */
    private JPanel createEnhancedHeaderSection() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Enhanced title section
        JPanel titleSection = new JPanel();
        titleSection.setOpaque(false);
        titleSection.setLayout(new BoxLayout(titleSection, BoxLayout.Y_AXIS));
        titleSection.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Animated breadcrumb
        JLabel breadcrumb = new JLabel("Dashboard / Staff Management / Enhanced") {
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
        
        JLabel titleLabel = new JLabel("👥 Enhanced Staff Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(TEXT_PRIMARY);
        
        JLabel subtitleLabel = new JLabel("Manage staff with modern interface and real-time updates");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        
        titleSection.add(breadcrumb);
        titleSection.add(Box.createRigidArea(new Dimension(0, 8)));
        titleSection.add(titleLabel);
        titleSection.add(Box.createRigidArea(new Dimension(0, 4)));
        titleSection.add(subtitleLabel);
        
        // Enhanced search section
        JPanel searchSection = createEnhancedSearchSection();
        
        headerPanel.add(titleSection, BorderLayout.WEST);
        headerPanel.add(searchSection, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    /**
     * Creates enhanced search section with glassmorphism
     */
    private JPanel createEnhancedSearchSection() {
        JPanel searchPanel = new GlassmorphismPanel(16, SURFACE_WHITE, true, new Color(248, 250, 252));
        searchPanel.setLayout(new BorderLayout(12, 0));
        searchPanel.setBorder(new GlassmorphismBorder(16, SHADOW_LIGHT, true));
        searchPanel.setPreferredSize(new Dimension(420, 55));
        
        // Animated search icon
        JLabel searchIcon = new JLabel("🔍") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                float scale = (float)(Math.sin(animationFrame * 0.08) * 0.1 + 1.0);
                g2d.scale(scale, scale);
                super.paintComponent(g);
                g2d.dispose();
            }
        };
        searchIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        searchIcon.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 0));
        
        searchField = createEnhancedTextField("Search staff, names, emails, roles...");
        searchField.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        JButton searchButton = createEnhancedButton("🚀 Search", PRIMARY_BLUE, Color.WHITE, true);
        searchButton.setPreferredSize(new Dimension(110, 35));
        
        // Keep original search functionality
        addSearchFunctionality(searchButton);
        
        searchPanel.add(searchIcon, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButton, BorderLayout.EAST);
        
        return searchPanel;
    }
    
    /**
     * Adds search functionality (keeping original logic)
     */
    private void addSearchFunctionality(JButton searchButton) {
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchTerm = searchField.getText().trim().toLowerCase();
                
                if (searchTerm.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "Please enter a search term",
                        "Search Error",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    return;
                }
                
                try {
                    Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 5000);
                    StaffService service = (StaffService) theRegistry.lookup("staff");
                    
                    List<Staff> allStaff = service.getAllStaff();
                    List<Staff> filteredStaff = new ArrayList<>();
                    
                    for (Staff staff : allStaff) {
                        if (staff.getName().toLowerCase().contains(searchTerm) || 
                            staff.getEmail().toLowerCase().contains(searchTerm) ||
                            staff.getRole().toLowerCase().contains(searchTerm) ||
                            String.valueOf(staff.getId()).contains(searchTerm)) {
                            filteredStaff.add(staff);
                        }
                    }
                    
                    while (tableModel.getRowCount() > 0) {
                        tableModel.removeRow(0);
                    }
                    
                    if (!filteredStaff.isEmpty()) {
                        for (Staff staff : filteredStaff) {
                            Object[] rowData = {
                                staff.getId(),
                                staff.getName(),
                                staff.getEmail(),
                                staff.getRole(),
                                "********"
                            };
                            
                            tableModel.addRow(rowData);
                        }
                        
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "✨ Found " + filteredStaff.size() + " matching staff members",
                            "Search Results",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "🔍 No staff found matching \"" + searchTerm + "\"",
                            "Search Results",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                    
                } catch (Exception ex) {
                    System.err.println("Error searching staff: " + ex.getMessage());
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "❌ Error searching staff: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchButton.doClick();
                }
            }
        });
    }
    
    /**
     * Creates enhanced main content section
     */
    private JPanel createEnhancedMainContentSection() {
        JPanel mainContent = new JPanel(new BorderLayout(30, 0));
        mainContent.setOpaque(false);
        
        // Enhanced form card
        JPanel formCard = createEnhancedFormCard();
        
        // Enhanced table card
        JPanel tableCard = createEnhancedTableCard();
        
        mainContent.add(formCard, BorderLayout.WEST);
        mainContent.add(tableCard, BorderLayout.CENTER);
        
        return mainContent;
    }
    
    /**
     * Creates enhanced form card with glassmorphism
     */
    private JPanel createEnhancedFormCard() {
        JPanel cardPanel = new GlassmorphismPanel(20, SURFACE_WHITE, true, new Color(248, 250, 252));
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setPreferredSize(new Dimension(500, 750));
        cardPanel.setBorder(new GlassmorphismBorder(20, SHADOW_LIGHT, true));
        
        // Enhanced card header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 25, 30));
        
        JPanel titleGroup = new JPanel();
        titleGroup.setOpaque(false);
        titleGroup.setLayout(new BoxLayout(titleGroup, BoxLayout.Y_AXIS));
        
        JLabel cardTitle = new JLabel("📝 Create New Staff");
        cardTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        cardTitle.setForeground(TEXT_PRIMARY);
        
        JLabel cardSubtitle = new JLabel("Fill in the details to register a new staff member");
        cardSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardSubtitle.setForeground(TEXT_SECONDARY);
        
        titleGroup.add(cardTitle);
        titleGroup.add(Box.createRigidArea(new Dimension(0, 6)));
        titleGroup.add(cardSubtitle);
        
        // Status indicator
        JPanel statusIndicator = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                float pulse = (float)(Math.sin(animationFrame * 0.1) * 0.3 + 0.7);
                g2d.setColor(new Color(34, 197, 94, (int)(255 * pulse)));
                g2d.fillOval(0, 0, 12, 12);
                
                g2d.setColor(new Color(255, 255, 255, 200));
                g2d.fillOval(3, 3, 6, 6);
                
                g2d.dispose();
            }
        };
        statusIndicator.setPreferredSize(new Dimension(12, 12));
        statusIndicator.setOpaque(false);
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        statusPanel.setOpaque(false);
        statusPanel.add(statusIndicator);
        statusPanel.add(Box.createRigidArea(new Dimension(8, 0)));
        
        JLabel statusLabel = new JLabel("System Online");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(ACCENT_GREEN);
        statusPanel.add(statusLabel);
        
        headerPanel.add(titleGroup, BorderLayout.WEST);
        headerPanel.add(statusPanel, BorderLayout.EAST);
        
        // Enhanced form content
        JPanel formContent = createEnhancedFormContent();
        
        cardPanel.add(headerPanel, BorderLayout.NORTH);
        cardPanel.add(formContent, BorderLayout.CENTER);
        
        return cardPanel;
    }
    
    /**
     * Creates enhanced form content with improved styling
     */
    private JPanel createEnhancedFormContent() {
        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));
        
        // Enhanced form fields with center alignment
        JPanel staffIdField = createEnhancedFormField("🆔 Staff ID", "Auto-generated", true);
        staffIdField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(staffIdField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        
        JPanel staffNameField = createEnhancedFormField("👤 Staff Name", "Enter full staff name", false);
        staffNameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(staffNameField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        
        JPanel staffEmailField = createEnhancedFormField("📧 Email Address", "Enter email address", false);
        staffEmailField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(staffEmailField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        
        JPanel roleField = createEnhancedRoleField();
        roleField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(roleField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        
        JPanel staffPasswordField = createEnhancedPasswordFormField("🔐 Password", "Enter secure password", false);
        staffPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(staffPasswordField);
        formPanel.add(Box.createRigidArea(new Dimension(0, 35)));
        
        // Enhanced action buttons with center alignment
        JPanel buttonPanel = createEnhancedFormButtons();
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        formPanel.add(buttonPanel);
        
        return formPanel;
    }
    
    /**
     * Creates enhanced form field with icons and better styling
     */
    private JPanel createEnhancedFormField(String labelText, String placeholder, boolean disabled) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setOpaque(false);
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
        fieldPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Enhanced label with icon
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(TEXT_PRIMARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Create appropriate text field
        JTextField field;
        String cleanLabel = labelText.replaceAll("[🆔👤📧🔐]\\s*", "");
        
        switch (cleanLabel) {
            case "Staff ID":
                idField = createEnhancedTextField(placeholder);
                idField.setEnabled(false);
                idField.setBackground(new Color(248, 249, 250));
                field = idField;
                break;
            case "Staff Name":
                nameField = createEnhancedTextField(placeholder);
                field = nameField;
                break;
            case "Email Address":
                emailField = createEnhancedTextField(placeholder);
                field = emailField;
                break;
            default:
                field = createEnhancedTextField(placeholder);
        }
        
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        field.setPreferredSize(new Dimension(420, 60));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        fieldPanel.add(label);
        fieldPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        fieldPanel.add(field);
        
        return fieldPanel;
    }
    
    /**
     * Creates enhanced password form field
     */
    private JPanel createEnhancedPasswordFormField(String labelText, String placeholder, boolean disabled) {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setOpaque(false);
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
        fieldPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Enhanced label with icon
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(TEXT_PRIMARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        passwordField = createEnhancedPasswordField(placeholder);
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        passwordField.setPreferredSize(new Dimension(420, 60));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        fieldPanel.add(label);
        fieldPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        fieldPanel.add(passwordField);
        
        return fieldPanel;
    }
    
    /**
     * Creates enhanced role combo box field
     */
    private JPanel createEnhancedRoleField() {
        JPanel fieldPanel = new JPanel();
        fieldPanel.setOpaque(false);
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
        fieldPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel label = new JLabel("👔 Role Selection");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(TEXT_PRIMARY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        String[] roles = {"Ticket saler", "Manager", "Administrator"};
        roleComboBox = new JComboBox<String>(roles) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Gradient background
                GradientPaint gradient = new GradientPaint(0, 0, getBackground(), 
                                                         0, getHeight(), new Color(248, 250, 252));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                // Highlight
                g2d.setColor(new Color(255, 255, 255, 80));
                g2d.fillRoundRect(1, 1, getWidth() - 2, getHeight()/2, 9, 9);
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        roleComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        roleComboBox.setBackground(SURFACE_WHITE);
        roleComboBox.setForeground(TEXT_PRIMARY);
        roleComboBox.setBorder(new GlassmorphismBorder(10, BORDER_LIGHT, false));
        roleComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        roleComboBox.setPreferredSize(new Dimension(420, 60));
        roleComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        fieldPanel.add(label);
        fieldPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        fieldPanel.add(roleComboBox);
        
        return fieldPanel;
    }
    
    /**
     * Creates enhanced form buttons with animations
     */
    private JPanel createEnhancedFormButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        
        // Primary register button
        JButton registerButton = createEnhancedButton("👥 Register Staff", PRIMARY_BLUE, Color.WHITE, true);
        registerButton.setPreferredSize(new Dimension(160, 48));
        
        // Secondary clear button
        JButton clearButton = createEnhancedButton("🧹 Clear Form", TEXT_SECONDARY, Color.WHITE, false);
        clearButton.setPreferredSize(new Dimension(140, 48));
        
        // Add original registration functionality
        addRegistrationFunctionality(registerButton);
        
        // Add clear functionality
        clearButton.addActionListener(e -> {
            clearForm();
            JOptionPane.showMessageDialog(this, "✨ Form cleared successfully!", "Form Reset", JOptionPane.INFORMATION_MESSAGE);
        });
        
        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);
        
        return buttonPanel;
    }
    
    /**
     * Adds registration functionality (keeping original logic)
     */
    private void addRegistrationFunctionality(JButton registerButton) {
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Validate form fields first
                    if (nameField.getText().trim().isEmpty() ||
                        emailField.getText().trim().isEmpty() ||
                        new String(passwordField.getPassword()).trim().isEmpty()) {
                        
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "⚠️ Please fill all required fields",
                            "Validation Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }

                    // Create Registry and lookup the service
                    Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 5000);
                    StaffService service = (StaffService) theRegistry.lookup("staff");
                    
                    // Check if email is already in use
                    if (service.isEmailTaken(emailField.getText().trim())) {
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this, 
                            "❌ Email address is already in use",
                            "Validation Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        return;
                    }
                    
                    // Create Staff object with all form data
                    Staff theStaff = new Staff();
                    theStaff.setName(nameField.getText().trim());
                    theStaff.setEmail(emailField.getText().trim());
                    theStaff.setPassword(new String(passwordField.getPassword()));
                    theStaff.setRole((String) roleComboBox.getSelectedItem());
                    
                    // Save staff to database
                    Staff staffObj = service.createStaff(theStaff);
                    
                    if (staffObj != null) {
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "🎉 Staff member registered successfully!\n\n✅ Name: " + staffObj.getName() + 
                            "\n📧 Email: " + staffObj.getEmail() + 
                            "\n👔 Role: " + staffObj.getRole(),
                            "Registration Successful",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        
                        // Clear the form and reload data
                        clearForm();
                        loadInitialData();
                    } else {
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "❌ Failed to register staff member. Please try again.",
                            "Registration Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (Exception ex) {
                    System.err.println("Error registering staff: " + ex.getMessage());
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "💥 An error occurred: " + ex.getMessage(),
                        "System Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }
    
    /**
     * Creates enhanced table card with glassmorphism
     */
    private JPanel createEnhancedTableCard() {
        JPanel cardPanel = new GlassmorphismPanel(20, SURFACE_WHITE, true, new Color(248, 250, 252));
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setBorder(new GlassmorphismBorder(20, SHADOW_LIGHT, true));
        
        // Enhanced card header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 20, 25));
        
        JPanel titleSection = new JPanel();
        titleSection.setOpaque(false);
        titleSection.setLayout(new BoxLayout(titleSection, BoxLayout.Y_AXIS));
        
        JLabel cardTitle = new JLabel("📊 Active Staff Records");
        cardTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        cardTitle.setForeground(TEXT_PRIMARY);
        
        JLabel cardSubtitle = new JLabel("Real-time staff management with enhanced controls");
        cardSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cardSubtitle.setForeground(TEXT_SECONDARY);
        
        titleSection.add(cardTitle);
        titleSection.add(Box.createRigidArea(new Dimension(0, 4)));
        titleSection.add(cardSubtitle);
        
        headerPanel.add(titleSection, BorderLayout.WEST);
        
        // Enhanced table content
        JPanel tableContent = createEnhancedTableContent();
        
        // Enhanced action buttons
        JPanel buttonPanel = createEnhancedActionButtons();
        
        cardPanel.add(headerPanel, BorderLayout.NORTH);
        cardPanel.add(tableContent, BorderLayout.CENTER);
        cardPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return cardPanel;
    }
    
    /**
     * Creates enhanced table with modern styling
     */
    private JPanel createEnhancedTableContent() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setOpaque(false);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 25));
        
        // Create enhanced table model
        String[] columns = {"ID", "Name", "Email", "Role", "Password"};
        tableModel = new DefaultTableModel(columns, 0);
        
        // Create enhanced table
        staffTable = new JTable(tableModel) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component comp = super.prepareRenderer(renderer, row, col);
                
                if (!isCellSelected(row, col)) {
                    if (row % 2 == 0) {
                        comp.setBackground(SURFACE_WHITE);
                    } else {
                        comp.setBackground(new Color(248, 250, 252));
                    }
                } else {
                    // Enhanced selection colors
                    comp.setBackground(new Color(PRIMARY_BLUE.getRed(), PRIMARY_BLUE.getGreen(), PRIMARY_BLUE.getBlue(), 50));
                }
                
                // Enhanced text styling
                comp.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                if (isCellSelected(row, col)) {
                    comp.setForeground(new Color(30, 41, 59));
                } else {
                    comp.setForeground(TEXT_PRIMARY);
                }
                
                return comp;
            }
        };
        
        // Enhanced table styling
        staffTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        staffTable.setRowHeight(50);
        staffTable.setShowVerticalLines(false);
        staffTable.setShowHorizontalLines(true);
        staffTable.setGridColor(new Color(240, 244, 248));
        staffTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        staffTable.setIntercellSpacing(new Dimension(0, 1));
        
        // Enhanced header styling
        JTableHeader header = staffTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(248, 250, 252));
        header.setForeground(TEXT_PRIMARY);
        header.setBorder(BorderFactory.createEmptyBorder(15, 16, 15, 16));
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 55));
        
        // Enhanced scroll pane
        JScrollPane scrollPane = new JScrollPane(staffTable) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Gradient background
                GradientPaint gradient = new GradientPaint(0, 0, getBackground(), 
                                                         0, getHeight(), new Color(248, 250, 252));
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        scrollPane.setBorder(new GlassmorphismBorder(12, BORDER_LIGHT, false));
        scrollPane.setBackground(SURFACE_WHITE);
        scrollPane.getViewport().setBackground(SURFACE_WHITE);
        scrollPane.setPreferredSize(new Dimension(850, 420));
        
        // Enhanced scrollbar styling
        scrollPane.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = PRIMARY_BLUE;
                this.trackColor = new Color(248, 250, 252);
            }
            
            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }
            
            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }
            
            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }
        });
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    /**
     * Creates enhanced action buttons with glassmorphism
     */
    private JPanel createEnhancedActionButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 25));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 25, 25));
        
        // Enhanced buttons with gradients
        JButton updateButton = createEnhancedButton("✏️ Update Selected", PRIMARY_PURPLE, Color.WHITE, true);
        updateButton.setPreferredSize(new Dimension(150, 45));
        
        JButton deleteButton = createEnhancedButton("🗑️ Delete Selected", ACCENT_RED, Color.WHITE, true);
        deleteButton.setPreferredSize(new Dimension(150, 45));
        
        JButton refreshButton = createEnhancedButton("🔄 Refresh Data", ACCENT_GREEN, Color.WHITE, true);
        refreshButton.setPreferredSize(new Dimension(140, 45));
        
        JButton exportButton = createEnhancedButton("📤 Export", ACCENT_ORANGE, Color.WHITE, true);
        exportButton.setPreferredSize(new Dimension(120, 45));
        
        // Add original functionality for update, delete, refresh
        addUpdateFunctionality(updateButton);
        addDeleteFunctionality(deleteButton);
        addRefreshFunctionality(refreshButton);
        
        // Add new export functionality
        exportButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "📊 Export Feature\nComing Soon!\n\nWill support: CSV, PDF, Excel formats", 
                "Export Preview", 
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        buttonPanel.add(updateButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        buttonPanel.add(deleteButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        buttonPanel.add(refreshButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        buttonPanel.add(exportButton);
        
        return buttonPanel;
    }
    
    /**
     * Adds update functionality (keeping original logic)
     */
    private void addUpdateFunctionality(JButton updateButton) {
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = staffTable.getSelectedRow();
                if (selectedRow >= 0) {
                    try {
                        // Get the ID from the table
                        Object idValue = staffTable.getValueAt(selectedRow, 0);
                        int staffId = Integer.parseInt(idValue.toString());
                        
                        // Get form values
                        String name = nameField.getText().trim();
                        String email = emailField.getText().trim();
                        String role = (String) roleComboBox.getSelectedItem();
                        String password = new String(passwordField.getPassword());
                        
                        // Validate required fields
                        if (name.isEmpty() || email.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                ManagerDashboadStaff.this,
                                "⚠️ Please fill all required fields",
                                "Validation Error",
                                JOptionPane.ERROR_MESSAGE
                            );
                            return;
                        }
                        
                        // Create Registry and lookup the service
                        Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 5000);
                        StaffService service = (StaffService) theRegistry.lookup("staff");
                        
                        // Check if email is already taken by another staff member
                        if (service.isEmailTakenWhileUpdate(email, staffId)) {
                            JOptionPane.showMessageDialog(
                                ManagerDashboadStaff.this, 
                                "❌ Email address is already in use by another staff member",
                                "Validation Error",
                                JOptionPane.ERROR_MESSAGE
                            );
                            return;
                        }
                        
                        // Create a new staff object with the updated values
                        Staff updatedStaff = new Staff();
                        updatedStaff.setId(staffId);
                        updatedStaff.setName(name);
                        updatedStaff.setEmail(email);
                        updatedStaff.setRole(role);
                        
                        // If no password was entered, get the existing password from the server
                        if (password.trim().isEmpty()) {
                            Staff tempStaff = new Staff();
                            tempStaff.setId(staffId);
                            Staff existingStaff = service.getStaff(tempStaff);
                            
                            if (existingStaff == null) {
                                JOptionPane.showMessageDialog(
                                    ManagerDashboadStaff.this,
                                    "❌ Could not find staff record to update",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                                );
                                return;
                            }
                            
                            // Use the existing password
                            updatedStaff.setPassword(existingStaff.getPassword());
                        } else {
                            // Use the new password
                            updatedStaff.setPassword(password);
                        }
                        
                        // Update the staff
                        boolean success = service.updateStaff(updatedStaff);
                        
                        if (success) {
                            // Update the table with the new data
                            tableModel.setValueAt(name, selectedRow, 1);
                            tableModel.setValueAt(email, selectedRow, 2);
                            tableModel.setValueAt(role, selectedRow, 3);
                            
                            JOptionPane.showMessageDialog(
                                ManagerDashboadStaff.this,
                                "🎉 Staff member updated successfully!\n\n✅ All changes have been saved.",
                                "Update Successful",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                            
                            // Clear form
                            clearForm();
                        } else {
                            JOptionPane.showMessageDialog(
                                ManagerDashboadStaff.this,
                                "❌ Failed to update staff member. Please try again.",
                                "Update Failed",
                                JOptionPane.ERROR_MESSAGE
                            );
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "💥 An error occurred: " + ex.getMessage(),
                            "Update Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        ex.printStackTrace();
                    }
                } else {
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "⚠️ Please select a staff member to update",
                        "Selection Required",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });
    }
    
    /**
     * Adds delete functionality (keeping original logic)
     */
    private void addDeleteFunctionality(JButton deleteButton) {
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = staffTable.getSelectedRow();
                if (selectedRow >= 0) {
                    try {
                        // Get the ID from the table
                        Object idValue = staffTable.getValueAt(selectedRow, 0);
                        int staffId = Integer.parseInt(idValue.toString());
                        
                        // Get the name for the confirmation message
                        String staffName = staffTable.getValueAt(selectedRow, 1).toString();
                        
                        // Confirm deletion
                        int confirm = JOptionPane.showConfirmDialog(
                            ManagerDashboadStaff.this,
                            "🗑️ Are you sure you want to delete staff member: " + staffName + "?\n\n⚠️ This action cannot be undone!",
                            "Confirm Deletion",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                        );
                        
                        if (confirm == JOptionPane.YES_OPTION) {
                            // Create Registry and lookup the service
                            Registry theRegistry = LocateRegistry.getRegistry("127.0.0.1", 5000);
                            StaffService service = (StaffService) theRegistry.lookup("staff");
                            
                            // Delete the staff using the ID directly
                            boolean success = service.deleteStaff(staffId);
                            
                            if (success) {
                                // Remove the row from the table
                                tableModel.removeRow(selectedRow);
                                
                                JOptionPane.showMessageDialog(
                                    ManagerDashboadStaff.this,
                                    "🎉 Staff member deleted successfully!\n\n✅ Record has been removed from the system.",
                                    "Delete Successful",
                                    JOptionPane.INFORMATION_MESSAGE
                                );
                                
                                // Clear form
                                clearForm();
                            } else {
                                JOptionPane.showMessageDialog(
                                    ManagerDashboadStaff.this,
                                    "❌ Failed to delete staff member. Please try again.",
                                    "Delete Failed",
                                    JOptionPane.ERROR_MESSAGE
                                );
                            }
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(
                            ManagerDashboadStaff.this,
                            "💥 Error deleting staff member: " + ex.getMessage(),
                            "Delete Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                        ex.printStackTrace();
                    }
                } else {
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "⚠️ Please select a staff member to delete",
                        "Selection Required",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });
    }
    
    /**
     * Adds refresh functionality (keeping original logic)
     */
    private void addRefreshFunctionality(JButton refreshButton) {
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    loadInitialData();
                    
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "🔄 Data refreshed successfully!\n\n✅ All staff records are now up to date.",
                        "Refresh Complete",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                } catch (Exception ex) {
                    System.err.println("Error refreshing data: " + ex.getMessage());
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(
                        ManagerDashboadStaff.this,
                        "💥 Error refreshing data: " + ex.getMessage(),
                        "Refresh Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }
    
    /**
     * Enhanced form clearing with animation
     */
    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        if (roleComboBox.getItemCount() > 0) {
            roleComboBox.setSelectedIndex(0);
        }
        passwordField.setText("");
    }
    
    /**
     * Enhanced main method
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
    
    // Run the application with session validation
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
                        "🚫 Please login with manager credentials to access the Staff Management dashboard.",
                        "Access Denied", 
                        JOptionPane.WARNING_MESSAGE);
                    
                    new Login().setVisible(true);
                    return;
                }
                
                // If logged in and has manager privileges, show dashboard
                new ManagerDashboadStaff().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "💥 Failed to start Enhanced Staff Management System:\n" + e.getMessage(),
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
