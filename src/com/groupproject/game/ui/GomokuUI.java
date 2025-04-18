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
 * 五子棋游戏界面
 */
public class GomokuUI {
    // 棋盘尺寸
    private static final int BOARD_SIZE = 15;
    private static final int CELL_SIZE = 35;
    private static final int BOARD_MARGIN = 20;
    private static final int TOTAL_SIZE = BOARD_SIZE * CELL_SIZE + 2 * BOARD_MARGIN;
    
    // 棋子颜色
    private static final Color BLACK_STONE = new Color(0, 0, 0);
    private static final Color WHITE_STONE = new Color(255, 255, 255);
    
    // 界面组件
    private JFrame mainFrame;
    private JPanel boardPanel;
    private JLabel statusLabel;
    private JLabel player1Label;
    private JLabel player2Label;
    private JButton surrenderButton;
    private JButton exitButton;
    
    // 游戏数据
    private GomokuGame game;
    private String player1Name;
    private String player2Name;
    private int player1Score;
    private int player2Score;
    private GameUI parentUI;
    
    // 棋盘背景图片
    private BufferedImage boardBackground;
    
    // 棋子图片
    private BufferedImage blackStoneImage;
    private BufferedImage whiteStoneImage;
    
    // 上次落子位置
    private int lastMoveRow = -1;
    private int lastMoveCol = -1;
    
    /**
     * 构造函数
     */
    public GomokuUI(JFrame mainFrame, String player1Name, String player2Name, 
                   int player1Score, int player2Score, GameUI parentUI) {
        this.mainFrame = mainFrame;
        this.player1Name = player1Name;
        this.player2Name = player2Name;
        this.player1Score = player1Score;
        this.player2Score = player2Score;
        this.parentUI = parentUI;
        
        // 准备资源
        prepareResources();
        
        // 初始化游戏
        initializeGame();
    }
    
    /**
     * 准备游戏资源
     */
    private void prepareResources() {
        // 创建棋盘背景
        boardBackground = ImageResourceManager.createBoardBackground(TOTAL_SIZE, TOTAL_SIZE);
        
        // 创建棋子图像
        blackStoneImage = ImageResourceManager.createStoneImage(BLACK_STONE, CELL_SIZE - 4);
        whiteStoneImage = ImageResourceManager.createStoneImage(WHITE_STONE, CELL_SIZE - 4);
    }
    
    /**
     * 初始化游戏
     */
    private void initializeGame() {
        // 创建游戏实例
        game = new GomokuGame();
        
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
                // 创建渐变背景
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(180, 225, 255),
                        getWidth(), getHeight(), new Color(120, 180, 240)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        
        // 创建标题面板
        JPanel titlePanel = UIEffectsUtil.createCartoonPanel(new FlowLayout(FlowLayout.CENTER), 
                UIEffectsUtil.PRIMARY_COLOR);
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("五子棋", 
                new Font("微软雅黑", Font.BOLD, 24), Color.WHITE);
        titlePanel.add(titleLabel);
        
        // 创建信息面板
        JPanel infoPanel = UIEffectsUtil.createCartoonPanel(new GridLayout(6, 1, 0, 10), 
                new Color(255, 255, 255, 220));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        infoPanel.setPreferredSize(new Dimension(200, TOTAL_SIZE));
        
        // 创建玩家头像
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(60, player1Name.hashCode());
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(60, player2Name.hashCode());
        
        // 玩家1信息面板
        JPanel player1InfoPanel = new JPanel(new BorderLayout());
        player1InfoPanel.setOpaque(false);
        
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        avatar1Label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        JPanel player1TextPanel = new JPanel(new GridLayout(2, 1));
        player1TextPanel.setOpaque(false);
        
        player1Label = new JLabel(player1Name);
        player1Label.setFont(new Font("微软雅黑", Font.BOLD, 16));
        player1Label.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        
        JLabel player1IconLabel = new JLabel("黑棋");
        player1IconLabel.setIcon(new ImageIcon(blackStoneImage));
        player1IconLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        
        player1TextPanel.add(player1Label);
        player1TextPanel.add(player1IconLabel);
        
        player1InfoPanel.add(avatar1Label, BorderLayout.WEST);
        player1InfoPanel.add(player1TextPanel, BorderLayout.CENTER);
        
        // 玩家2信息面板
        JPanel player2InfoPanel = new JPanel(new BorderLayout());
        player2InfoPanel.setOpaque(false);
        
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        avatar2Label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        JPanel player2TextPanel = new JPanel(new GridLayout(2, 1));
        player2TextPanel.setOpaque(false);
        
        player2Label = new JLabel(player2Name);
        player2Label.setFont(new Font("微软雅黑", Font.BOLD, 16));
        player2Label.setForeground(UIEffectsUtil.SECONDARY_COLOR);
        
        JLabel player2IconLabel = new JLabel("白棋");
        player2IconLabel.setIcon(new ImageIcon(whiteStoneImage));
        player2IconLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        
        player2TextPanel.add(player2Label);
        player2TextPanel.add(player2IconLabel);
        
        player2InfoPanel.add(avatar2Label, BorderLayout.WEST);
        player2InfoPanel.add(player2TextPanel, BorderLayout.CENTER);
        
        // 游戏状态
        JPanel statusPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(240, 248, 255));
        statusLabel = new JLabel("请选择先手玩家");
        statusLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        statusPanel.add(statusLabel, BorderLayout.CENTER);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 1, 0, 10));
        buttonPanel.setOpaque(false);
        
        surrenderButton = UIEffectsUtil.createCartoonButton("认输", 150, 40, UIEffectsUtil.SECONDARY_COLOR);
        surrenderButton.setEnabled(false);
        surrenderButton.addActionListener(e -> handleSurrender());
        
        exitButton = UIEffectsUtil.createCartoonButton("退出游戏", 150, 40, new Color(100, 100, 100));
        exitButton.addActionListener(e -> parentUI.showGameSelection());
        
        // 添加按钮动画效果
        AnimationManager.addButtonClickAnimation(surrenderButton);
        AnimationManager.addButtonClickAnimation(exitButton);
        
        buttonPanel.add(surrenderButton);
        buttonPanel.add(exitButton);
        
        // 说明面板
        JPanel instructionPanel = new JPanel();
        instructionPanel.setOpaque(false);
        JLabel instructionLabel = new JLabel("<html><body><p style='text-align:center'>游戏规则:<br>" +
                "双方轮流下棋<br>先形成五子连线者获胜</p></body></html>");
        instructionLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        instructionPanel.add(instructionLabel);
        
        // 添加到信息面板
        infoPanel.add(player1InfoPanel);
        infoPanel.add(player2InfoPanel);
        infoPanel.add(Box.createVerticalStrut(10));
        infoPanel.add(statusPanel);
        infoPanel.add(buttonPanel);
        infoPanel.add(instructionPanel);
        
        // 创建棋盘面板
        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
                drawStones(g);
                
                // 高亮显示最后一手棋的位置
                if (lastMoveRow >= 0 && lastMoveCol >= 0) {
                    highlightLastMove(g, lastMoveRow, lastMoveCol);
                }
            }
        };
        boardPanel.setPreferredSize(new Dimension(TOTAL_SIZE, TOTAL_SIZE));
        boardPanel.setBackground(new Color(220, 179, 92)); // 棋盘底色
        
        // 添加鼠标事件
        boardPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // 等待玩家选择先手
                if (game.getCurrentPlayerIndex() == -1) {
                    return;
                }
                
                // 计算棋盘位置
                int row = (e.getY() - BOARD_MARGIN + CELL_SIZE / 2) / CELL_SIZE;
                int col = (e.getX() - BOARD_MARGIN + CELL_SIZE / 2) / CELL_SIZE;
                
                // 检查位置是否有效
                if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
                    makeMove(row, col);
                }
            }
        });
        
        // 为棋盘添加边框效果
        JPanel boardContainerPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(180, 140, 80));
        boardContainerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        boardContainerPanel.add(boardPanel, BorderLayout.CENTER);
        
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
        
        JLabel questionLabel = UIEffectsUtil.createCartoonTitle("请选择先手玩家", 
                new Font("微软雅黑", Font.BOLD, 20), UIEffectsUtil.PRIMARY_COLOR);
        questionLabel.setHorizontalAlignment(JLabel.CENTER);
        questionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        buttonPanel.setOpaque(false);
        
        // 玩家1按钮
        JPanel player1ButtonPanel = new JPanel(new BorderLayout());
        player1ButtonPanel.setOpaque(false);
        
        JButton player1Button = UIEffectsUtil.createCartoonButton(player1Name, 120, 40, UIEffectsUtil.PRIMARY_COLOR);
        AnimationManager.addButtonClickAnimation(player1Button);
        player1Button.addActionListener(e -> {
            game.setCurrentPlayerIndex(0);
            updatePlayerLabels();
            statusLabel.setText("轮到 " + player1Name + " (黑棋) 下棋");
            surrenderButton.setEnabled(true);
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
        });
        
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(40, player1Name.hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        avatar1Label.setHorizontalAlignment(JLabel.CENTER);
        
        player1ButtonPanel.add(avatar1Label, BorderLayout.NORTH);
        player1ButtonPanel.add(player1Button, BorderLayout.CENTER);
        
        // 玩家2按钮
        JPanel player2ButtonPanel = new JPanel(new BorderLayout());
        player2ButtonPanel.setOpaque(false);
        
        JButton player2Button = UIEffectsUtil.createCartoonButton(player2Name, 120, 40, UIEffectsUtil.SECONDARY_COLOR);
        AnimationManager.addButtonClickAnimation(player2Button);
        player2Button.addActionListener(e -> {
            game.setCurrentPlayerIndex(1);
            updatePlayerLabels();
            statusLabel.setText("轮到 " + player2Name + " (白棋) 下棋");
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
        
        // 创建对话框
        JDialog dialog = new JDialog(mainFrame, "选择先手玩家", true);
        dialog.setContentPane(dialogPanel);
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(mainFrame);
        dialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        
        // 显示对话框并添加动画效果
        dialog.setVisible(true);
    }
    
    /**
     * 更新玩家标签状态
     */
    private void updatePlayerLabels() {
        int currentPlayer = game.getCurrentPlayerIndex();
        
        player1Label.setBorder(currentPlayer == 0 ? 
                BorderFactory.createLineBorder(UIEffectsUtil.PRIMARY_COLOR, 2, true) : null);
        player1Label.setFont(new Font("微软雅黑", currentPlayer == 0 ? Font.BOLD : Font.PLAIN, 16));
        
        player2Label.setBorder(currentPlayer == 1 ? 
                BorderFactory.createLineBorder(UIEffectsUtil.SECONDARY_COLOR, 2, true) : null);
        player2Label.setFont(new Font("微软雅黑", currentPlayer == 1 ? Font.BOLD : Font.PLAIN, 16));
    }
    
    /**
     * 处理落子
     */
    private void makeMove(int row, int col) {
        // 检查是否是有效的移动
        if (!((GomokuBoard)game.getBoard()).isCellEmpty(row, col)) {
            return; // 位置已被占用
        }
        
        // 当前玩家
        int currentPlayerIndex = game.getCurrentPlayerIndex();
        Player currentPlayer = game.getPlayers().get(currentPlayerIndex);
        
        // 创建移动对象
        BoardGameMove move = new BoardGameMove(row, col);
        
        // 执行移动
        game.makeMove(move);
        
        // 记录最后落子位置
        lastMoveRow = row;
        lastMoveCol = col;
        
        // 添加落子动画 - 但不直接重绘画面
        int stoneX = BOARD_MARGIN + col * CELL_SIZE;
        int stoneY = BOARD_MARGIN + row * CELL_SIZE;
        Color stoneColor = (currentPlayerIndex == 0) ? BLACK_STONE : WHITE_STONE;
        
        // 使用TimerTask替代直接绘制，避免闪烁
        boardPanel.repaint();
        
        // 检查是否有玩家获胜，使用checkWinCondition方法替代checkWinner
        if (game.checkWinCondition(game.getBoard(), move)) {
            gameOver(currentPlayerIndex + 1); // 当前玩家获胜
            return;
        }
        
        // 检查平局
        if (game.checkDrawCondition(game.getBoard())) {
            gameOver(0); // 平局
            return;
        }
        
        // 切换玩家
        game.switchRound();
        updatePlayerLabels();
        
        // 更新状态标签
        String currentPlayerName = game.getCurrentPlayer().getName();
        String stoneColorName = game.getCurrentPlayerIndex() == 0 ? "黑棋" : "白棋";
        statusLabel.setText("轮到 " + currentPlayerName + " (" + stoneColorName + ") 下棋");
    }
    
    /**
     * 处理投降
     */
    private void handleSurrender() {
        int currentPlayerIndex = game.getCurrentPlayerIndex();
        int winner = (currentPlayerIndex == 0) ? 2 : 1; // 对手获胜
        
        gameOver(winner);
    }
    
    /**
     * 游戏结束
     */
    private void gameOver(int winner) {
        // 显示游戏结果
        String winnerName = (winner == 1) ? player1Name : player2Name;
        JPanel dialogPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 240));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel resultLabel = UIEffectsUtil.createCartoonTitle(winnerName + " 获胜！", 
                new Font("微软雅黑", Font.BOLD, 24), 
                (winner == 1) ? UIEffectsUtil.PRIMARY_COLOR : UIEffectsUtil.SECONDARY_COLOR);
        resultLabel.setHorizontalAlignment(JLabel.CENTER);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        
        JButton okButton = UIEffectsUtil.createCartoonButton("确定", 100, 40, UIEffectsUtil.PRIMARY_COLOR);
        AnimationManager.addButtonClickAnimation(okButton);
        
        okButton.addActionListener(e -> {
            Window window = SwingUtilities.getWindowAncestor(dialogPanel);
            window.dispose();
            // 显示得分面板
            parentUI.showScoreBoard(winner, 1);
        });
        
        buttonPanel.add(okButton);
        
        dialogPanel.add(resultLabel, BorderLayout.CENTER);
        dialogPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // 创建对话框
        JDialog dialog = new JDialog(mainFrame, "游戏结束", true);
        dialog.setContentPane(dialogPanel);
        dialog.setSize(300, 200);
        dialog.setLocationRelativeTo(mainFrame);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // 显示对话框
        dialog.setVisible(true);
    }
    
    /**
     * 绘制棋盘
     */
    private void drawBoard(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 绘制背景
        g2d.drawImage(boardBackground, 0, 0, null);
        
        // 设置线条颜色和宽度
        g2d.setColor(UIEffectsUtil.BOARD_GRID_COLOR);
        g2d.setStroke(new BasicStroke(1.5f));
        
        // 绘制棋盘网格
        for (int i = 0; i < BOARD_SIZE; i++) {
            // 横线
            g2d.drawLine(BOARD_MARGIN, BOARD_MARGIN + i * CELL_SIZE, 
                    BOARD_MARGIN + (BOARD_SIZE - 1) * CELL_SIZE, BOARD_MARGIN + i * CELL_SIZE);
            
            // 竖线
            g2d.drawLine(BOARD_MARGIN + i * CELL_SIZE, BOARD_MARGIN, 
                    BOARD_MARGIN + i * CELL_SIZE, BOARD_MARGIN + (BOARD_SIZE - 1) * CELL_SIZE);
        }
        
        // 绘制天元和星位
        int[] starPoints = {3, 7, 11}; // 星位坐标
        g2d.setColor(UIEffectsUtil.BOARD_GRID_COLOR.darker());
        
        for (int i : starPoints) {
            for (int j : starPoints) {
                // 天元位置
                if (i == 7 && j == 7) {
                    g2d.fillOval(BOARD_MARGIN + i * CELL_SIZE - 4, BOARD_MARGIN + j * CELL_SIZE - 4, 8, 8);
                } else {
                    g2d.fillOval(BOARD_MARGIN + i * CELL_SIZE - 3, BOARD_MARGIN + j * CELL_SIZE - 3, 6, 6);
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
        
        // 获取当前棋盘状态
        GomokuBoard gomokuBoard = (GomokuBoard) game.getBoard();
        int[][] boardState = gomokuBoard.getInternalBoard();
        
        // 遍历棋盘绘制棋子
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int cellValue = boardState[row][col];
                if (cellValue == 0) {
                    continue; // 空位置
                }
                
                // 计算棋子位置
                int x = BOARD_MARGIN + col * CELL_SIZE - (CELL_SIZE - 4) / 2;
                int y = BOARD_MARGIN + row * CELL_SIZE - (CELL_SIZE - 4) / 2;
                
                // 根据棋子类型绘制
                if (cellValue == 1) { // 黑棋
                    g2d.drawImage(blackStoneImage, x, y, null);
                } else if (cellValue == 2) { // 白棋
                    g2d.drawImage(whiteStoneImage, x, y, null);
                }
            }
        }
    }
    
    /**
     * 高亮显示最后一手棋
     */
    private void highlightLastMove(Graphics g, int row, int col) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 计算位置
        int x = BOARD_MARGIN + col * CELL_SIZE;
        int y = BOARD_MARGIN + row * CELL_SIZE;
        
        // 绘制高亮标记
        g2d.setColor(new Color(255, 0, 0, 150));
        g2d.setStroke(new BasicStroke(2f));
        g2d.drawRect(x - CELL_SIZE / 2 + 2, y - CELL_SIZE / 2 + 2, CELL_SIZE - 4, CELL_SIZE - 4);
    }
} 