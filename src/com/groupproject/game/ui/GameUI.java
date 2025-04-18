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
 * GameUI 为图形界面的实现类。
 * 包含所有游戏界面的入口
 */
public class GameUI {
    // 游戏界面相关常量
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final String GAME_TITLE = "棋盘游戏平台";
    
    // 文件夹路径
    private final String recordsFolder = "records";
    
    // 主窗口
    private JFrame mainFrame;
    
    // 当前玩家信息
    private String player1Name;
    private String player2Name;
    private int player1Score;
    private int player2Score;
    
    // 背景图片
    private Image backgroundImage;
    
    /**
     * 构造函数，初始化UI
     */
    public GameUI() {
        // 检查记录文件夹是否存在，不存在则创建
        File folder = new File(recordsFolder);
        if (!folder.exists()) {
            folder.mkdir();
        }
        
        // 准备资源目录
        ImageResourceManager.prepareResourceDirectory();
        
        // 加载或创建背景图
        String backgroundFileName = ImageResourceManager.createDefaultBackground();
        backgroundImage = ImageResourceManager.loadImage(backgroundFileName);
        
        // 初始化主窗口
        initMainFrame();
        
        // 显示开始界面
        showStartScreen();
    }
    
    /**
     * 初始化主窗口
     */
    private void initMainFrame() {
        mainFrame = new JFrame(GAME_TITLE);
        mainFrame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setLocationRelativeTo(null); // 窗口居中
        mainFrame.setResizable(false); // 固定窗口大小
        
        // 设置全局字体
        setUIFont(new Font("微软雅黑", Font.PLAIN, 14));
    }
    
    /**
     * 设置全局字体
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
     * 显示开始界面
     */
    private void showStartScreen() {
        // 清空主窗口内容
        mainFrame.getContentPane().removeAll();
        
        // 创建开始界面面板
        JPanel startPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 绘制背景图
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        startPanel.setOpaque(false);
        
        // 创建游戏Logo
        BufferedImage logoImage = ImageResourceManager.createGameLogo(GAME_TITLE, 400, 120);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImage));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // 标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.add(logoLabel);
        
        // 按钮面板
        JPanel buttonContentPanel = new JPanel();
        BoxLayout boxLayout = new BoxLayout(buttonContentPanel, BoxLayout.Y_AXIS);
        buttonContentPanel.setLayout(boxLayout);
        buttonContentPanel.setOpaque(false);

        JPanel buttonPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 150));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        buttonPanel.add(buttonContentPanel, BorderLayout.CENTER);
        
        JButton startButton = UIEffectsUtil.createCartoonButton("开始游戏", 200, 50, UIEffectsUtil.PRIMARY_COLOR);
        JButton exitButton = UIEffectsUtil.createCartoonButton("退出游戏", 200, 50, UIEffectsUtil.SECONDARY_COLOR);
        
        // 添加按钮动画效果
        AnimationManager.addButtonClickAnimation(startButton);
        AnimationManager.addButtonClickAnimation(exitButton);
        
        startButton.addActionListener(e -> showPlayerNameInput());
        exitButton.addActionListener(e -> System.exit(0));
        
        // 确保按钮居中
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        buttonContentPanel.add(Box.createVerticalGlue());
        buttonContentPanel.add(startButton);
        buttonContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        buttonContentPanel.add(exitButton);
        buttonContentPanel.add(Box.createVerticalGlue());
        
        // 居中按钮面板
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(buttonPanel);
        
        // 添加到主面板
        startPanel.add(titlePanel, BorderLayout.NORTH);
        startPanel.add(centerPanel, BorderLayout.CENTER);
        
        // 设置主窗口内容并显示
        mainFrame.getContentPane().add(startPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        mainFrame.setVisible(true);
        
        // 添加动画效果
        AnimationManager.addBounceAnimation(logoLabel, 20, 1000);
    }
    
    /**
     * 显示玩家姓名输入界面
     */
    private void showPlayerNameInput() {
        // 清空主窗口内容
        mainFrame.getContentPane().removeAll();
        
        // 创建背景面板
        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 绘制背景图
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setOpaque(false);
        
        // 创建玩家姓名输入面板
        JPanel playerNameContentPanel = new JPanel();
        BoxLayout boxLayout = new BoxLayout(playerNameContentPanel, BoxLayout.Y_AXIS);
        playerNameContentPanel.setLayout(boxLayout);
        playerNameContentPanel.setOpaque(false);
        
        JPanel playerNamePanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 220));
        playerNamePanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        playerNamePanel.add(playerNameContentPanel, BorderLayout.CENTER);
        
        // 标题
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("请输入玩家姓名", 
                new Font("微软雅黑", Font.BOLD, 30), UIEffectsUtil.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));
        
        // 玩家1输入区域
        JPanel player1Panel = new JPanel();
        player1Panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        player1Panel.setOpaque(false);
        player1Panel.setMaximumSize(new Dimension(WINDOW_WIDTH, 70));
        
        // 生成随机头像
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(50, "玩家1".hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        
        JLabel player1Label = new JLabel("玩家1: ");
        player1Label.setFont(new Font("微软雅黑", Font.BOLD, 20));
        player1Label.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        
        JTextField player1Field = new JTextField(15);
        player1Field.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        player1Field.setText("玩家1"); // 默认名称
        player1Field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIEffectsUtil.PRIMARY_COLOR, 2, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        player1Panel.add(avatar1Label);
        player1Panel.add(player1Label);
        player1Panel.add(player1Field);
        
        // 玩家2输入区域
        JPanel player2Panel = new JPanel();
        player2Panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        player2Panel.setOpaque(false);
        player2Panel.setMaximumSize(new Dimension(WINDOW_WIDTH, 70));
        
        // 生成随机头像
        BufferedImage avatar2 = ImageResourceManager.createCartoonAvatar(50, "玩家2".hashCode());
        JLabel avatar2Label = new JLabel(new ImageIcon(avatar2));
        
        JLabel player2Label = new JLabel("玩家2: ");
        player2Label.setFont(new Font("微软雅黑", Font.BOLD, 20));
        player2Label.setForeground(UIEffectsUtil.SECONDARY_COLOR);
        
        JTextField player2Field = new JTextField(15);
        player2Field.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        player2Field.setText("玩家2"); // 默认名称
        player2Field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIEffectsUtil.SECONDARY_COLOR, 2, true),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)));
        
        player2Panel.add(avatar2Label);
        player2Panel.add(player2Label);
        player2Panel.add(player2Field);
        
        // 实时更新头像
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
        
        // 按钮区域
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        
        JButton confirmButton = UIEffectsUtil.createCartoonButton("确认", 150, 50, UIEffectsUtil.PRIMARY_COLOR);
        JButton backButton = UIEffectsUtil.createCartoonButton("返回", 150, 50, UIEffectsUtil.SECONDARY_COLOR);
        
        // 添加按钮动画效果
        AnimationManager.addButtonClickAnimation(confirmButton);
        AnimationManager.addButtonClickAnimation(backButton);
        
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                player1Name = player1Field.getText().trim();
                player2Name = player2Field.getText().trim();
                
                // 检查名称是否为空
                if (player1Name.isEmpty() || player2Name.isEmpty()) {
                    JOptionPane.showMessageDialog(mainFrame, 
                            "玩家姓名不能为空", 
                            "输入错误", 
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // 加载玩家历史得分
                loadPlayerScores();
                
                // 进入游戏选择界面
                showGameSelection();
            }
        });
        
        backButton.addActionListener(e -> showStartScreen());
        
        buttonPanel.add(confirmButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(20, 0)));
        buttonPanel.add(backButton);
        
        // 组装面板
        playerNameContentPanel.add(titleLabel);
        playerNameContentPanel.add(player1Panel);
        playerNameContentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        playerNameContentPanel.add(player2Panel);
        playerNameContentPanel.add(buttonPanel);
        
        // 居中输入面板
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(playerNamePanel);
        
        // 添加到背景面板
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
        
        // 设置主窗口内容并显示
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // 添加动画效果
        AnimationManager.addBounceAnimation(playerNamePanel, 10, 800);
    }
    
    /**
     * 加载玩家的历史得分
     */
    private void loadPlayerScores() {
        player1Score = loadPlayerRecord(player1Name);
        player2Score = loadPlayerRecord(player2Name);
    }
    
    /**
     * 读取指定玩家名称的记录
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
                // 如果文件不存在，创建新文件并写入初始分数0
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
     * 保存玩家得分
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
     * 显示游戏选择界面
     */
    public void showGameSelection() {
        // 清空主窗口内容
        mainFrame.getContentPane().removeAll();
        
        // 创建背景面板
        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 绘制背景图
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setOpaque(false);
        
        // 创建标题面板
        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle("选择游戏", 
                new Font("微软雅黑", Font.BOLD, 36), UIEffectsUtil.PRIMARY_COLOR);
        titlePanel.add(titleLabel);
        
        // 玩家信息面板
        JPanel playerInfoPanel = UIEffectsUtil.createCartoonPanel(new GridLayout(1, 2, 20, 0), 
                new Color(255, 255, 255, 200));
        playerInfoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // 玩家1信息
        JPanel player1InfoPanel = new JPanel();
        player1InfoPanel.setOpaque(false);
        player1InfoPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        BufferedImage avatar1 = ImageResourceManager.createCartoonAvatar(40, player1Name.hashCode());
        JLabel avatar1Label = new JLabel(new ImageIcon(avatar1));
        
        JLabel player1NameLabel = new JLabel(player1Name);
        player1NameLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));
        player1NameLabel.setForeground(UIEffectsUtil.PRIMARY_COLOR);
        
        JLabel player1ScoreLabel = new JLabel("得分: " + player1Score);
        player1ScoreLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        
        player1InfoPanel.add(avatar1Label);
        player1InfoPanel.add(player1NameLabel);
        player1InfoPanel.add(Box.createHorizontalStrut(10));
        player1InfoPanel.add(player1ScoreLabel);
        
        // 玩家2信息
        JPanel player2InfoPanel = new JPanel();
        player2InfoPanel.setOpaque(false);
        player2InfoPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        
        JLabel player2ScoreLabel = new JLabel("得分: " + player2Score);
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
        
        // 游戏选择卡片面板
        JPanel gameCardsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        gameCardsPanel.setOpaque(false);
        gameCardsPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // 五子棋游戏卡片
        JPanel gomokuCard = createGameCard("五子棋", "双方轮流下棋，先将五个棋子连成一线者获胜", 
                new Color(66, 135, 245, 220));
        gomokuCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startGame(1); // 开始五子棋游戏
            }
        });
        
        // 井字棋游戏卡片
        JPanel tictactoeCard = createGameCard("九宫格井字棋", "在3x3的格子中放置棋子，三个连成一线者获胜", 
                new Color(255, 107, 107, 220));
        tictactoeCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startGame(2); // 开始井字棋游戏
            }
        });
        
        // 黑白棋游戏卡片
        JPanel reversiCard = createGameCard("黑白棋", "通过夹击对方棋子使其翻转为己方颜色，棋子多者获胜", 
                new Color(95, 201, 74, 220));
        reversiCard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                startGame(3); // 开始黑白棋游戏
            }
        });
        
        gameCardsPanel.add(gomokuCard);
        gameCardsPanel.add(tictactoeCard);
        gameCardsPanel.add(reversiCard);
        
        // 添加到主面板
        backgroundPanel.add(titlePanel, BorderLayout.NORTH);
        backgroundPanel.add(gameCardsPanel, BorderLayout.CENTER);
        backgroundPanel.add(playerInfoPanel, BorderLayout.SOUTH);
        
        // 设置主窗口内容并显示
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // 添加动画效果
        AnimationManager.addBounceAnimation(titleLabel, 15, 800);
        
        // 为游戏卡片添加动画效果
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
     * 创建游戏卡片
     */
    private JPanel createGameCard(String gameName, String description, Color backgroundColor) {
        JPanel cardPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), backgroundColor);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        cardPanel.setPreferredSize(new Dimension(200, 300));
        cardPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // 游戏标题
        JLabel gameNameLabel = UIEffectsUtil.createCartoonTitle(gameName, 
                new Font("微软雅黑", Font.BOLD, 22), Color.WHITE);
        gameNameLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        // 游戏图标（可以根据游戏类型生成不同的图标）
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 根据游戏类型绘制不同的样式
                if (gameName.contains("五子棋")) {
                    // 绘制五子棋图标
                    g2d.setColor(UIEffectsUtil.BOARD_COLOR);
                    g2d.fillRect(10, 10, getWidth() - 20, getHeight() - 20);
                    
                    // 绘制棋盘网格
                    UIEffectsUtil.drawCartoonGrid(g2d, 20, 20, 20, 5, 5);
                    
                    // 绘制几个示例棋子
                    UIEffectsUtil.draw3DStone(g2d, 40, 40, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 60, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 80, 80, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 100, 100, 8, Color.BLACK);
                    UIEffectsUtil.draw3DStone(g2d, 60, 40, 8, Color.WHITE);
                    UIEffectsUtil.draw3DStone(g2d, 80, 40, 8, Color.WHITE);
                } else if (gameName.contains("井字棋")) {
                    // 绘制井字棋图标
                    g2d.setColor(UIEffectsUtil.BOARD_COLOR);
                    g2d.fillRect(10, 10, getWidth() - 20, getHeight() - 20);
                    
                    // 绘制棋盘网格
                    g2d.setColor(UIEffectsUtil.BOARD_GRID_COLOR);
                    g2d.setStroke(new BasicStroke(3f));
                    
                    int cellSize = (getWidth() - 40) / 3;
                    for (int i = 1; i < 3; i++) {
                        int pos = 20 + i * cellSize;
                        g2d.drawLine(pos, 20, pos, getHeight() - 20);
                        g2d.drawLine(20, pos, getWidth() - 20, pos);
                    }
                    
                    // 绘制X和O
                    g2d.setColor(Color.BLACK);
                    g2d.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2d.drawLine(35, 35, 65, 65);
                    g2d.drawLine(65, 35, 35, 65);
                    
                    g2d.setColor(Color.WHITE);
                    g2d.drawOval(95, 35, 30, 30);
                    
                    g2d.setColor(Color.BLACK);
                    g2d.drawOval(35, 95, 30, 30);
                } else if (gameName.contains("黑白棋")) {
                    // 绘制黑白棋图标
                    g2d.setColor(UIEffectsUtil.BOARD_COLOR);
                    g2d.fillRect(10, 10, getWidth() - 20, getHeight() - 20);
                    
                    // 绘制棋盘网格
                    UIEffectsUtil.drawCartoonGrid(g2d, 20, 20, 20, 6, 6);
                    
                    // 绘制部分棋子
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
        
        // 游戏描述
        JLabel descriptionLabel = new JLabel("<html><body style='width: 150px; text-align: center;'>" 
                + description + "</body></html>", JLabel.CENTER);
        descriptionLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        descriptionLabel.setForeground(Color.WHITE);
        
        // "开始游戏"提示
        JLabel startLabel = new JLabel("点击开始游戏", JLabel.CENTER);
        startLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        startLabel.setForeground(new Color(255, 255, 255, 200));
        startLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        // 添加组件到卡片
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
     * 启动游戏
     * @param gameType 游戏类型：1-五子棋，2-九宫格井字棋，3-黑白棋
     */
    private void startGame(int gameType) {
        // 记录游戏开始
        String gameRecord = "游戏开始: ";
        switch (gameType) {
            case 1:
                gameRecord += "五子棋 - ";
                break;
            case 2:
                gameRecord += "九宫格井字棋 - ";
                break;
            case 3:
                gameRecord += "黑白棋 - ";
                break;
        }
        gameRecord += player1Name + " vs " + player2Name;
        
        appendGameRecord(gameRecord);
        
        // 启动相应游戏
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
     * 启动五子棋游戏
     */
    private void startGomokuGame() {
        GomokuUI gomokuUI = new GomokuUI(mainFrame, player1Name, player2Name, 
                player1Score, player2Score, this);
        gomokuUI.show();
    }
    
    /**
     * 启动九宫格井字棋游戏
     */
    private void startNineTicTacToeGame() {
        NineTicTacToeUI nineTicTacToeUI = new NineTicTacToeUI(mainFrame, player1Name, player2Name, 
                player1Score, player2Score, this);
        nineTicTacToeUI.show();
    }
    
    /**
     * 启动黑白棋游戏
     */
    private void startReversiGame() {
        ReversiUI reversiUI = new ReversiUI(mainFrame, player1Name, player2Name, 
                player1Score, player2Score, this);
        reversiUI.show();
    }
    
    /**
     * 显示游戏结束的分数板
     * @param winner 获胜者：0-平局，1-玩家1获胜，2-玩家2获胜
     * @param gameType 游戏类型：1-五子棋，2-九宫格井字棋，3-黑白棋
     */
    public void showScoreBoard(int winner, int gameType) {
        // 更新玩家分数
        if (winner == 1) {
            player1Score += 2; // 获胜加2分
            savePlayerRecord(player1Name, player1Score);
        } else if (winner == 2) {
            player2Score += 2; // 获胜加2分
            savePlayerRecord(player2Name, player2Score);
        } else {
            player1Score += 1; // 平局各加1分
            player2Score += 1;
            savePlayerRecord(player1Name, player1Score);
            savePlayerRecord(player2Name, player2Score);
        }
        
        // 记录游戏结果
        String gameResult = "游戏结束: ";
        switch (gameType) {
            case 1:
                gameResult += "五子棋 - ";
                break;
            case 2:
                gameResult += "九宫格井字棋 - ";
                break;
            case 3:
                gameResult += "黑白棋 - ";
                break;
        }
        
        if (winner == 0) {
            gameResult += "平局";
        } else if (winner == 1) {
            gameResult += player1Name + " 获胜";
        } else {
            gameResult += player2Name + " 获胜";
        }
        
        appendGameRecord(gameResult);
        
        // 清空主窗口内容
        mainFrame.getContentPane().removeAll();
        
        // 创建背景面板
        JPanel backgroundPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // 绘制背景图
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        backgroundPanel.setOpaque(false);
        
        // 创建结果面板
        JPanel resultPanel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(255, 255, 255, 220));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // 游戏结果标题
        String titleText;
        Color titleColor;
        
        if (winner == 0) {
            titleText = "游戏平局";
            titleColor = new Color(150, 150, 150);
        } else if (winner == 1) {
            titleText = player1Name + " 获胜！";
            titleColor = UIEffectsUtil.PRIMARY_COLOR;
        } else {
            titleText = player2Name + " 获胜！";
            titleColor = UIEffectsUtil.SECONDARY_COLOR;
        }
        
        JLabel titleLabel = UIEffectsUtil.createCartoonTitle(titleText, 
                new Font("微软雅黑", Font.BOLD, 36), titleColor);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // 玩家得分面板
        JPanel scoresPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        scoresPanel.setOpaque(false);
        
        JPanel player1ScorePanel = createPlayerScorePanel(player1Name, player1Score);
        JPanel player2ScorePanel = createPlayerScorePanel(player2Name, player2Score);
        
        // 高亮获胜者
        if (winner == 1) {
            player1ScorePanel.setBorder(BorderFactory.createLineBorder(UIEffectsUtil.PRIMARY_COLOR, 3, true));
        } else if (winner == 2) {
            player2ScorePanel.setBorder(BorderFactory.createLineBorder(UIEffectsUtil.SECONDARY_COLOR, 3, true));
        }
        
        scoresPanel.add(player1ScorePanel);
        scoresPanel.add(player2ScorePanel);
        
        // 游戏图标
        String gameIcon = "";
        switch (gameType) {
            case 1:
                gameIcon = "五子棋";
                break;
            case 2:
                gameIcon = "九宫格井字棋";
                break;
            case 3:
                gameIcon = "黑白棋";
                break;
        }
        
        JPanel iconPanel = new JPanel();
        iconPanel.setOpaque(false);
        iconPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        JLabel gameTypeLabel = new JLabel(gameIcon, JLabel.CENTER);
        gameTypeLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        gameTypeLabel.setForeground(new Color(80, 80, 80));
        iconPanel.add(gameTypeLabel);
        
        // 按钮面板
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JButton playAgainButton = UIEffectsUtil.createCartoonButton("再玩一次", 150, 50, 
                UIEffectsUtil.PRIMARY_COLOR);
        JButton newGameButton = UIEffectsUtil.createCartoonButton("选择其他游戏", 150, 50, 
                new Color(95, 201, 74));
        JButton exitButton = UIEffectsUtil.createCartoonButton("退出游戏", 150, 50, 
                UIEffectsUtil.SECONDARY_COLOR);
        
        // 添加按钮动画效果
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
        
        // 组装面板
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setOpaque(false);
        
        centerPanel.add(titleLabel);
        centerPanel.add(iconPanel);
        centerPanel.add(scoresPanel);
        centerPanel.add(buttonPanel);
        
        // 居中内容面板
        resultPanel.add(centerPanel, BorderLayout.CENTER);
        
        // 居中结果面板
        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.setOpaque(false);
        wrapperPanel.add(resultPanel);
        
        backgroundPanel.add(wrapperPanel, BorderLayout.CENTER);
        
        // 设置主窗口内容并显示
        mainFrame.getContentPane().add(backgroundPanel);
        mainFrame.revalidate();
        mainFrame.repaint();
        
        // 添加动画效果
        AnimationManager.addBounceAnimation(titleLabel, 20, 1000);
        
        // 添加获胜者突出动画效果
        if (winner == 1) {
            AnimationManager.addBounceAnimation(player1ScorePanel, 10, 800);
        } else if (winner == 2) {
            AnimationManager.addBounceAnimation(player2ScorePanel, 10, 800);
        }
    }
    
    /**
     * 创建玩家得分面板
     */
    private JPanel createPlayerScorePanel(String playerName, int score) {
        JPanel panel = UIEffectsUtil.createCartoonPanel(new BorderLayout(), 
                new Color(240, 248, 255, 200));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // 玩家头像
        BufferedImage avatar = ImageResourceManager.createCartoonAvatar(80, playerName.hashCode());
        JLabel avatarLabel = new JLabel(new ImageIcon(avatar));
        avatarLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // 玩家名称
        JLabel nameLabel = new JLabel(playerName, JLabel.CENTER);
        nameLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        nameLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        
        // 玩家得分
        JLabel scoreLabel = new JLabel("得分: " + score, JLabel.CENTER);
        scoreLabel.setFont(new Font("微软雅黑", Font.BOLD, 22));
        scoreLabel.setForeground(new Color(66, 135, 245));
        
        // 组装面板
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
     * 添加游戏记录
     */
    private void appendGameRecord(String record) {
        try {
            java.io.FileWriter writer = new java.io.FileWriter(
                    recordsFolder + File.separator + "game_history.txt", true);
            java.io.PrintWriter pw = new java.io.PrintWriter(writer);
            
            // 添加时间戳
            java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = dateFormat.format(new java.util.Date());
            
            pw.println("[" + timestamp + "] " + record);
            pw.close();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 运行UI
     */
    public void run() {
        mainFrame.setVisible(true);
    }
} 