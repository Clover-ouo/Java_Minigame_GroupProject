package com.groupproject.game.ui;

import com.groupproject.game.singleplayergames.brickBreakerGame.BrickBreakerLauncher;
import com.groupproject.game.singleplayergames.spaceInvadersGame.SpaceInvadersLauncher;
import com.groupproject.game.ui.utils.AnimationManager;
import com.groupproject.game.ui.utils.ImageResourceManager;
import com.groupproject.game.ui.utils.UIEffectsUtil;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.*;

/**
 * MainMenuUI is the main menu interface for the game
 * Provides selection for single player and multiplayer games
 */
public class MainMenuUI {
    // Game interface related constants
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final String GAME_TITLE = "Game Platform";

    // Folder path
    private final String recordsFolder = "records";

    // Main window
    private JFrame mainFrame;

    // Background image
    private Image backgroundImage;

    /**
     * Constructor, initialize UI
     */
    public MainMenuUI() {
        // Check if records folder exists, create if not
        File folder = new File(recordsFolder);
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Prepare resource directory
        ImageResourceManager.prepareResourceDirectory();

        // Load or create background image
        String backgroundFileName = ImageResourceManager.createDefaultBackground();
        backgroundImage = ImageResourceManager.loadImage(backgroundFileName);

        // Initialize main window
        initMainFrame();

        // Show start screen
        showStartScreen();
    }

    /**
     * Initialize main window
     */
    private void initMainFrame() {
        mainFrame = new JFrame(GAME_TITLE);
        mainFrame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null); // Center window
        mainFrame.setResizable(false); // Fixed window size

        // Set global font
        setUIFont(new Font("Arial", Font.PLAIN, 14));
    }

    /**
     * Set global font
     */
    private void setUIFont(Font font) {
        UIManager.put("Button.font", font);
        UIManager.put("Label.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("TextArea.font", font);
        UIManager.put("CheckBox.font", font);
        UIManager.put("RadioButton.font", font);
        UIManager.put("ComboBox.font", font);
        UIManager.put("List.font", font);
        UIManager.put("Menu.font", font);
        UIManager.put("MenuItem.font", font);
    }

    /**
     * Show start screen
     */
    private void showStartScreen() {
        // Clear main window content
        mainFrame.getContentPane().removeAll();

        // Create start screen panel
        JPanel startPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        startPanel.setOpaque(false);

        // Create game logo
        BufferedImage logoImage = ImageResourceManager.createGameLogo(GAME_TITLE, 400, 120);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImage));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.add(logoLabel);

        // Button panel
        JPanel buttonContentPanel = new JPanel();
        BoxLayout boxLayout = new BoxLayout(buttonContentPanel, BoxLayout.Y_AXIS);
        buttonContentPanel.setLayout(boxLayout);
        buttonContentPanel.setOpaque(false);

        JPanel buttonPanel = new JPanel();
        BoxLayout buttonBoxLayout = new BoxLayout(buttonPanel, BoxLayout.Y_AXIS);
        buttonPanel.setLayout(buttonBoxLayout);
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        JButton startButton = UIEffectsUtil.createCartoonButton("Start Game", 260, 50, UIEffectsUtil.PRIMARY_COLOR);
        JButton exitButton = UIEffectsUtil.createCartoonButton("Exit Game", 260, 50, UIEffectsUtil.SECONDARY_COLOR);

        // 强制设置按钮的最大尺寸
        startButton.setMaximumSize(new Dimension(260, 50));
        exitButton.setMaximumSize(new Dimension(260, 50));

        // Add button animation effect
        AnimationManager.addButtonClickAnimation(startButton);
        AnimationManager.addButtonClickAnimation(exitButton);

        startButton.addActionListener(e -> showGameTypeSelection());
        exitButton.addActionListener(e -> System.exit(0));

        // Ensure buttons are centered
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        buttonContentPanel.add(Box.createVerticalGlue());
        buttonContentPanel.add(startButton);
        buttonContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonContentPanel.add(exitButton);
        buttonContentPanel.add(Box.createVerticalGlue());

        buttonPanel.add(buttonContentPanel);

        // Center button panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(buttonPanel);

        // Add to main panel
        startPanel.add(titlePanel, BorderLayout.NORTH);
        startPanel.add(centerPanel, BorderLayout.CENTER);

        // Set main window content and display
        mainFrame.getContentPane().add(startPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        mainFrame.setVisible(true);

        // Add animation effect
        AnimationManager.addBounceAnimation(logoLabel, 20, 1000);
    }

    /**
     * Show game type selection screen
     */
    private void showGameTypeSelection() {
        // Clear main window content
        mainFrame.getContentPane().removeAll();

        // Create background panel
        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setOpaque(false);

        // Create title
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("Please select game type",
                new Font("Arial", Font.BOLD, 36), UIEffectsUtil.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel);

        // Create game type selection panel
        JPanel gameTypePanel = new JPanel(new GridLayout(1, 2, 30, 0));
        gameTypePanel.setOpaque(false);
        gameTypePanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        // Single player game card
        JPanel singlePlayerCard = createGameTypeCard("Single Player Game", 
                "Experience the excitement of space invaders and brick breaker games", new Color(65, 105, 225));
        
        singlePlayerCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showSinglePlayerGameSelection();
            }
        });

        // Multiplayer game card
        JPanel multiPlayerCard = createGameTypeCard("Multiplayer Game", 
                "Play board games with friends", new Color(60, 179, 113));
        
        multiPlayerCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showBoardGameUI();
            }
        });

        gameTypePanel.add(singlePlayerCard);
        gameTypePanel.add(multiPlayerCard);

        // Back button
        JButton backButton = UIEffectsUtil.createCartoonButton("Back", 150, 40, UIEffectsUtil.SECONDARY_COLOR);
        backButton.addActionListener(e -> showStartScreen());
        AnimationManager.addButtonClickAnimation(backButton);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        bottomPanel.add(backButton);

        // Assemble main panel
        backgroundPanel.add(titlePanel, BorderLayout.NORTH);
        backgroundPanel.add(gameTypePanel, BorderLayout.CENTER);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Set main window content and display
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    /**
     * Create game type card
     */
    private JPanel createGameTypeCard(String title, String description, Color color) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Card background
                GradientPaint gradient = new GradientPaint(
                        0, 0, color, 
                        0, getHeight(), color.darker());
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Card border
                g2d.setColor(color.darker().darker());
                g2d.setStroke(new BasicStroke(3));
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 18, 18);
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Title
        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        // Description
        JLabel descLabel = new JLabel("<html><div style='text-align: center;'>" + description + "</div></html>", JLabel.CENTER);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        descLabel.setForeground(Color.WHITE);
        
        // Create a panel containing the icon
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconPanel.setOpaque(false);
        
        // Create or load related icon
        BufferedImage icon;
        if (title.equals("Single Player Game")) {
            icon = ImageResourceManager.createGameIcon("single", 80);
        } else {
            icon = ImageResourceManager.createGameIcon("multi", 80);
        }
        
        JLabel iconLabel = new JLabel(new ImageIcon(icon));
        iconPanel.add(iconLabel);
        
        // Add components to card
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(iconPanel, BorderLayout.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        // Add mouse hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBorder(BorderFactory.createEmptyBorder(15, 15, 25, 25));
                mainFrame.repaint();
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
                mainFrame.repaint();
            }
        });
        
        return card;
    }

    /**
     * Show single player game selection screen
     */
    public void showSinglePlayerGameSelection() {
        // Clear main window content
        mainFrame.getContentPane().removeAll();

        // Create background panel
        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background image
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setOpaque(false);

        // Create title
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("Single Player Game",
                new Font("Arial", Font.BOLD, 36), UIEffectsUtil.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel);

        // Create game selection panel
        JPanel gameSelectionPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        gameSelectionPanel.setOpaque(false);
        gameSelectionPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        // Space invaders game card
        JPanel spaceInvadersCard = createGameCard("Space Invaders", 
                "<html>Classic arcade game, destroy aliens to protect Earth<br>Players press the P key to pause the game, press the P key again to unpause, press the esc key to exit the game, and the left and right keys control left and right movement</html>", 
                new Color(70, 130, 180));
        
        spaceInvadersCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startSpaceInvadersGame();
            }
        });

        // Brick breaker game card
        JPanel brickBreakerCard = createGameCard("Brick Breaker", 
                "<html>Classic casual game, control the paddle to bounce the ball and break bricks<br>Players press the P key to pause the game, press the P key again to unpause, press the esc key to exit the game, and the left and right keys control left and right movement</html>", 
                new Color(178, 34, 34));
        
        brickBreakerCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startBrickBreakerGame();
            }
        });

        gameSelectionPanel.add(spaceInvadersCard);
        gameSelectionPanel.add(brickBreakerCard);

        // Back button
        JButton backButton = UIEffectsUtil.createCartoonButton("Back", 150, 40, UIEffectsUtil.SECONDARY_COLOR);
        backButton.addActionListener(e -> showGameTypeSelection());
        AnimationManager.addButtonClickAnimation(backButton);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        bottomPanel.add(backButton);

        // Assemble main panel
        backgroundPanel.add(titlePanel, BorderLayout.NORTH);
        backgroundPanel.add(gameSelectionPanel, BorderLayout.CENTER);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Set main window content and display
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    /**
     * Create game card
     */
    private JPanel createGameCard(String gameName, String description, Color backgroundColor) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Card background
                GradientPaint gradient = new GradientPaint(
                        0, 0, backgroundColor, 
                        getWidth(), getHeight(), backgroundColor.darker());
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Card border
                g2d.setColor(backgroundColor.darker().darker());
                g2d.setStroke(new BasicStroke(3));
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 18, 18);
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Create game name label
        JLabel nameLabel = new JLabel(gameName, JLabel.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 24));
        nameLabel.setForeground(Color.WHITE);
        
        // Create game description label
        JLabel descLabel = new JLabel("<html><div style='text-align: center;'>" + description + "</div></html>", JLabel.CENTER);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        descLabel.setForeground(Color.WHITE);
        
        // Generate game icon
        BufferedImage icon = ImageResourceManager.createGameIcon(gameName, 80);
        JLabel iconLabel = new JLabel(new ImageIcon(icon));
        
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconPanel.setOpaque(false);
        iconPanel.add(iconLabel);
        
        // Assemble card
        card.add(nameLabel, BorderLayout.NORTH);
        card.add(iconPanel, BorderLayout.CENTER);
        card.add(descLabel, BorderLayout.SOUTH);
        
        // Add mouse hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBorder(BorderFactory.createEmptyBorder(15, 15, 25, 25));
                mainFrame.repaint();
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
                mainFrame.repaint();
            }
        });
        
        return card;
    }

    /**
     * Start Space Invaders game
     */
    private void startSpaceInvadersGame() {
        mainFrame.setVisible(false);
        SwingUtilities.invokeLater(() -> {
            new SpaceInvadersLauncher();
        });
    }

    /**
     * Start Brick Breaker game
     */
    private void startBrickBreakerGame() {
        mainFrame.setVisible(false);
        SwingUtilities.invokeLater(() -> {
            try {
                new BrickBreakerLauncher();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(mainFrame, 
                        "Failed to start Brick Breaker game: " + e.getMessage(), 
                        "Error", JOptionPane.ERROR_MESSAGE);
                mainFrame.setVisible(true);
            }
        });
    }

    /**
     * Start board game UI
     */
    private void showBoardGameUI() {
        mainFrame.setVisible(false);
        SwingUtilities.invokeLater(() -> {
            GameUI gameUI = new GameUI();
            gameUI.run();
        });
    }

    /**
     * Run main menu
     */
    public void run() {
        mainFrame.setVisible(true);
    }
}