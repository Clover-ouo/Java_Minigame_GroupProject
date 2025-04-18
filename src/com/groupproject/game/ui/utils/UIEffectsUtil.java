package com.groupproject.game.ui.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;

/**
 * UI特效工具类，提供卡通风格UI、3D效果和动画
 */
public class UIEffectsUtil {
    
    // 色彩方案 - 卡通主题色
    public static final Color PRIMARY_COLOR = new Color(66, 135, 245);
    public static final Color SECONDARY_COLOR = new Color(255, 107, 107);
    public static final Color BACKGROUND_COLOR = new Color(240, 248, 255);
    public static final Color BOARD_COLOR = new Color(250, 218, 141);
    public static final Color BOARD_GRID_COLOR = new Color(90, 60, 30);
    
    // 卡通风格阴影偏移量
    private static final int SHADOW_OFFSET = 4;
    private static final Color SHADOW_COLOR = new Color(0, 0, 0, 80);
    
    /**
     * 创建卡通风格按钮
     * @param text 按钮文本
     * @param width 按钮宽度
     * @param height 按钮高度
     * @param primaryColor 主色调
     * @return 卡通风格的JButton
     */
    public static JButton createCartoonButton(String text, int width, int height, Color primaryColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制阴影
                g2d.setColor(SHADOW_COLOR);
                g2d.fillRoundRect(SHADOW_OFFSET, SHADOW_OFFSET, getWidth() - SHADOW_OFFSET, 
                        getHeight() - SHADOW_OFFSET, 12, 12);
                
                // 绘制背景
                GradientPaint gradient = new GradientPaint(
                        0, 0, primaryColor, 
                        0, getHeight(), primaryColor.darker());
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth() - SHADOW_OFFSET, getHeight() - SHADOW_OFFSET, 12, 12);
                
                // 绘制边框
                g2d.setColor(primaryColor.darker());
                g2d.setStroke(new BasicStroke(2f));
                g2d.drawRoundRect(0, 0, getWidth() - SHADOW_OFFSET - 1, getHeight() - SHADOW_OFFSET - 1, 12, 12);
                
                // 绘制高光效果
                g2d.setColor(new Color(255, 255, 255, 100));
                g2d.fillRoundRect(2, 2, getWidth() - SHADOW_OFFSET - 4, (getHeight() - SHADOW_OFFSET) / 3, 10, 10);
                
                // 绘制文本
                FontMetrics fm = g2d.getFontMetrics();
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("微软雅黑", Font.BOLD, 16));
                
                int textX = (getWidth() - SHADOW_OFFSET - fm.stringWidth(text)) / 2;
                int textY = ((getHeight() - SHADOW_OFFSET) - fm.getHeight()) / 2 + fm.getAscent();
                
                g2d.drawString(text, textX, textY);
                g2d.dispose();
            }
        };
        
        button.setPreferredSize(new Dimension(width, height));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return button;
    }
    
    /**
     * 创建卡通风格面板（带圆角和阴影）
     * @param layout 面板布局
     * @param bgColor 背景颜色
     * @return 卡通风格的JPanel
     */
    public static JPanel createCartoonPanel(LayoutManager layout, Color bgColor) {
        JPanel panel = new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制阴影
                g2d.setColor(SHADOW_COLOR);
                g2d.fillRoundRect(SHADOW_OFFSET, SHADOW_OFFSET, getWidth() - SHADOW_OFFSET, 
                        getHeight() - SHADOW_OFFSET, 20, 20);
                
                // 绘制背景
                g2d.setColor(bgColor);
                g2d.fillRoundRect(0, 0, getWidth() - SHADOW_OFFSET, getHeight() - SHADOW_OFFSET, 20, 20);
                
                // 绘制边框
                g2d.setColor(bgColor.darker());
                g2d.setStroke(new BasicStroke(2f));
                g2d.drawRoundRect(0, 0, getWidth() - SHADOW_OFFSET - 1, getHeight() - SHADOW_OFFSET - 1, 20, 20);
                
                g2d.dispose();
            }
        };
        
        panel.setOpaque(false);
        return panel;
    }
    
    /**
     * 创建3D效果棋子
     * @param g 绘图上下文
     * @param x 中心点x坐标
     * @param y 中心点y坐标
     * @param radius 半径
     * @param stoneColor 棋子颜色
     */
    public static void draw3DStone(Graphics g, int x, int y, int radius, Color stoneColor) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 绘制阴影
        g2d.setColor(new Color(0, 0, 0, 60));
        g2d.fillOval(x - radius + 2, y - radius + 2, radius * 2, radius * 2);
        
        // 创建径向渐变实现3D效果
        Color stoneHighlight = stoneColor.brighter();
        Color stoneShadow = stoneColor.darker().darker();
        
        RadialGradientPaint paint = new RadialGradientPaint(
                new Point(x - radius / 3, y - radius / 3),
                radius * 2,
                new float[]{0.0f, 0.7f, 1.0f},
                new Color[]{stoneHighlight, stoneColor, stoneShadow}
        );
        
        g2d.setPaint(paint);
        g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        
        // 绘制边缘
        g2d.setColor(stoneShadow);
        g2d.setStroke(new BasicStroke(1f));
        g2d.drawOval(x - radius, y - radius, radius * 2, radius * 2);
        
        // 绘制高光点
        g2d.setColor(new Color(255, 255, 255, 180));
        g2d.fillOval(x - radius / 3, y - radius / 3, radius / 2, radius / 2);
        
        g2d.dispose();
    }
    
    /**
     * 创建卡通风格标题
     * @param text 标题文本
     * @param font 字体
     * @param textColor 文本颜色
     * @return 卡通风格的JLabel
     */
    public static JLabel createCartoonTitle(String text, Font font, Color textColor) {
        JLabel label = new JLabel(text, SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制文本阴影
                g2d.setFont(font);
                g2d.setColor(SHADOW_COLOR);
                FontMetrics fm = g2d.getFontMetrics();
                int textWidth = fm.stringWidth(text);
                int x = (getWidth() - textWidth) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                
                g2d.drawString(text, x + 2, y + 2);
                
                // 绘制文本
                g2d.setColor(textColor);
                g2d.drawString(text, x, y);
                
                g2d.dispose();
            }
        };
        
        label.setFont(font);
        label.setForeground(textColor);
        
        return label;
    }
    
    /**
     * 创建棋盘单元格网格（带卡通效果）
     * @param g 绘图上下文
     * @param x 左上角x坐标
     * @param y 左上角y坐标
     * @param cellSize 单元格大小
     * @param rows 行数
     * @param cols 列数
     */
    public static void drawCartoonGrid(Graphics g, int x, int y, int cellSize, int rows, int cols) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 设置线条样式
        g2d.setColor(BOARD_GRID_COLOR);
        g2d.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        // 绘制网格
        for (int i = 0; i < rows; i++) {
            g2d.drawLine(x, y + i * cellSize, x + (cols - 1) * cellSize, y + i * cellSize);
        }
        
        for (int i = 0; i < cols; i++) {
            g2d.drawLine(x + i * cellSize, y, x + i * cellSize, y + (rows - 1) * cellSize);
        }
        
        g2d.dispose();
    }
    
    /**
     * 创建3D效果背景
     * @param width 宽度
     * @param height 高度
     * @param baseColor 基础颜色
     * @return 渐变背景图像
     */
    public static BufferedImage create3DBackground(int width, int height, Color baseColor) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 创建背景渐变
        GradientPaint gradient = new GradientPaint(
                0, 0, baseColor.brighter(),
                width, height, baseColor.darker()
        );
        
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, width, height);
        
        // 添加纹理效果
        g2d.setColor(new Color(255, 255, 255, 10));
        for (int i = 0; i < height; i += 5) {
            g2d.drawLine(0, i, width, i);
        }
        
        g2d.dispose();
        return image;
    }
    
    /**
     * 创建一个简单的弹跳动画效果
     * @param component 要添加动画的组件
     */
    public static void addBounceEffect(JComponent component) {
        Timer timer = new Timer(50, null);
        final int[] step = {0};
        final int totalSteps = 10;
        
        timer.addActionListener(e -> {
            int originalHeight = component.getPreferredSize().height;
            int bounce = (int) (Math.sin(Math.PI * step[0] / totalSteps) * 10);
            
            component.setSize(component.getWidth(), originalHeight + bounce);
            component.revalidate();
            
            step[0]++;
            if (step[0] >= totalSteps) {
                timer.stop();
                component.setSize(component.getWidth(), originalHeight);
                component.revalidate();
            }
        });
        
        timer.start();
    }
    
    /**
     * 创建棋子放置动画
     * @param panel 棋盘面板
     * @param x 中心点x坐标
     * @param y 中心点y坐标
     * @param radius 半径
     * @param stoneColor 棋子颜色
     */
    public static void addStoneDropAnimation(JPanel panel, int x, int y, int radius, Color stoneColor) {
        Timer timer = new Timer(30, null);
        final int[] step = {0};
        final int totalSteps = 10;
        
        timer.addActionListener(e -> {
            float scale = 1.0f + (float) (totalSteps - step[0]) / totalSteps * 0.5f;
            int currentRadius = (int) (radius * scale);
            
            panel.repaint();
            step[0]++;
            
            if (step[0] >= totalSteps) {
                timer.stop();
                panel.repaint();
            }
        });
        
        timer.start();
    }
} 