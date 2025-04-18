package com.groupproject.game.utils;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.Random;

public class ImageResourceManager {

    /**
     * 创建装饰性背景
     * @param width 背景宽度
     * @param height 背景高度
     * @param baseColor 基础颜色
     * @return 创建的背景图像
     */
    public static BufferedImage createDecorativeBackground(int width, int height, Color baseColor) {
        // 创建背景图像
        BufferedImage bgImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = bgImage.createGraphics();
        
        // 启用抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 定义几种颜色用于渐变和装饰
        Color secondColor = new Color(
                Math.max(0, baseColor.getRed() - 30),
                Math.max(0, baseColor.getGreen() - 30),
                Math.max(0, baseColor.getBlue() - 30));
        
        // 创建渐变背景
        GradientPaint gradient = new GradientPaint(0, 0, baseColor, 0, height, secondColor);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, width, height);
        
        // 添加柔和的圆形装饰
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.2f));
        
        // 使用不同大小的圆形创建装饰
        Random random = new Random(System.currentTimeMillis());
        for (int i = 0; i < 25; i++) {
            int size = 30 + random.nextInt(120);
            int x = random.nextInt(width + 100) - 50;
            int y = random.nextInt(height + 100) - 50;
            
            // 随机选择圆形颜色
            int colorChoice = random.nextInt(3);
            if (colorChoice == 0) {
                g2d.setColor(Color.WHITE);
            } else if (colorChoice == 1) {
                g2d.setColor(new Color(255, 255, 255, 150));
            } else {
                // 使用浅色变体
                int r = Math.min(255, baseColor.getRed() + 40);
                int g = Math.min(255, baseColor.getGreen() + 40);
                int b = Math.min(255, baseColor.getBlue() + 40);
                g2d.setColor(new Color(r, g, b, 150));
            }
            
            g2d.fillOval(x, y, size, size);
        }
        
        // 添加一些小装饰点
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
        for (int i = 0; i < 50; i++) {
            int size = 2 + random.nextInt(8);
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            
            g2d.setColor(Color.WHITE);
            g2d.fillOval(x, y, size, size);
        }
        
        g2d.dispose();
        return bgImage;
    }
} 