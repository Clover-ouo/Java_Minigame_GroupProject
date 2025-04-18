package com.groupproject.game.ui;

import com.groupproject.game.boardgames.boardgame.ReversiGame;
import com.groupproject.game.boardgames.exceptions.NoFlipException;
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
import java.util.ArrayList;
import java.util.List;

/**
 * 翻转棋游戏界面
 */
public class ReversiUI {
    // 棋盘尺寸
    private static final int BOARD_SIZE = 8;
    private static final int CELL_SIZE = 50;
    private static final int BOARD_MARGIN = 20;
    private static final int TOTAL_SIZE = BOARD_SIZE * CELL_SIZE + 2 * BOARD_MARGIN;
    
    // 棋子颜色
    private static final Color PLAYER1_COLOR = Color.BLACK;
    private static final Color PLAYER2_COLOR = Color.WHITE;
    private static final Color VALID_MOVE_COLOR = new Color(92, 184, 92, 100); // 柔和绿色半透明
    
    // 马卡龙配色增强版
    private static final Color MACARON_MINT = new Color(213, 249, 218);      // 薄荷绿
    private static final Color MACARON_MINT_LIGHT = new Color(230, 252, 233); // 浅薄荷绿
    private static final Color MACARON_LAVENDER = new Color(214, 206, 246);  // 淡紫色
    private static final Color MACARON_LAVENDER_LIGHT = new Color(229, 224, 249); // 浅淡紫色  
    private static final Color MACARON_PEACH = new Color(255, 229, 217);     // 桃子色
    private static final Color MACARON_PEACH_LIGHT = new Color(255, 240, 234); // 浅桃子色
    private static final Color MACARON_BLUE = new Color(191, 228, 245);      // 天蓝色
    private static final Color MACARON_BLUE_LIGHT = new Color(216, 239, 249); // 浅天蓝色
    private static final Color MACARON_YELLOW = new Color(253, 247, 212);    // 淡黄色
    private static final Color MACARON_YELLOW_LIGHT = new Color(254, 251, 234); // 浅淡黄色
    private static final Color MACARON_PINK = new Color(254, 214, 225);      // 淡粉色
    private static final Color MACARON_PINK_LIGHT = new Color(254, 234, 240); // 浅淡粉色
    private static final Color MACARON_GREEN = new Color(180, 230, 180);     // 牛油果绿
    private static final Color MACARON_GREEN_LIGHT = new Color(215, 242, 215); // 浅牛油果绿
    
    // 界面组件
    private JFrame mainFrame;
    private JPanel boardPanel;
    private JLabel statusLabel;
    private JLabel player1Label;
    private JLabel player2Label;
    private JLabel scoreLabel;
    private JButton surrenderButton;
    private JButton exitButton;
    
    // 游戏数据
    private ReversiGame game;
    private String player1Name;
    private String player2Name;
    private int player1Score;
    private int player2Score;
    private GameUI parentUI;
    
    // 背景图像
    private Image backgroundImage;
    
    // 有效移动提示列表
    private List<int[]> validMoves = new ArrayList<>();
    
    /**
     * 构造函数
     */
    public ReversiUI(JFrame mainFrame, String player1Name, String player2Name, 
                    int player1Score, int player2Score, GameUI parentUI) {
        this.mainFrame = mainFrame;
        this.player1Name = player1Name;
        this.player2Name = player2Name;
        this.player1Score = player1Score;
        this.player2Score = player2Score;
        this.parentUI = parentUI;
        
        // 加载背景图像
        prepareResources();
        
        // 初始化游戏
        initializeGame();
    }
    
    /**
     * 准备游戏资源
     */
    private void prepareResources() {
        try {
            // 尝试加载已有背景
            backgroundImage = ImageResourceManager.loadImage("backgrounds/reversi_bg.png");
            
            // 如果背景不存在，则创建一个装饰性背景
            if (backgroundImage == null) {
                backgroundImage = ImageResourceManager.createDecorativeBackground(800, 600, MACARON_GREEN_LIGHT);
            }
        } catch (Exception e) {
            // 如果出错，创建简单的装饰性背景
            backgroundImage = ImageResourceManager.createDecorativeBackground(800, 600, MACARON_GREEN_LIGHT);
        }
    }
    
    /**
     * 初始化游戏
     */
    private void initializeGame() {
        // 创建游戏实例
        game = new ReversiGame();
        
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
        JPanel gamePanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 绘制背景图
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
                
                // 添加装饰元素
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制装饰性圆形和图案
                g2d.setColor(new Color(255, 255, 255, 30));
                for (int i = 0; i < 10; i++) {
                    int size = 50 + (int)(Math.random() * 150);
                    int x = (int)(Math.random() * getWidth());
                    int y = (int)(Math.random() * getHeight());
                    g2d.fillOval(x, y, size, size);
                }
            }
        };
        gamePanel.setOpaque(false);
        
        // 创建标题面板
        JPanel titlePanel = UIEffectsUtil.createCartoonPanel(new FlowLayout(FlowLayout.CENTER), 
                new Color(MACARON_LAVENDER_LIGHT.getRed(), MACARON_LAVENDER_LIGHT.getGreen(), MACARON_LAVENDER_LIGHT.getBlue(), 220));
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("Reversi", 
                new Font("Arial", Font.BOLD, 24), new Color(80, 45, 120));
        titlePanel.add(titleLabel);
        
        // 创建信息面板
        JPanel infoPanel = UIEffectsUtil.createCartoonPanel(new GridLayout(5, 1, 0, 10), 
                new Color(255, 255, 255, 220));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 玩家头像
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(50, player1Name.hashCode());
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(50, player2Name.hashCode());
        
        // 玩家信息
        JPanel player1Panel = new JPanel(new BorderLayout());
        player1Panel.setOpaque(false);
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        avatar1Label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        player1Label = new JLabel("<html>" + player1Name + "<br><font size='-1'>Black</font></html>");
        player1Label.setFont(new Font("Arial", Font.BOLD, 16));
        player1Label.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        player1Label.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 2, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        player1Panel.add(avatar1Label, BorderLayout.WEST);
        player1Panel.add(player1Label, BorderLayout.CENTER);
        
        JPanel player2Panel = new JPanel(new BorderLayout());
        player2Panel.setOpaque(false);
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        avatar2Label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        player2Label = new JLabel("<html>" + player2Name + "<br><font size='-1'>White</font></html>");
        player2Label.setFont(new Font("Arial", Font.BOLD, 16));
        player2Label.setForeground(UIEffectsUtil.SECONDARY_COLOR);
        
        player2Panel.add(avatar2Label, BorderLayout.WEST);
        player2Panel.add(player2Label, BorderLayout.CENTER);
        
        // 分数显示
        scoreLabel = new JLabel("Black: 2  White: 2");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        scoreLabel.setHorizontalAlignment(JLabel.CENTER);
        scoreLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        scoreLabel.setBackground(MACARON_YELLOW_LIGHT);
        scoreLabel.setOpaque(true);
        
        // 游戏状态
        statusLabel = new JLabel("Turn: " + player1Name + " (Black)");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        statusLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        statusLabel.setBackground(MACARON_PEACH_LIGHT);
        statusLabel.setOpaque(true);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);
        
        surrenderButton = UIEffectsUtil.createCartoonButton("Surrender", 100, 40, 
                new Color(255, 107, 107, 220));
        surrenderButton.setEnabled(false);
        surrenderButton.addActionListener(e -> handleSurrender());
        
        exitButton = UIEffectsUtil.createCartoonButton("Back", 100, 40, 
                new Color(120, 120, 120, 220));
        exitButton.addActionListener(e -> parentUI.showGameSelection());
        
        // 添加按钮动画效果
        AnimationManager.addButtonClickAnimation(surrenderButton);
        AnimationManager.addButtonClickAnimation(exitButton);
        
        buttonPanel.add(surrenderButton);
        buttonPanel.add(exitButton);
        
        infoPanel.add(player1Panel);
        infoPanel.add(player2Panel);
        infoPanel.add(scoreLabel);
        infoPanel.add(statusLabel);
        infoPanel.add(buttonPanel);
        
        // 创建棋盘面板
        JPanel boardContainerPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(MACARON_GREEN.getRed(), MACARON_GREEN.getGreen(), MACARON_GREEN.getBlue(), 220));
        boardContainerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
                drawStones(g);
                drawValidMoves(g);
            }
        };
        boardPanel.setPreferredSize(new Dimension(TOTAL_SIZE, TOTAL_SIZE));
        boardPanel.setBackground(new Color(0, 120, 0)); // 绿色棋盘
        
        boardContainerPanel.add(boardPanel, BorderLayout.CENTER);
        
        // 添加鼠标事件
        boardPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // 等待玩家选择先手
                if (game.getCurrentPlayerIndex() == -1) {
                    return;
                }
                
                // 计算棋盘位置
                int row = (e.getY() - BOARD_MARGIN) / CELL_SIZE;
                int col = (e.getX() - BOARD_MARGIN) / CELL_SIZE;
                
                // 检查位置是否有效
                if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
                    try {
                        makeMove(row, col);
                    } catch (NoFlipException ex) {
                        JOptionPane.showMessageDialog(
                                mainFrame,
                                "无效的落子位置！必须翻转至少一个棋子",
                                "提示",
                                JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });
        
        // 显示先手选择对话框
        showFirstPlayerDialog();
        
        // 组装游戏面板
        gamePanel.add(titlePanel, BorderLayout.NORTH);
        gamePanel.add(boardContainerPanel, BorderLayout.CENTER);
        gamePanel.add(infoPanel, BorderLayout.EAST);
        
        // 设置主窗口内容并显示
        mainFrame.getContentPane().add(gamePanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // 添加动画效果
        AnimationManager.addBounceAnimation(titleLabel, 15, 800);
        AnimationManager.addBounceAnimation(boardContainerPanel, 5, 500);
    }
    
    /**
     * 显示先手选择对话框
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
        
        // 玩家1按钮
        JPanel player1ButtonPanel = new JPanel(new BorderLayout());
        player1ButtonPanel.setOpaque(false);
        
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(40, player1Name.hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        avatar1Label.setHorizontalAlignment(JLabel.CENTER);
        
        JButton player1Button = UIEffectsUtil.createCartoonButton(player1Name, 120, 40, UIEffectsUtil.PRIMARY_COLOR);
        AnimationManager.addButtonClickAnimation(player1Button);
        player1Button.addActionListener(e -> {
            game.setCurrentPlayerIndex(0);
            updatePlayerLabels();
            updateScoreLabel();
            statusLabel.setText("Turn: " + player1Name + " (Black)");
            surrenderButton.setEnabled(true);
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
            
            // 更新有效移动提示
            updateValidMoves();
        });
        
        player1ButtonPanel.add(avatar1Label, BorderLayout.NORTH);
        player1ButtonPanel.add(player1Button, BorderLayout.CENTER);
        
        // 玩家2按钮
        JPanel player2ButtonPanel = new JPanel(new BorderLayout());
        player2ButtonPanel.setOpaque(false);
        
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(40, player2Name.hashCode());
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        avatar2Label.setHorizontalAlignment(JLabel.CENTER);
        
        JButton player2Button = UIEffectsUtil.createCartoonButton(player2Name, 120, 40, UIEffectsUtil.SECONDARY_COLOR);
        AnimationManager.addButtonClickAnimation(player2Button);
        player2Button.addActionListener(e -> {
            game.setCurrentPlayerIndex(1);
            updatePlayerLabels();
            updateScoreLabel();
            statusLabel.setText("Turn: " + player2Name + " (White)");
            surrenderButton.setEnabled(true);
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
            
            // 更新有效移动提示
            updateValidMoves();
        });
        
        player2ButtonPanel.add(avatar2Label, BorderLayout.NORTH);
        player2ButtonPanel.add(player2Button, BorderLayout.CENTER);
        
        buttonPanel.add(player1ButtonPanel);
        buttonPanel.add(player2ButtonPanel);
        
        dialogPanel.add(questionLabel, BorderLayout.NORTH);
        dialogPanel.add(buttonPanel, BorderLayout.CENTER);
        
        // 创建对话框
        JDialog dialog = new JDialog(mainFrame, "Select First Player", true);
        dialog.setContentPane(dialogPanel);
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(mainFrame);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        // 添加动画效果
        dialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AnimationManager.addBounceAnimation(questionLabel, 10, 500);
                AnimationManager.addBounceAnimation(player1ButtonPanel, 5, 300);
                AnimationManager.addBounceAnimation(player2ButtonPanel, 5, 300);
            }
        });
        
        // 显示对话框
        dialog.setVisible(true);
    }
    
    /**
     * 更新玩家标签样式以指示当前玩家
     */
    private void updatePlayerLabels() {
        if (game.getCurrentPlayerIndex() == 0) {
            player1Label.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            player2Label.setBorder(null);
        } else {
            player1Label.setBorder(null);
            player2Label.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        }
    }
    
    /**
     * 更新分数标签
     */
    private void updateScoreLabel() {
        int blackCount = 0;
        int whiteCount = 0;
        
        int[][] internalBoard = game.getBoard().getInternalBoard();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (internalBoard[row][col] == 1) {
                    blackCount++;
                } else if (internalBoard[row][col] == 2) {
                    whiteCount++;
                }
            }
        }
        
        scoreLabel.setText("Black: " + blackCount + "  White: " + whiteCount);
    }
    
    /**
     * 更新有效移动提示
     */
    private void updateValidMoves() {
        validMoves.clear();
        
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                BoardGameMove move = new BoardGameMove(row, col);
                if (game.isValidMove(move)) {
                    validMoves.add(new int[]{row, col});
                }
            }
        }
        
        boardPanel.repaint();
        
        // 检查是否有有效移动
        if (validMoves.isEmpty()) {
            // 无法移动，切换到另一名玩家
            game.switchRound();
            updatePlayerLabels();
            
            // 再次检查是否有有效移动
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    BoardGameMove move = new BoardGameMove(row, col);
                    if (game.isValidMove(move)) {
                        validMoves.add(new int[]{row, col});
                    }
                }
            }
            
            if (validMoves.isEmpty()) {
                // 游戏结束，双方都无法移动
                endGame();
            } else {
                String currentPlayerName = game.getCurrentPlayerIndex() == 0 ? player1Name : player2Name;
                String stoneName = game.getCurrentPlayerIndex() == 0 ? "Black" : "White";
                statusLabel.setText("Turn: " + currentPlayerName + " (" + stoneName + ")");
            }
        }
    }
    
    /**
     * 处理玩家落子
     */
    private void makeMove(int row, int col) throws NoFlipException {
        BoardGameMove move = new BoardGameMove(row, col);
        
        // 检查移动是否有效
        if (game.isValidMove(move)) {
            // 执行移动
            game.makeMove(move);
            
            // 重绘棋盘
            boardPanel.repaint();
            
            // 更新分数
            updateScoreLabel();
            
            // 切换玩家
            game.switchRound();
            updatePlayerLabels();
            
            // 更新有效移动提示
            updateValidMoves();
            
            String currentPlayerName = game.getCurrentPlayerIndex() == 0 ? player1Name : player2Name;
            String stoneName = game.getCurrentPlayerIndex() == 0 ? "Black" : "White";
            statusLabel.setText("Turn: " + currentPlayerName + " (" + stoneName + ")");
        } else {
            // 无效移动提示
            JOptionPane.showMessageDialog(
                    mainFrame,
                    "无效的落子位置！",
                    "提示",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * 处理认输
     */
    private void handleSurrender() {
        int currentPlayerIndex = game.getCurrentPlayerIndex();
        int winner = (currentPlayerIndex == 0) ? 2 : 1;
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
            
            // 显示分数面板
            parentUI.showScoreBoard(winner, 3);
        }
    }
    
    /**
     * 游戏结束处理 - 修复输赢显示问题
     */
    private void endGame() {
        // 统计最终棋子数量
        int blackCount = 0;
        int whiteCount = 0;
        
        int[][] internalBoard = game.getBoard().getInternalBoard();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (internalBoard[row][col] == 1) {
                    blackCount++;
                } else if (internalBoard[row][col] == 2) {
                    whiteCount++;
                }
            }
        }
        
        // 确定获胜者 - 使用游戏逻辑判断胜负
        int winner;
        String message;
        Color titleColor;
        
        if (blackCount > whiteCount) {
            winner = 1;
            message = player1Name + " (Black) wins!\nFinal score: Black " + blackCount + " - White " + whiteCount;
            titleColor = Color.BLACK;
        } else if (whiteCount > blackCount) {
            winner = 2;
            message = player2Name + " (White) wins!\nFinal score: Black " + blackCount + " - White " + whiteCount;
            titleColor = Color.WHITE;
        } else {
            winner = 0;
            message = "Draw!\nFinal score: Black " + blackCount + " - White " + whiteCount;
            titleColor = Color.GRAY;
        }
        
        // 创建更美观的游戏结束对话框
        JPanel dialogPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 240));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 结果标题
        String titleText = (winner == 0) ? "Game over! Draw!" : 
                          ((winner == 1) ? player1Name + " wins!" : player2Name + " wins!");
        JLabel resultLabel = UIEffectsUtil.createCartoonTitle(titleText, 
                new Font("Arial", Font.BOLD, 24), 
                (winner == 0) ? new Color(100, 100, 100) : 
                               ((winner == 1) ? UIEffectsUtil.PRIMARY_COLOR : UIEffectsUtil.SECONDARY_COLOR));
        resultLabel.setHorizontalAlignment(JLabel.CENTER);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 添加胜利图标或奖杯图标
        JPanel iconPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        iconPanel.setOpaque(false);
        
        BufferedImage trophyImage;
        if (winner != 0) {
            // 获胜者图标
            trophyImage = ImageResourceManager.createTrophyImage(80, 80, 
                    (winner == 1) ? MACARON_BLUE : MACARON_PINK);
        } else {
            // 平局图标
            trophyImage = ImageResourceManager.createDrawImage(80, 80, MACARON_YELLOW);
        }
        
        JLabel trophyLabel = new JLabel(new ImageIcon(trophyImage));
        iconPanel.add(trophyLabel);
        
        // 显示得分
        JLabel scoreDetailsLabel = new JLabel("Final score: Black " + blackCount + " - White " + whiteCount, JLabel.CENTER);
        scoreDetailsLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        
        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JButton okButton = UIEffectsUtil.createCartoonButton("OK", 100, 40, MACARON_LAVENDER);
        AnimationManager.addButtonClickAnimation(okButton);
        
        okButton.addActionListener(e -> {
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            if (window != null) window.dispose();
            // 显示得分面板
            parentUI.showScoreBoard(winner, 3);
        });
        
        buttonPanel.add(okButton);
        
        // 组装对话框
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(resultLabel, BorderLayout.NORTH);
        centerPanel.add(iconPanel, BorderLayout.CENTER);
        centerPanel.add(scoreDetailsLabel, BorderLayout.SOUTH);
        
        dialogPanel.add(centerPanel, BorderLayout.CENTER);
        dialogPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 创建对话框
        JDialog dialog = new JDialog(mainFrame, "Game over", true);
        dialog.setContentPane(dialogPanel);
        dialog.setSize(350, 300);
        dialog.setLocationRelativeTo(mainFrame);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // 添加动画效果
        dialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                AnimationManager.addBounceAnimation(resultLabel, 10, 500);
                AnimationManager.addBounceAnimation(trophyLabel, 15, 800);
            }
        });
        
        // 显示对话框
        dialog.setVisible(true);
        
        // 简单弹窗作为备份，确保如果对话框显示有问题，用户仍能看到结果
        JOptionPane.showMessageDialog(
                mainFrame,
                message,
                "Game over",
                JOptionPane.INFORMATION_MESSAGE);
        
        // 显示分数统计界面
        parentUI.showScoreBoard(winner, 3);
    }
    
    /**
     * 绘制棋盘
     */
    private void drawBoard(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 棋盘底色 - 使用马卡龙色系
        Color boardColor = MACARON_GREEN_LIGHT;
        GradientPaint boardGradient = new GradientPaint(
                0, 0, boardColor, 
                TOTAL_SIZE, TOTAL_SIZE, MACARON_GREEN);
        g2d.setPaint(boardGradient);
        g2d.fillRect(0, 0, TOTAL_SIZE, TOTAL_SIZE);
        
        // 设置线条颜色和粗细
        g2d.setColor(new Color(0, 0, 0, 60));
        g2d.setStroke(new BasicStroke(1.5f));
        
        // 绘制棋盘网格
        for (int i = 0; i <= BOARD_SIZE; i++) {
            // 水平线
            g2d.drawLine(
                    BOARD_MARGIN, 
                    BOARD_MARGIN + i * CELL_SIZE, 
                    BOARD_MARGIN + BOARD_SIZE * CELL_SIZE, 
                    BOARD_MARGIN + i * CELL_SIZE);
            
            // 垂直线
            g2d.drawLine(
                    BOARD_MARGIN + i * CELL_SIZE, 
                    BOARD_MARGIN, 
                    BOARD_MARGIN + i * CELL_SIZE, 
                    BOARD_MARGIN + BOARD_SIZE * CELL_SIZE);
        }
        
        // 绘制特殊点位
        g2d.setColor(new Color(0, 0, 0, 80));
        int[] specialPoints = {2, 5};
        for (int row : specialPoints) {
            for (int col : specialPoints) {
                g2d.fillOval(
                        BOARD_MARGIN + col * CELL_SIZE - 3, 
                        BOARD_MARGIN + row * CELL_SIZE - 3, 
                        6, 6);
            }
        }
        
        // 添加网格单元格装饰
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                // 棋盘格子交替颜色
                if ((row + col) % 2 == 0) {
                    g2d.setColor(new Color(30, 140, 30, 60));
                    g2d.fillRect(
                            BOARD_MARGIN + col * CELL_SIZE, 
                            BOARD_MARGIN + row * CELL_SIZE, 
                            CELL_SIZE, CELL_SIZE);
                }
            }
        }
    }
    
    /**
     * 绘制棋子
     */
    private void drawStones(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        char[][] board = new char[BOARD_SIZE][BOARD_SIZE];
        int[][] internalBoard = game.getBoard().getInternalBoard();
        
        // 转换棋盘数据为char类型
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (internalBoard[row][col] == 1) {
                    board[row][col] = 'O';
                } else if (internalBoard[row][col] == 2) {
                    board[row][col] = 'X';
                } else {
                    board[row][col] = ' ';
                }
            }
        }
        
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                char stone = board[row][col];
                
                if (stone == ' ') continue;
                
                int x = BOARD_MARGIN + col * CELL_SIZE + 5;
                int y = BOARD_MARGIN + row * CELL_SIZE + 5;
                int size = CELL_SIZE - 10;
                
                // 绘制阴影
                g2d.setColor(new Color(0, 0, 0, 30));
                g2d.fillOval(x + 2, y + 2, size, size);
                
                if (stone == 'O') { // 黑棋
                    // 绘制黑棋
                    Paint blackGradient = new GradientPaint(
                            x, y, new Color(40, 40, 40),
                            x + size, y + size, new Color(10, 10, 10));
                    g2d.setPaint(blackGradient);
                    g2d.fillOval(x, y, size, size);
                    
                    // 添加高光
                    g2d.setColor(new Color(255, 255, 255, 60));
                    g2d.fillOval(x + size/4, y + size/4, size/6, size/6);
                } else if (stone == 'X') { // 白棋
                    // 绘制白棋
                    Paint whiteGradient = new GradientPaint(
                            x, y, new Color(240, 240, 240),
                            x + size, y + size, new Color(200, 200, 200));
                    g2d.setPaint(whiteGradient);
                    g2d.fillOval(x, y, size, size);
                    
                    // 添加轮廓和高光
                    g2d.setColor(new Color(0, 0, 0, 100));
                    g2d.setStroke(new BasicStroke(1.0f));
                    g2d.drawOval(x, y, size, size);
                    
                    g2d.setColor(new Color(255, 255, 255, 180));
                    g2d.fillOval(x + size/4, y + size/4, size/5, size/5);
                }
            }
        }
    }
    
    /**
     * 绘制有效移动提示
     */
    private void drawValidMoves(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2d.setColor(VALID_MOVE_COLOR);
        
        for (int[] move : validMoves) {
            int row = move[0];
            int col = move[1];
            g2d.fillOval(
                    BOARD_MARGIN + col * CELL_SIZE + 15, 
                    BOARD_MARGIN + row * CELL_SIZE + 15, 
                    CELL_SIZE - 30, CELL_SIZE - 30);
        }
    }
} 