package com.groupproject.game.ui;

import com.groupproject.game.ui.utils.AnimationManager;
import com.groupproject.game.ui.utils.ImageResourceManager;
import com.groupproject.game.ui.utils.UIEffectsUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * GameUI is the implementation class for the graphical interface.
 * Contains entry points for all game interfaces
 */
public class GameUI {
    // Game interface related constants
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final String GAME_TITLE = "Board Games";
    
    // Folder path
    private final String recordsFolder = "records";
    
    // Main window
    private JFrame mainFrame;
    
    // Current player information
    private String player1Name;
    private String player2Name;
    private int player1Score;
    private int player2Score;
    
    // Background image
    private Image backgroundImage;
    
    /**
     * Constructor, initialize UI
     */
    public GameUI() {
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
        setUIFont(new Font("微软雅黑", Font.PLAIN, 14));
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

        JPanel buttonPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 150));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        buttonPanel.add(buttonContentPanel, BorderLayout.CENTER);
        
        JButton startButton = UIEffectsUtil.createCartoonButton("Start Game", 150, 50, UIEffectsUtil.PRIMARY_COLOR);
        JButton exitButton = UIEffectsUtil.createCartoonButton("Exit Game", 150, 50, UIEffectsUtil.SECONDARY_COLOR);

        // 强制设置按钮的最大尺寸
        startButton.setMaximumSize(new Dimension(150, 50));
        exitButton.setMaximumSize(new Dimension(150, 50));

        // Add return button
        JButton returnButton = UIEffectsUtil.createCartoonButton("Return", 200, 50, new Color(120, 120, 120));
        
        // Add button animation effect
        AnimationManager.addButtonClickAnimation(startButton);
        AnimationManager.addButtonClickAnimation(exitButton);
        AnimationManager.addButtonClickAnimation(returnButton);
        
        startButton.addActionListener(e -> showPlayerNameInput());
        exitButton.addActionListener(e -> System.exit(0));
        returnButton.addActionListener(e -> returnToMainMenu());
        
        // Ensure buttons are centered
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        returnButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        buttonContentPanel.add(Box.createVerticalGlue());
        buttonContentPanel.add(startButton);
        buttonContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonContentPanel.add(returnButton);
        buttonContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonContentPanel.add(exitButton);
        buttonContentPanel.add(Box.createVerticalGlue());
        
        // Center button panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(buttonPanel);
        
        // Add to main panel
        startPanel.add(titlePanel, BorderLayout.NORTH);
        startPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Set main window content and show
        mainFrame.getContentPane().add(startPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        mainFrame.setVisible(true);
        
        // Add animation effect
        AnimationManager.addBounceAnimation(logoLabel, 20, 1000);
    }
    
    /**
     * Show player name input screen
     */
    private void showPlayerNameInput() {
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
        
        // Create player name input panel
        JPanel playerNameContentPanel = new JPanel();
        BoxLayout boxLayout = new BoxLayout(playerNameContentPanel, BoxLayout.Y_AXIS);
        playerNameContentPanel.setLayout(boxLayout);
        playerNameContentPanel.setOpaque(false);
        
        JPanel playerNamePanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 220));
        playerNamePanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        playerNamePanel.add(playerNameContentPanel, BorderLayout.CENTER);
        
        // Title
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("Please enter player name", 
                new Font("微软雅黑", Font.BOLD, 30), UIEffectsUtil.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));
        
        // Player 1 input area
        JPanel player1Panel = new JPanel();
        player1Panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        player1Panel.setOpaque(false);
        player1Panel.setMaximumSize(new Dimension(WINDOW_WIDTH, 70));
        
        // Generate random avatar
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(50, "Player1".hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        
        JLabel player1Label = new JLabel("Player1: ");
        player1Label.setFont(new Font("微软雅黑", Font.BOLD, 20));
        player1Label.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        
        JTextField player1Field = new JTextField(15);
        player1Field.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        player1Field.setText("Player1"); // Default name
        player1Field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIEffectsUtil.PRIMARY_COLOR, 2, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        player1Panel.add(avatar1Label);
        player1Panel.add(player1Label);
        player1Panel.add(player1Field);
        
        // Player 2 input area
        JPanel player2Panel = new JPanel();
        player2Panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        player2Panel.setOpaque(false);
        player2Panel.setMaximumSize(new Dimension(WINDOW_WIDTH, 70));
        
        // Generate random avatar
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(50, "Player2".hashCode());
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        
        JLabel player2Label = new JLabel("Player2: ");
        player2Label.setFont(new Font("微软雅黑", Font.BOLD, 20));
        player2Label.setForeground(UIEffectsUtil.SECONDARY_COLOR);
        
        JTextField player2Field = new JTextField(15);
        player2Field.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        player2Field.setText("Player2"); // Default name
        player2Field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIEffectsUtil.SECONDARY_COLOR, 2, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        player2Panel.add(avatar2Label);
        player2Panel.add(player2Label);
        player2Panel.add(player2Field);
        
        // Real-time update avatar
        player1Field.addCaretListener(e -> {
            String name = player1Field.getText().trim();
            if (!name.isEmpty()) {
                BufferedImage newAvatar = ImageResourceManager.createCartoonAvatar(50, name.hashCode());
                avatar1Label.setIcon(new ImageIcon(newAvatar));
            }
        });
        
        player2Field.addCaretListener(e -> {
            String name = player2Field.getText().trim();
            if (!name.isEmpty()) {
                BufferedImage newAvatar = ImageResourceManager.createCartoonAvatar(50, name.hashCode());
                avatar2Label.setIcon(new ImageIcon(newAvatar));
            }
        });
        
        // Button area
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        
        JButton confirmButton = UIEffectsUtil.createCartoonButton("Confirm", 150, 50, UIEffectsUtil.PRIMARY_COLOR);
        JButton backButton = UIEffectsUtil.createCartoonButton("Return", 150, 50, UIEffectsUtil.SECONDARY_COLOR);
        JButton returnMainButton = UIEffectsUtil.createCartoonButton("Return Main Menu", 200, 50, new Color(120, 120, 120));

        returnMainButton.setMaximumSize(new Dimension(200, 50));

        // Add button animation effect
        AnimationManager.addButtonClickAnimation(confirmButton);
        AnimationManager.addButtonClickAnimation(backButton);
        AnimationManager.addButtonClickAnimation(returnMainButton);
        
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player1Name = player1Field.getText().trim();
                player2Name = player2Field.getText().trim();
                
                // Check if name is empty
                if (player1Name.isEmpty() || player2Name.isEmpty()) {
                    JOptionPane.showMessageDialog(mainFrame, 
                            "Player name cannot be empty", 
                            "Input Error", 
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Load player history score
                loadPlayerScores();
                
                // Enter game selection screen
                showGameSelection();
            }
        });
        
        backButton.addActionListener(e -> showStartScreen());
        returnMainButton.addActionListener(e -> returnToMainMenu());
        
        buttonPanel.add(confirmButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(backButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(returnMainButton);
        
        // Assemble panel
        playerNameContentPanel.add(titleLabel);
        playerNameContentPanel.add(player1Panel);
        playerNameContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        playerNameContentPanel.add(player2Panel);
        playerNameContentPanel.add(buttonPanel);
        
        // Center input panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(playerNamePanel);
        
        // Add to background panel
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Set main window content and show
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // Add animation effect
        AnimationManager.addBounceAnimation(playerNamePanel, 10, 800);
    }
    
    /**
     * Load player history score
     */
    private void loadPlayerScores() {
        player1Score = loadPlayerRecord(player1Name);
        player2Score = loadPlayerRecord(player2Name);
    }
    
    /**
     * Read specified player name record
     */
    private int loadPlayerRecord(String playerName) {
        File file = new File(recordsFolder + File.separator + playerName + ".txt");
        int score = 0;
        
        try {
            if (file.exists()) {
                java.util.Scanner fileScanner = new java.util.Scanner(file);
                if (fileScanner.hasNextInt()) {
                    score = fileScanner.nextInt();
                }
                fileScanner.close();
            } else {
                // If file does not exist, create new file and write initial score 0
                java.io.PrintWriter writer = new java.io.PrintWriter(file);
                writer.println("0");
                writer.close();
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        
        return score;
    }
    
    /**
     * Save player score
     */
    private void savePlayerRecord(String playerName, int score) {
        File file = new File(recordsFolder + File.separator + playerName + ".txt");
        
        try {
            java.io.PrintWriter writer = new java.io.PrintWriter(file);
            writer.println(score);
            writer.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Show game selection screen
     */
    public void showGameSelection() {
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
        
        // Create title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("Select Game", 
                new Font("微软雅黑", Font.BOLD, 36), UIEffectsUtil.PRIMARY_COLOR);
        titlePanel.add(titleLabel);
        
        // Player information panel
        JPanel playerInfoPanel = UIEffectsUtil.createCartoonPanel(new GridLayout(1, 2, 20, 0), 
                new Color(255, 255, 255, 200));
        playerInfoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Player 1 information
        JPanel player1InfoPanel = new JPanel();
        player1InfoPanel.setOpaque(false);
        player1InfoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(40, player1Name.hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        
        JLabel player1NameLabel = new JLabel(player1Name);
        player1NameLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        player1NameLabel.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        
        JLabel player1ScoreLabel = new JLabel("Score: " + player1Score);
        player1ScoreLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        
        player1InfoPanel.add(avatar1Label);
        player1InfoPanel.add(player1NameLabel);
        player1InfoPanel.add(Box.createHorizontalStrut(10));
        player1InfoPanel.add(player1ScoreLabel);
        
        // Player 2 information
        JPanel player2InfoPanel = new JPanel();
        player2InfoPanel.setOpaque(false);
        player2InfoPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        
        JLabel player2ScoreLabel = new JLabel("Score: " + player2Score);
        player2ScoreLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        
        JLabel player2NameLabel = new JLabel(player2Name);
        player2NameLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        player2NameLabel.setForeground(UIEffectsUtil.SECONDARY_COLOR);
        
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(40, player2Name.hashCode());
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        
        player2InfoPanel.add(player2ScoreLabel);
        player2InfoPanel.add(Box.createHorizontalStrut(10));
        player2InfoPanel.add(player2NameLabel);
        player2InfoPanel.add(avatar2Label);
        
        playerInfoPanel.add(player1InfoPanel);
        playerInfoPanel.add(player2InfoPanel);
        
        // Game selection card panel
        JPanel gameCardsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        gameCardsPanel.setOpaque(false);
        gameCardsPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Gomoku game card
        JPanel gomokuCard = createGameCard("Gomoku", "Players take turns placing stones on the board, the first to get five in a row wins", 
                new Color(66, 135, 245, 220));
        gomokuCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startGame(1); // Start Gomoku game
            }
        });
        
        // Tic-Tac-Toe game card
        JPanel ticTacToeCard = createGameCard("Tic-Tac-Toe", "Place stones in a 3x3 grid, the first to get three in a row wins", 
                new Color(255, 99, 99, 220));
        ticTacToeCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startGame(2); // Start Tic-Tac-Toe game
            }
        });
        
        // Reversi game card
        JPanel reversiCard = createGameCard("Reversi", "Flip opponent stones to your color by surrounding them, the player with more stones wins", 
                new Color(46, 139, 87, 220));
        reversiCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startGame(3); // Start Reversi game
            }
        });
        
        gameCardsPanel.add(gomokuCard);
        gameCardsPanel.add(ticTacToeCard);
        gameCardsPanel.add(reversiCard);
        
        // Add return button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JButton backButton = UIEffectsUtil.createCartoonButton("Return", 150, 40, UIEffectsUtil.SECONDARY_COLOR);
        backButton.addActionListener(e -> returnToMainMenu());
        AnimationManager.addButtonClickAnimation(backButton);
        
        buttonPanel.add(backButton);
        
        // Assemble main panel
        backgroundPanel.add(titlePanel, BorderLayout.NORTH);
        backgroundPanel.add(playerInfoPanel, BorderLayout.NORTH);
        backgroundPanel.add(gameCardsPanel, BorderLayout.CENTER);
        backgroundPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Set main window content and show
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // Add animation effect
        AnimationManager.addBounceAnimation(titleLabel, 15, 800);
        
        // Add animation effect to game cards
        Timer timer = new Timer(200, null);
        final int[] cardIndex = {0};
        
        timer.addActionListener(e -> {
            if (cardIndex[0] < gameCardsPanel.getComponentCount()) {
                JPanel card = (JPanel) gameCardsPanel.getComponent(cardIndex[0]);
                AnimationManager.addBounceAnimation(card, 10, 500);
                cardIndex[0]++;
            } else {
                timer.stop();
            }
        });
        
        timer.start();
    }
    
    /**
     * Return main menu selection screen
     */
    private void returnToMainMenu() {
        // Close current window
        mainFrame.setVisible(false);
        
        // Create and show main menu UI
        SwingUtilities.invokeLater(() -> {
            com.groupproject.game.ui.MainMenuUI mainMenu = new com.groupproject.game.ui.MainMenuUI();
            mainMenu.run();
        });
    }
    
    /**
     * Create game card
     */
    private JPanel createGameCard(String gameName, String description, Color backgroundColor) {
        JPanel cardPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), backgroundColor);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        cardPanel.setPreferredSize(new Dimension(200, 300));
        cardPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Game title
        JLabel gameNameLabel = UIEffectsUtil.createCartoonTitle(gameName, 
                new Font("微软雅黑", Font.BOLD, 22), Color.WHITE);
        gameNameLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        // Game icon (can generate different icons based on game type)
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw different styles based on game type
                if (gameName.contains("Gomoku")) {
                    // Draw Gomoku icon
                    g2d.setColor(UIEffectsUtil.BOARD_COLOR);
                    g2d.fillRect(10, 10, getWidth() - 20, getHeight() - 20);
                    
                    // Draw board grid
                    UIEffectsUtil.drawCartoonGrid(g2d, 20, 20, 20, 5, 5);
                    
                    // Draw a few example stones
                    UIEffectsUtil.draw3DStone(g2d, 40, 40, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 60, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 80, 80, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 100, 100, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 40, 8, Color.WHITE);
                    UIEffectsUtil.draw3DStone(g2d, 80, 40, 8, Color.WHITE);
                } else if (gameName.contains("Tic-Tac-Toe")) {
                    // Draw Tic-Tac-Toe icon
                    g2d.setColor(UIEffectsUtil.BOARD_COLOR);
                    g2d.fillRect(10, 10, getWidth() - 20, getHeight() - 20);
                    
                    // Draw board grid
                    g2d.setColor(UIEffectsUtil.BOARD_GRID_COLOR);
                    g2d.setStroke(new BasicStroke(3f));
                    
                    int cellSize = (getWidth() - 40) / 3;
                    for (int i = 1; i < 3; i++) {
                        int pos = 20 + i * cellSize;
                        g2d.drawLine(pos, 20, pos, getHeight() - 20);
                        g2d.drawLine(20, pos, getWidth() - 20, pos);
                    }
                    
                    // Draw X and O
                    g2d.setColor(Color.BLACK);
                    g2d.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2d.drawLine(35, 35, 65, 65);
                    g2d.drawLine(65, 35, 35, 65);
                    
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(95, 35, 30, 30);
                    
                    g2d.setColor(Color.BLACK);
                    g2d.drawOval(35, 95, 30, 30);
                } else if (gameName.contains("Reversi")) {
                    // Draw Reversi icon
                    g2d.setColor(UIEffectsUtil.BOARD_COLOR);
                    g2d.fillRect(10, 10, getWidth() - 20, getHeight() - 20);
                    
                    // Draw board grid
                    UIEffectsUtil.drawCartoonGrid(g2d, 20, 20, 20, 6, 6);
                    
                    // Draw partial stones
                    UIEffectsUtil.draw3DStone(g2d, 40, 60, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 60, 8, Color.WHITE);
                    UIEffectsUtil.draw3DStone(g2d, 80, 60, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 80, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 40, 8, Color.WHITE);
                    UIEffectsUtil.draw3DStone(g2d, 80, 80, 8, Color.WHITE);
                }
            }
        };
        iconPanel.setPreferredSize(new Dimension(150, 150));
        iconPanel.setOpaque(false);
        
        // Game description
        JLabel descriptionLabel = new JLabel("<html><body style='width: 150px; text-align: center;'>" 
                + description + "</body></html>", JLabel.CENTER);
        descriptionLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        descriptionLabel.setForeground(Color.WHITE);
        
        // "Start Game" prompt
        JLabel startLabel = new JLabel("Click to start game", JLabel.CENTER);
        startLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        startLabel.setForeground(new Color(255, 255, 255, 200));
        startLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        // Add components to card
        cardPanel.add(gameNameLabel, BorderLayout.NORTH);
        cardPanel.add(iconPanel, BorderLayout.CENTER);
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setOpaque(false);
        southPanel.add(descriptionLabel, BorderLayout.CENTER);
        southPanel.add(startLabel, BorderLayout.SOUTH);
        
        cardPanel.add(southPanel, BorderLayout.SOUTH);
        
        return cardPanel;
    }
    
    /**
     * Start game
     * @param gameType Game type: 1-Gomoku, 2-Tic-Tac-Toe, 3-Reversi
     */
    private void startGame(int gameType) {
        // Record game start
        String gameRecord = "Game start: ";
        switch (gameType) {
            case 1:
                gameRecord += "Gomoku - ";
                break;
            case 2:
                gameRecord += "Tic-Tac-Toe - ";
                break;
            case 3:
                gameRecord += "Reversi - ";
                break;
        }
        gameRecord += player1Name + " vs " + player2Name;
        
        appendGameRecord(gameRecord);
        
        // Start corresponding game
        switch (gameType) {
            case 1:
                startGomokuGame();
                break;
            case 2:
                startNineTicTacToeGame();
                break;
            case 3:
                startReversiGame();
                break;
        }
    }
    
    /**
     * Start Gomoku game
     */
    private void startGomokuGame() {
        GomokuUI gomokuUI = new GomokuUI(mainFrame, player1Name, player2Name, 
                player1Score, player2Score, this);
        gomokuUI.show();
    }
    
    /**
     * Start Tic-Tac-Toe game
     */
    private void startNineTicTacToeGame() {
        NineTicTacToeUI nineTicTacToeUI = new NineTicTacToeUI(mainFrame, player1Name, player2Name, 
                player1Score, player2Score, this);
        nineTicTacToeUI.show();
    }
    
    /**
     * Start Reversi game
     */
    private void startReversiGame() {
        ReversiUI reversiUI = new ReversiUI(mainFrame, player1Name, player2Name, 
                player1Score, player2Score, this);
        reversiUI.show();
    }
    
    /**
     * Show game end score board
     * @param winner Winner: 0-Draw, 1-Player1 wins, 2-Player2 wins
     * @param gameType Game type: 1-Gomoku, 2-Tic-Tac-Toe, 3-Reversi
     */
    public void showScoreBoard(int winner, int gameType) {
        // Update player scores
        if (winner == 1) {
            player1Score += 2; // Win adds 2 points
            savePlayerRecord(player1Name, player1Score);
        } else if (winner == 2) {
            player2Score += 2; // Win adds 2 points
            savePlayerRecord(player2Name, player2Score);
        } else {
            player1Score += 1; // Draw adds 1 point each
            player2Score += 1;
            savePlayerRecord(player1Name, player1Score);
            savePlayerRecord(player2Name, player2Score);
        }
        
        // Record game result
        String gameResult = "Game end: ";
        switch (gameType) {
            case 1:
                gameResult += "Gomoku - ";
                break;
            case 2:
                gameResult += "Tic-Tac-Toe - ";
                break;
            case 3:
                gameResult += "Reversi - ";
                break;
        }
        
        if (winner == 0) {
            gameResult += "Draw";
        } else if (winner == 1) {
            gameResult += player1Name + " wins";
        } else {
            gameResult += player2Name + " wins";
        }
        
        appendGameRecord(gameResult);
        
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
        
        // Create result panel
        JPanel resultPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 220));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Game result title
        String titleText;
        Color titleColor;
        
        if (winner == 0) {
            titleText = "Game Draw";
            titleColor = new Color(150, 150, 150);
        } else if (winner == 1) {
            titleText = player1Name + " wins!";
            titleColor = UIEffectsUtil.PRIMARY_COLOR;
        } else {
            titleText = player2Name + " wins!";
            titleColor = UIEffectsUtil.SECONDARY_COLOR;
        }
        
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle(titleText, 
                new Font("微软雅黑", Font.BOLD, 36), titleColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Player scores panel
        JPanel scoresPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        scoresPanel.setOpaque(false);
        
        JPanel player1ScorePanel = createPlayerScorePanel(player1Name, player1Score);
        JPanel player2ScorePanel = createPlayerScorePanel(player2Name, player2Score);
        
        // Highlight winner
        if (winner == 1) {
            player1ScorePanel.setBorder(BorderFactory.createLineBorder(UIEffectsUtil.PRIMARY_COLOR, 3, true));
        } else if (winner == 2) {
            player2ScorePanel.setBorder(BorderFactory.createLineBorder(UIEffectsUtil.SECONDARY_COLOR, 3, true));
        }
        
        scoresPanel.add(player1ScorePanel);
        scoresPanel.add(player2ScorePanel);
        
        // Game icon
        String gameIcon = "";
        switch (gameType) {
            case 1:
                gameIcon = "Gomoku";
                break;
            case 2:
                gameIcon = "Tic-Tac-Toe";
                break;
            case 3:
                gameIcon = "Reversi";
                break;
        }
        
        JPanel iconPanel = new JPanel();
        iconPanel.setOpaque(false);
        iconPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        JLabel gameTypeLabel = new JLabel(gameIcon, JLabel.CENTER);
        gameTypeLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        gameTypeLabel.setForeground(new Color(80, 80, 80));
        iconPanel.add(gameTypeLabel);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JButton playAgainButton = UIEffectsUtil.createCartoonButton("Play Again", 150, 50, 
                UIEffectsUtil.PRIMARY_COLOR);
        JButton newGameButton = UIEffectsUtil.createCartoonButton("Select Other Game", 200, 50,
                new Color(95, 201, 74));
        newGameButton.setMaximumSize(new Dimension(200, 50));
        JButton exitButton = UIEffectsUtil.createCartoonButton("Exit Game", 150, 50, 
                UIEffectsUtil.SECONDARY_COLOR);
        
        // Add button animation effect
        AnimationManager.addButtonClickAnimation(playAgainButton);
        AnimationManager.addButtonClickAnimation(newGameButton);
        AnimationManager.addButtonClickAnimation(exitButton);
        
        playAgainButton.addActionListener(e -> startGame(gameType));
        newGameButton.addActionListener(e -> showGameSelection());
        exitButton.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(playAgainButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(newGameButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(exitButton);
        
        // Assemble panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        
        centerPanel.add(titleLabel);
        centerPanel.add(iconPanel);
        centerPanel.add(scoresPanel);
        centerPanel.add(buttonPanel);
        
        // Center content panel
        resultPanel.add(centerPanel, BorderLayout.CENTER);
        
        // Center result panel
        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.setOpaque(false);
        wrapperPanel.add(resultPanel);
        
        backgroundPanel.add(wrapperPanel, BorderLayout.CENTER);
        
        // Set main window content and show
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // Add animation effect
        AnimationManager.addBounceAnimation(titleLabel, 20, 1000);
        
        // Add winner highlight animation effect
        if (winner == 1) {
            AnimationManager.addBounceAnimation(player1ScorePanel, 10, 800);
        } else if (winner == 2) {
            AnimationManager.addBounceAnimation(player2ScorePanel, 10, 800);
        }
    }
    
    /**
     * Create player scores panel
     */
    private JPanel createPlayerScorePanel(String playerName, int score) {
        JPanel panel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(240, 248, 255, 200));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Player avatar
        BufferedImage avatar = ImageResourceManager.createCartoonAvatar(80, playerName.hashCode());
        JLabel avatarLabel = new JLabel(new ImageIcon(avatar));
        avatarLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Player name
        JLabel nameLabel = new JLabel(playerName, JLabel.CENTER);
        nameLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        nameLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        
        // Player score
        JLabel scoreLabel = new JLabel("Score: " + score, JLabel.CENTER);
        scoreLabel.setFont(new Font("微软雅黑", Font.BOLD, 22));
        scoreLabel.setForeground(new Color(66, 135, 245));
        
        // Assemble panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        
        avatarLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        centerPanel.add(avatarLabel);
        centerPanel.add(nameLabel);
        centerPanel.add(scoreLabel);
        
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Append game record
     */
    private void appendGameRecord(String record) {
        try {
            java.io.FileWriter writer = new java.io.FileWriter(
                    recordsFolder + File.separator + "game_history.txt", true);
            java.io.PrintWriter pw = new java.io.PrintWriter(writer);
            
            // Add timestamp
            java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = dateFormat.format(new java.util.Date());
            
            pw.println("[" + timestamp + "] " + record);
            pw.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Run UI
     */
    public void run() {
        mainFrame.setVisible(true);
    }
} 