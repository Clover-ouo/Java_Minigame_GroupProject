package com.groupproject.game.ui;

import com.groupproject.game.boardgames.boardgame.NineTicTacToeGame;
import com.groupproject.game.boardgames.move.NineTicTacToeMove;
import com.groupproject.game.player.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * 九宫格井字棋游戏界面
 */
public class NineTicTacToeUI {
    // 棋盘尺寸常量
    private static final int BOARD_SIZE = 3; // 3x3的格子
    private static final int CELL_SIZE = 40; // 每个小格子的大小
    private static final int GAP_SIZE = 10; // 每个大格子之间的间隔
    private static final int BOARD_MARGIN = 20; // 棋盘边缘的间距
    private static final int TOTAL_SIZE = BOARD_SIZE * (BOARD_SIZE * CELL_SIZE + 2 * GAP_SIZE) + 2 * BOARD_MARGIN;
    
    // 棋子颜色
    private static final Color PLAYER1_COLOR = new Color(66, 135, 245); // 蓝色
    private static final Color PLAYER2_COLOR = new Color(255, 99, 99); // 红色
    
    // 界面组件
    private JFrame mainFrame;
    private JPanel boardPanel;
    private JLabel statusLabel;
    private JLabel player1Label;
    private JLabel player2Label;
    private JButton surrenderButton;
    private JButton exitButton;
    
    // 游戏数据
    private NineTicTacToeGame game;
    private String player1Name;
    private String player2Name;
    private int player1Score;
    private int player2Score;
    private GameUI parentUI;
    
    // 当前必须下棋的棋盘位置提示
    private int requiredGlobalRow = -1;
    private int requiredGlobalCol = -1;
    
    /**
     * 构造函数
     */
    public NineTicTacToeUI(JFrame mainFrame, String player1Name, String player2Name, 
                          int player1Score, int player2Score, GameUI parentUI) {
        this.mainFrame = mainFrame;
        this.player1Name = player1Name;
        this.player2Name = player2Name;
        this.player1Score = player1Score;
        this.player2Score = player2Score;
        this.parentUI = parentUI;
        
        // 初始化游戏
        initializeGame();
    }
    
    /**
     * 初始化游戏
     */
    private void initializeGame() {
        // 创建游戏实例
        game = new NineTicTacToeGame();
        
        // 设置玩家
        Player player1 = new Player(player1Name, 'O', 1);
        Player player2 = new Player(player2Name, 'X', 2);
        
        game.getPlayers().set(0, player1);
        game.getPlayers().set(1, player2);
        
        // 初始化棋盘
        game.initializeBoard();
    }
    
    /**
     * 显示游戏界面
     */
    public void show() {
        // 清空主窗口内容
        mainFrame.getContentPane().removeAll();
        
        // 创建游戏面板
        JPanel gamePanel = new JPanel(new BorderLayout());
        gamePanel.setBackground(new Color(240, 240, 240));
        
        // 创建标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(66, 135, 245));
        JLabel titleLabel = new JLabel("Nine Tic-Tac-Toe");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        // 创建信息面板
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(4, 1, 0, 10));
        infoPanel.setBackground(new Color(240, 240, 240));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 玩家信息
        player1Label = new JLabel(player1Name + " (O)");
        player1Label.setFont(new Font("Arial", Font.BOLD, 16));
        player1Label.setForeground(PLAYER1_COLOR);
        player1Label.setBorder(BorderFactory.createLineBorder(PLAYER1_COLOR, 2));
        
        player2Label = new JLabel(player2Name + " (X)");
        player2Label.setFont(new Font("Arial", Font.BOLD, 16));
        player2Label.setForeground(PLAYER2_COLOR);
        
        // 游戏状态
        statusLabel = new JLabel("Please select first player");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        surrenderButton = new JButton("Surrender");
        surrenderButton.setEnabled(false);
        surrenderButton.addActionListener(e -> handleSurrender());
        
        exitButton = new JButton("Exit Game");
        exitButton.addActionListener(e -> parentUI.showGameSelection());
        
        buttonPanel.add(surrenderButton);
        buttonPanel.add(exitButton);
        
        infoPanel.add(player1Label);
        infoPanel.add(player2Label);
        infoPanel.add(statusLabel);
        infoPanel.add(buttonPanel);
        
        // 创建棋盘面板
        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
                drawMoves(g);
            }
        };
        boardPanel.setPreferredSize(new Dimension(TOTAL_SIZE, TOTAL_SIZE));
        boardPanel.setBackground(new Color(240, 240, 240));
        
        // 添加鼠标事件
        boardPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // 等待玩家选择先手
                if (game.getCurrentPlayerIndex() == -1) {
                    return;
                }
                
                // 计算点击的棋盘位置
                int x = e.getX() - BOARD_MARGIN;
                int y = e.getY() - BOARD_MARGIN;
                
                // 计算点击的全局棋盘位置
                int globalBoardSize = BOARD_SIZE * CELL_SIZE + 2 * GAP_SIZE;
                int globalRow = y / globalBoardSize;
                int globalCol = x / globalBoardSize;
                
                // 计算点击的本地棋盘位置
                int localX = x % globalBoardSize;
                int localY = y % globalBoardSize;
                
                // 排除点击在间隙
                if (localX >= BOARD_SIZE * CELL_SIZE || localY >= BOARD_SIZE * CELL_SIZE) {
                    return;
                }
                
                int localRow = localY / CELL_SIZE;
                int localCol = localX / CELL_SIZE;
                
                // 检查必须下棋的棋盘
                if (requiredGlobalRow != -1 && requiredGlobalCol != -1) {
                    if (globalRow != requiredGlobalRow || globalCol != requiredGlobalCol) {
                        JOptionPane.showMessageDialog(
                                mainFrame,
                                "You must place on the specified board!",
                                "Warning",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
                
                // 尝试下棋
                makeMove(globalRow, globalCol, localRow, localCol);
            }
        });
        
        // 显示先手选择对话框
        showFirstPlayerDialog();
        
        // 组装游戏面板
        gamePanel.add(titlePanel, BorderLayout.NORTH);
        gamePanel.add(boardPanel, BorderLayout.CENTER);
        gamePanel.add(infoPanel, BorderLayout.EAST);
        
        // 设置主窗口内容并显示
        mainFrame.getContentPane().add(gamePanel);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
    
    /**
     * 显示先手选择对话框
     */
    private void showFirstPlayerDialog() {
        Object[] options = {player1Name, player2Name};
        int choice = JOptionPane.showOptionDialog(
                mainFrame,
                "Please select first player",
                "Select First Player",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
        
        // 设置先手玩家
        if (choice == JOptionPane.YES_OPTION || choice == JOptionPane.CLOSED_OPTION) {
            game.setCurrentPlayerIndex(0);
            updatePlayerLabels();
            statusLabel.setText("Turn: " + player1Name + " (O)");
        } else {
            game.setCurrentPlayerIndex(1);
            updatePlayerLabels();
            statusLabel.setText("Turn: " + player2Name + " (X)");
        }
        
        // 启用认输按钮
        surrenderButton.setEnabled(true);
    }
    
    /**
     * 更新玩家标签样式以指示当前玩家
     */
    private void updatePlayerLabels() {
        if (game.getCurrentPlayerIndex() == 0) {
            player1Label.setBorder(BorderFactory.createLineBorder(PLAYER1_COLOR, 2));
            player2Label.setBorder(null);
        } else {
            player1Label.setBorder(null);
            player2Label.setBorder(BorderFactory.createLineBorder(PLAYER2_COLOR, 2));
        }
    }
    
    /**
     * 处理玩家落子
     */
    private void makeMove(int globalRow, int globalCol, int localRow, int localCol) {
        NineTicTacToeMove move = new NineTicTacToeMove(globalRow, globalCol, localRow, localCol);
        
        // 检查移动是否有效
        if (game.isValidMove(move)) {
            // 执行移动
            game.makeMove(move);
            
            // 获取下一步必须下棋的位置
            requiredGlobalRow = game.getNextGlobalRow();
            requiredGlobalCol = game.getNextGlobalCol();
            
            // 重绘棋盘
            boardPanel.repaint();
            
            // 检查胜利条件
            if (game.checkWinCondition(game.getBoard(), move)) {
                // 游戏结束，显示胜利信息
                int winner = game.getCurrentPlayerIndex() == 0 ? 1 : 2;
                String winnerName = winner == 1 ? player1Name : player2Name;
                JOptionPane.showMessageDialog(
                        mainFrame,
                        winnerName + " wins!",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);
                
                // 显示分数统计界面
                parentUI.showScoreBoard(winner, 2);
            } 
            // 检查平局条件
            else if (game.checkDrawCondition(game.getBoard())) {
                JOptionPane.showMessageDialog(
                        mainFrame,
                        "Draw!",
                        "Game Over",
                        JOptionPane.INFORMATION_MESSAGE);
                
                // 显示分数统计界面（平局）
                parentUI.showScoreBoard(0, 2);
            } 
            // 切换玩家
            else {
                game.switchRound();
                updatePlayerLabels();
                
                String currentPlayerName = game.getCurrentPlayerIndex() == 0 ? player1Name : player2Name;
                String symbol = game.getCurrentPlayerIndex() == 0 ? "O" : "X";
                
                if (requiredGlobalRow == -1 && requiredGlobalCol == -1) {
                    statusLabel.setText("Turn: " + currentPlayerName + " (" + symbol + "), can place on any board");
                } else {
                    statusLabel.setText("Turn: " + currentPlayerName + " (" + symbol + "), must place on board [" 
                            + requiredGlobalRow + "," + requiredGlobalCol + "]");
                }
            }
        } else {
            // 无效移动提示
            JOptionPane.showMessageDialog(
                    mainFrame,
                    "Invalid move!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * 处理认输
     */
    private void handleSurrender() {
        int currentPlayer = game.getCurrentPlayerIndex();
        int winner = currentPlayer == 0 ? 2 : 1;
        String winnerName = winner == 1 ? player1Name : player2Name;
        
        int confirm = JOptionPane.showConfirmDialog(
                mainFrame,
                "Are you sure you want to surrender?",
                "Surrender Confirmation",
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(
                    mainFrame,
                    winnerName + " wins!",
                    "Game Over",
                    JOptionPane.INFORMATION_MESSAGE);
            
            // 显示分数统计界面
            parentUI.showScoreBoard(winner, 2);
        }
    }
    
    /**
     * 绘制棋盘
     */
    private void drawBoard(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 设置线条颜色和粗细
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2.0f));
        
        int globalBoardSize = BOARD_SIZE * CELL_SIZE;
        
        // 绘制每个全局棋盘
        for (int globalRow = 0; globalRow < BOARD_SIZE; globalRow++) {
            for (int globalCol = 0; globalCol < BOARD_SIZE; globalCol++) {
                // 计算全局棋盘的位置
                int gx = BOARD_MARGIN + globalCol * (globalBoardSize + 2 * GAP_SIZE);
                int gy = BOARD_MARGIN + globalRow * (globalBoardSize + 2 * GAP_SIZE);
                
                // 绘制全局棋盘的背景
                g2d.setColor(new Color(230, 230, 230));
                g2d.fillRect(gx, gy, globalBoardSize, globalBoardSize);
                
                // 高亮显示必须下棋的棋盘
                if (requiredGlobalRow == globalRow && requiredGlobalCol == globalCol) {
                    g2d.setColor(new Color(255, 255, 150, 100));
                    g2d.fillRect(gx, gy, globalBoardSize, globalBoardSize);
                }
                
                // 绘制全局棋盘的边框
                g2d.setColor(Color.BLACK);
                g2d.drawRect(gx, gy, globalBoardSize, globalBoardSize);
                
                // 绘制本地棋盘的格子
                g2d.setStroke(new BasicStroke(1.0f));
                for (int i = 1; i < BOARD_SIZE; i++) {
                    // 横线
                    g2d.drawLine(
                            gx, 
                            gy + i * CELL_SIZE, 
                            gx + globalBoardSize, 
                            gy + i * CELL_SIZE);
                    
                    // 竖线
                    g2d.drawLine(
                            gx + i * CELL_SIZE, 
                            gy, 
                            gx + i * CELL_SIZE, 
                            gy + globalBoardSize);
                }
                g2d.setStroke(new BasicStroke(2.0f));
                
                // 检查并显示小棋盘的获胜状态
                char winner = game.getSmallBoardWinner(globalRow, globalCol);
                if (winner != ' ') {
                    drawSmallBoardWinner(g2d, gx, gy, globalBoardSize, winner);
                }
            }
        }
    }
    
    /**
     * 绘制小棋盘获胜状态
     */
    private void drawSmallBoardWinner(Graphics2D g2d, int x, int y, int size, char winner) {
        // 半透明覆盖
        g2d.setColor(new Color(255, 255, 255, 200));
        g2d.fillRect(x, y, size, size);
        
        // 绘制获胜标志
        if (winner == 'O') {
            g2d.setColor(PLAYER1_COLOR);
            g2d.setStroke(new BasicStroke(6.0f));
            int margin = size / 4;
            g2d.drawOval(x + margin, y + margin, size - 2 * margin, size - 2 * margin);
        } else if (winner == 'X') {
            g2d.setColor(PLAYER2_COLOR);
            g2d.setStroke(new BasicStroke(6.0f));
            int margin = size / 4;
            g2d.drawLine(x + margin, y + margin, x + size - margin, y + size - margin);
            g2d.drawLine(x + size - margin, y + margin, x + margin, y + size - margin);
        } else if (winner == 'D') { // 平局
            g2d.setColor(Color.GRAY);
            g2d.setFont(new Font("Arial", Font.BOLD, size / 3));
            FontMetrics fm = g2d.getFontMetrics();
            String drawText = "Draw";
            int textWidth = fm.stringWidth(drawText);
            int textHeight = fm.getHeight();
            g2d.drawString(drawText, x + (size - textWidth) / 2, y + (size + textHeight / 2) / 2);
        }
    }
    
    /**
     * 绘制所有已下的棋子
     */
    private void drawMoves(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 获取棋盘数据
        char[][][][] boardState = game.getBoardState();
        
        // 绘制每个已下的棋子
        for (int globalRow = 0; globalRow < BOARD_SIZE; globalRow++) {
            for (int globalCol = 0; globalCol < BOARD_SIZE; globalCol++) {
                // 计算全局棋盘的位置
                int gx = BOARD_MARGIN + globalCol * (BOARD_SIZE * CELL_SIZE + 2 * GAP_SIZE);
                int gy = BOARD_MARGIN + globalRow * (BOARD_SIZE * CELL_SIZE + 2 * GAP_SIZE);
                
                // 获取小棋盘获胜状态
                char winner = game.getSmallBoardWinner(globalRow, globalCol);
                
                // 如果小棋盘已有获胜者，不绘制棋子
                if (winner != ' ') {
                    continue;
                }
                
                // 绘制本地棋盘的棋子
                for (int localRow = 0; localRow < BOARD_SIZE; localRow++) {
                    for (int localCol = 0; localCol < BOARD_SIZE; localCol++) {
                        char piece = boardState[globalRow][globalCol][localRow][localCol];
                        
                        if (piece == 'O') {
                            drawO(g2d, gx + localCol * CELL_SIZE, gy + localRow * CELL_SIZE);
                        } else if (piece == 'X') {
                            drawX(g2d, gx + localCol * CELL_SIZE, gy + localRow * CELL_SIZE);
                        }
                    }
                }
            }
        }
    }
    
    /**
     * 绘制O棋子
     */
    private void drawO(Graphics2D g2d, int x, int y) {
        int margin = 5;
        g2d.setColor(PLAYER1_COLOR);
        g2d.setStroke(new BasicStroke(3.0f));
        g2d.drawOval(x + margin, y + margin, CELL_SIZE - 2 * margin, CELL_SIZE - 2 * margin);
    }
    
    /**
     * 绘制X棋子
     */
    private void drawX(Graphics2D g2d, int x, int y) {
        int margin = 5;
        g2d.setColor(PLAYER2_COLOR);
        g2d.setStroke(new BasicStroke(3.0f));
        g2d.drawLine(x + margin, y + margin, x + CELL_SIZE - margin, y + CELL_SIZE - margin);
        g2d.drawLine(x + CELL_SIZE - margin, y + margin, x + margin, y + CELL_SIZE - margin);
    }
} 