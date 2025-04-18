package com.groupproject.game.ui;

import com.groupproject.game.boardgames.boardgame.GomokuGame;
import com.groupproject.game.boardgames.board.GomokuBoard;
import com.groupproject.game.boardgames.move.BoardGameMove;
import com.groupproject.game.player.Player;
import com.groupproject.game.ui.utils.AnimationManager;
import com.groupproject.game.ui.utils.ImageResourceManager;
import com.groupproject.game.ui.utils.UIEffectsUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

/**
 * Gomoku game interface
 */
public class GomokuUI {
    // Board size
    private static final int BOARD_SIZE = 15;
    private static final int CELL_SIZE = 35;
    private static final int BOARD_MARGIN = 20;
    private static final int TOTAL_SIZE = BOARD_SIZE * CELL_SIZE + 2 * BOARD_MARGIN;
    
    // Stone colors
    private static final Color BLACK_STONE = new Color(0, 0, 0);
    private static final Color WHITE_STONE = new Color(255, 255, 255);
    
    // UI components
    private JFrame mainFrame;
    private JPanel boardPanel;
    private JLabel statusLabel;
    private JLabel player1Label;
    private JLabel player2Label;
    private JButton surrenderButton;
    private JButton exitButton;
    
    // Game data
    private GomokuGame game;
    private String player1Name;
    private String player2Name;
    private int player1Score;
    private int player2Score;
    private GameUI parentUI;
    
    // Board background image
    private BufferedImage boardBackground;
    
    // Stone images
    private BufferedImage blackStoneImage;
    private BufferedImage whiteStoneImage;
    
    // Last move position
    private int lastMoveRow = -1;
    private int lastMoveCol = -1;
    
    /**
     * Constructor
     */
    public GomokuUI(JFrame mainFrame, String player1Name, String player2Name, 
                   int player1Score, int player2Score, GameUI parentUI) {
        this.mainFrame = mainFrame;
        this.player1Name = player1Name;
        this.player2Name = player2Name;
        this.player1Score = player1Score;
        this.player2Score = player2Score;
        this.parentUI = parentUI;
        
        // Prepare resources
        prepareResources();
        
        // Initialize game
        initializeGame();
    }
    
    /**
     * Prepare game resources
     */
    private void prepareResources() {
        // Create board background
        boardBackground = ImageResourceManager.createBoardBackground(TOTAL_SIZE, TOTAL_SIZE);
        
        // Create stone images
        blackStoneImage = ImageResourceManager.createStoneImage(BLACK_STONE, CELL_SIZE - 4);
        whiteStoneImage = ImageResourceManager.createStoneImage(WHITE_STONE, CELL_SIZE - 4);
    }
    
    /**
     * Initialize game
     */
    private void initializeGame() {
        // Create game instance
        game = new GomokuGame();
        
        // Set players
        Player player1 = new Player(player1Name, 'O', 1);
        Player player2 = new Player(player2Name, 'X', 2);
        
        game.getPlayers().set(0, player1);
        game.getPlayers().set(1, player2);
        
        // Initialize board
        game.initializeBoard();
    }
    
    /**
     * Display game interface
     */
    public void show() {
        // Clear main window content
        mainFrame.getContentPane().removeAll();
        
        // Create game panel
        JPanel gamePanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Create gradient background
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(180, 225, 255),
                        getWidth(), getHeight(), new Color(120, 180, 240)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        
        // Create title panel
        JPanel titlePanel = UIEffectsUtil.createCartoonPanel(new FlowLayout(FlowLayout.CENTER), 
                UIEffectsUtil.PRIMARY_COLOR);
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("Gomoku", 
                new Font("Arial", Font.BOLD, 24), Color.WHITE);
        titlePanel.add(titleLabel);
        
        // Create info panel
        JPanel infoPanel = UIEffectsUtil.createCartoonPanel(new GridLayout(6, 1, 0, 10), 
                new Color(255, 255, 255, 220));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        infoPanel.setPreferredSize(new Dimension(200, TOTAL_SIZE));
        
        // Create player avatars
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(60, player1Name.hashCode());
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(60, player2Name.hashCode());
        
        // Player 1 info panel
        JPanel player1InfoPanel = new JPanel(new BorderLayout());
        player1InfoPanel.setOpaque(false);
        
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        avatar1Label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        JPanel player1TextPanel = new JPanel(new GridLayout(2, 1));
        player1TextPanel.setOpaque(false);
        
        player1Label = new JLabel(player1Name);
        player1Label.setFont(new Font("Arial", Font.BOLD, 16));
        player1Label.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        
        JLabel player1IconLabel = new JLabel("Black");
        player1IconLabel.setIcon(new ImageIcon(blackStoneImage));
        player1IconLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        player1TextPanel.add(player1Label);
        player1TextPanel.add(player1IconLabel);
        
        player1InfoPanel.add(avatar1Label, BorderLayout.WEST);
        player1InfoPanel.add(player1TextPanel, BorderLayout.CENTER);
        
        // Player 2 info panel
        JPanel player2InfoPanel = new JPanel(new BorderLayout());
        player2InfoPanel.setOpaque(false);
        
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        avatar2Label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        JPanel player2TextPanel = new JPanel(new GridLayout(2, 1));
        player2TextPanel.setOpaque(false);
        
        player2Label = new JLabel(player2Name);
        player2Label.setFont(new Font("Arial", Font.BOLD, 16));
        player2Label.setForeground(UIEffectsUtil.SECONDARY_COLOR);
        
        JLabel player2IconLabel = new JLabel("White");
        player2IconLabel.setIcon(new ImageIcon(whiteStoneImage));
        player2IconLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        player2TextPanel.add(player2Label);
        player2TextPanel.add(player2IconLabel);
        
        player2InfoPanel.add(avatar2Label, BorderLayout.WEST);
        player2InfoPanel.add(player2TextPanel, BorderLayout.CENTER);
        
        // Game status
        JPanel statusPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(240, 248, 255));
        statusLabel = new JLabel("Please select first player");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        statusPanel.add(statusLabel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 1, 0, 10));
        buttonPanel.setOpaque(false);
        
        surrenderButton = UIEffectsUtil.createCartoonButton("Surrender", 150, 40, UIEffectsUtil.SECONDARY_COLOR);
        surrenderButton.setEnabled(false);
        surrenderButton.addActionListener(e -> handleSurrender());
        
        exitButton = UIEffectsUtil.createCartoonButton("Exit Game", 150, 40, new Color(100, 100, 100));
        exitButton.addActionListener(e -> parentUI.showGameSelection());
        
        // Add button animation effect
        AnimationManager.addButtonClickAnimation(surrenderButton);
        AnimationManager.addButtonClickAnimation(exitButton);
        
        buttonPanel.add(surrenderButton);
        buttonPanel.add(exitButton);
        
        // Instruction panel
        JPanel instructionPanel = new JPanel();
        instructionPanel.setOpaque(false);
        JLabel instructionLabel = new JLabel("<html><body><p style='text-align:center'>Game Rules:<br>" +
                "Take turns to place stones<br>First to form a line of 5 wins</p></body></html>");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        instructionPanel.add(instructionLabel);
        
        // Add to info panel
        infoPanel.add(player1InfoPanel);
        infoPanel.add(player2InfoPanel);
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(statusPanel);
        infoPanel.add(buttonPanel);
        infoPanel.add(instructionPanel);
        
        // Create board panel
        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
                drawStones(g);
                
                // Highlight last move position
                if (lastMoveRow >= 0 && lastMoveCol >= 0) {
                    highlightLastMove(g, lastMoveRow, lastMoveCol);
                }
            }
        };
        boardPanel.setPreferredSize(new Dimension(TOTAL_SIZE, TOTAL_SIZE));
        boardPanel.setBackground(new Color(220, 179, 92)); // Board base color
        
        // Add mouse events
        boardPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Wait for player to select first player
                if (game.getCurrentPlayerIndex() == -1) {
                    return;
                }
                
                // Calculate board position
                int row = (e.getY() - BOARD_MARGIN + CELL_SIZE / 2) / CELL_SIZE;
                int col = (e.getX() - BOARD_MARGIN + CELL_SIZE / 2) / CELL_SIZE;
                
                // Check if position is valid
                if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
                    makeMove(row, col);
                }
            }
        });
        
        // Add board border effect
        JPanel boardContainerPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(180, 140, 80));
        boardContainerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        boardContainerPanel.add(boardPanel, BorderLayout.CENTER);
        
        // Show first player dialog
        showFirstPlayerDialog();
        
        // Assemble game panel
        gamePanel.add(titlePanel, BorderLayout.NORTH);
        gamePanel.add(boardContainerPanel, BorderLayout.CENTER);
        gamePanel.add(infoPanel, BorderLayout.EAST);
        
        // Set main window content and display
        mainFrame.getContentPane().add(gamePanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // Add animation effect
        AnimationManager.addBounceAnimation(titleLabel, 15, 800);
        AnimationManager.addBounceAnimation(boardContainerPanel, 5, 500);
    }
    
    /**
     * Show first player dialog
     */
    private void showFirstPlayerDialog() {
        JPanel dialogPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 240));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel questionLabel = UIEffectsUtil.createCartoonTitle("Select First Player", 
                new Font("Arial", Font.BOLD, 20), UIEffectsUtil.PRIMARY_COLOR);
        questionLabel.setHorizontalAlignment(JLabel.CENTER);
        questionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setOpaque(false);
        
        // Player 1 button
        JPanel player1ButtonPanel = new JPanel(new BorderLayout());
        player1ButtonPanel.setOpaque(false);
        
        JButton player1Button = UIEffectsUtil.createCartoonButton(player1Name, 120, 40, UIEffectsUtil.PRIMARY_COLOR);
        AnimationManager.addButtonClickAnimation(player1Button);
        player1Button.addActionListener(e -> {
            game.setCurrentPlayerIndex(0);
            updatePlayerLabels();
            statusLabel.setText("Turn: " + player1Name + " (Black)");
            surrenderButton.setEnabled(true);
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
        });
        
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(40, player1Name.hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        avatar1Label.setHorizontalAlignment(JLabel.CENTER);
        
        player1ButtonPanel.add(avatar1Label, BorderLayout.NORTH);
        player1ButtonPanel.add(player1Button, BorderLayout.CENTER);
        
        // Player 2 button
        JPanel player2ButtonPanel = new JPanel(new BorderLayout());
        player2ButtonPanel.setOpaque(false);
        
        JButton player2Button = UIEffectsUtil.createCartoonButton(player2Name, 120, 40, UIEffectsUtil.SECONDARY_COLOR);
        AnimationManager.addButtonClickAnimation(player2Button);
        player2Button.addActionListener(e -> {
            game.setCurrentPlayerIndex(1);
            updatePlayerLabels();
            statusLabel.setText("Turn: " + player2Name + " (White)");
            surrenderButton.setEnabled(true);
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
        });
        
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(40, player2Name.hashCode());
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        avatar2Label.setHorizontalAlignment(JLabel.CENTER);
        
        player2ButtonPanel.add(avatar2Label, BorderLayout.NORTH);
        player2ButtonPanel.add(player2Button, BorderLayout.CENTER);
        
        buttonPanel.add(player1ButtonPanel);
        buttonPanel.add(player2ButtonPanel);
        
        dialogPanel.add(questionLabel, BorderLayout.NORTH);
        dialogPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // Create dialog
        JDialog dialog = new JDialog(mainFrame, "Select First Player", true);
        dialog.setContentPane(dialogPanel);
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(mainFrame);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        // Show dialog and add animation effect
        dialog.setVisible(true);
    }
    
    /**
     * Update player label status
     */
    private void updatePlayerLabels() {
        int currentPlayer = game.getCurrentPlayerIndex();
        
        player1Label.setBorder(currentPlayer == 0 ? 
                BorderFactory.createLineBorder(UIEffectsUtil.PRIMARY_COLOR, 2, true) : null);
        player1Label.setFont(new Font("Arial", currentPlayer == 0 ? Font.BOLD : Font.PLAIN, 16));
        
        player2Label.setBorder(currentPlayer == 1 ? 
                BorderFactory.createLineBorder(UIEffectsUtil.SECONDARY_COLOR, 2, true) : null);
        player2Label.setFont(new Font("Arial", currentPlayer == 1 ? Font.BOLD : Font.PLAIN, 16));
    }
    
    /**
     * Handle move
     */
    private void makeMove(int row, int col) {
        // Check if it's a valid move
        if (!((GomokuBoard)game.getBoard()).isCellEmpty(row, col)) {
            return; // Position is occupied
        }
        
        // Current player
        int currentPlayerIndex = game.getCurrentPlayerIndex();
        Player currentPlayer = game.getPlayers().get(currentPlayerIndex);
        
        // Create move object
        BoardGameMove move = new BoardGameMove(row, col);
        
        // Execute move
        game.makeMove(move);
        
        // Record last move position
        lastMoveRow = row;
        lastMoveCol = col;
        
        // Add move animation - but don't redraw screen immediately
        int stoneX = BOARD_MARGIN + col * CELL_SIZE;
        int stoneY = BOARD_MARGIN + row * CELL_SIZE;
        Color stoneColor = (currentPlayerIndex == 0) ? BLACK_STONE : WHITE_STONE;
        
        // Use TimerTask instead of direct drawing to avoid flicker
        boardPanel.repaint();
        
        // Check if any player wins, use checkWinCondition method instead of checkWinner
        if (game.checkWinCondition(game.getBoard(), move)) {
            gameOver(currentPlayerIndex + 1); // Current player wins
            return;
        }
        
        // Check for draw
        if (game.checkDrawCondition(game.getBoard())) {
            gameOver(0); // Draw
            return;
        }
        
        // Switch player
        game.switchRound();
        updatePlayerLabels();
        
        // Update status label
        String currentPlayerName = game.getCurrentPlayer().getName();
        String stoneColorName = game.getCurrentPlayerIndex() == 0 ? "Black" : "White";
        statusLabel.setText("Turn: " + currentPlayerName + " (" + stoneColorName + ")");
    }
    
    /**
     * Handle surrender
     */
    private void handleSurrender() {
        int currentPlayerIndex = game.getCurrentPlayerIndex();
        int winner = (currentPlayerIndex == 0) ? 2 : 1; // Opponent wins
        
        gameOver(winner);
    }
    
    /**
     * Game over
     */
    private void gameOver(int winner) {
        // Show game result
        String winnerName = (winner == 1) ? player1Name : player2Name;
        JPanel dialogPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 240));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel resultLabel = UIEffectsUtil.createCartoonTitle(winnerName + " Wins!", 
                new Font("Arial", Font.BOLD, 24), 
                (winner == 1) ? UIEffectsUtil.PRIMARY_COLOR : UIEffectsUtil.SECONDARY_COLOR);
        resultLabel.setHorizontalAlignment(JLabel.CENTER);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        
        JButton okButton = UIEffectsUtil.createCartoonButton("OK", 100, 40, UIEffectsUtil.PRIMARY_COLOR);
        AnimationManager.addButtonClickAnimation(okButton);
        
        okButton.addActionListener(e -> {
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
            // Show score panel
            parentUI.showScoreBoard(winner, 1);
        });
        
        buttonPanel.add(okButton);
        
        dialogPanel.add(resultLabel, BorderLayout.CENTER);
        dialogPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Create dialog
        JDialog dialog = new JDialog(mainFrame, "Game Over", true);
        dialog.setContentPane(dialogPanel);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(mainFrame);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // Show dialog
        dialog.setVisible(true);
    }
    
    /**
     * Draw board
     */
    private void drawBoard(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw background
        g2d.drawImage(boardBackground, 0, 0, null);
        
        // Set line color and width
        g2d.setColor(UIEffectsUtil.BOARD_GRID_COLOR);
        g2d.setStroke(new BasicStroke(1.5f));
        
        // Draw board grid
        for (int i = 0; i < BOARD_SIZE; i++) {
            // Horizontal line
            g2d.drawLine(BOARD_MARGIN, BOARD_MARGIN + i * CELL_SIZE, 
                    BOARD_MARGIN + (BOARD_SIZE - 1) * CELL_SIZE, BOARD_MARGIN + i * CELL_SIZE);
            
            // Vertical line
            g2d.drawLine(BOARD_MARGIN + i * CELL_SIZE, BOARD_MARGIN, 
                    BOARD_MARGIN + i * CELL_SIZE, BOARD_MARGIN + (BOARD_SIZE - 1) * CELL_SIZE);
        }
        
        // Draw center and star positions
        int[] starPoints = {3, 7, 11}; // Star position coordinates
        g2d.setColor(UIEffectsUtil.BOARD_GRID_COLOR.darker());
        
        for (int i : starPoints) {
            for (int j : starPoints) {
                // Center position
                if (i == 7 && j == 7) {
                    g2d.fillOval(BOARD_MARGIN + i * CELL_SIZE - 4, BOARD_MARGIN + j * CELL_SIZE - 4, 8, 8);
                } else {
                    g2d.fillOval(BOARD_MARGIN + i * CELL_SIZE - 3, BOARD_MARGIN + j * CELL_SIZE - 3, 6, 6);
                }
            }
        }
    }
    
    /**
     * Draw stones
     */
    private void drawStones(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Get current board state
        GomokuBoard gomokuBoard = (GomokuBoard) game.getBoard();
        int[][] boardState = gomokuBoard.getInternalBoard();
        
        // Loop through board to draw stones
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int cellValue = boardState[row][col];
                if (cellValue == 0) {
                    continue; // Empty position
                }
                
                // Calculate stone position
                int x = BOARD_MARGIN + col * CELL_SIZE - (CELL_SIZE - 4) / 2;
                int y = BOARD_MARGIN + row * CELL_SIZE - (CELL_SIZE - 4) / 2;
                
                // Draw according to stone type
                if (cellValue == 1) { // Black stone
                    g2d.drawImage(blackStoneImage, x, y, null);
                } else if (cellValue == 2) { // White stone
                    g2d.drawImage(whiteStoneImage, x, y, null);
                }
            }
        }
    }
    
    /**
     * Highlight last move
     */
    private void highlightLastMove(Graphics g, int row, int col) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Calculate position
        int x = BOARD_MARGIN + col * CELL_SIZE;
        int y = BOARD_MARGIN + row * CELL_SIZE;
        
        // Draw highlight marker
        g2d.setColor(new Color(255, 0, 0, 150));
        g2d.setStroke(new BasicStroke(2f));
        g2d.drawRect(x - CELL_SIZE / 2 + 2, y - CELL_SIZE / 2 + 2, CELL_SIZE - 4, CELL_SIZE - 4);
    }
} 