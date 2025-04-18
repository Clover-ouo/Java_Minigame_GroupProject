package com.groupproject.game.ui.utils;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 图像资源管理器，负责加载和缓存游戏中使用的图片资源
 */
public class ImageResourceManager {
    // 资源路径常量
    private static final String RESOURCE_PATH = "src/com/groupproject/game/resources/images/";
    
    // 图片资源缓存
    private static Map<String, Image> imageCache = new HashMap<>();
    
    // 用于生成随机卡通头像的参数
    private static final Color[] AVATAR_COLORS = {
            new Color(66, 135, 245),  // 蓝色
            new Color(255, 107, 107), // 红色
            new Color(95, 201, 74),   // 绿色
            new Color(254, 205, 54),  // 黄色
            new Color(147, 101, 184)  // 紫色
    };
    
    private static final String[] AVATAR_SHAPES = {
            "circle", "square", "triangle", "star", "pentagon"
    };
    
    /**
     * 加载图片资源
     * @param filename 文件名
     * @return 图片对象，如果加载失败则返回null
     */
    public static Image loadImage(String filename) {
        // 检查缓存
        if (imageCache.containsKey(filename)) {
            return imageCache.get(filename);
        }
        
        // 加载图片
        try {
            File file = new File(RESOURCE_PATH + filename);
            if (file.exists()) {
                Image image = ImageIO.read(file);
                imageCache.put(filename, image);
                return image;
            } else {
                System.err.println("找不到图片文件: " + filename);
                return null;
            }
        } catch (IOException e) {
            System.err.println("加载图片失败: " + filename);
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 生成卡通棋子图像
     * @param color 棋子颜色
     * @param size 棋子大小
     * @return 棋子图像
     */
    public static BufferedImage createStoneImage(Color color, int size) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 创建3D效果棋子
        int radius = size / 2;
        UIEffectsUtil.draw3DStone(g2d, radius, radius, radius - 2, color);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * 生成卡通棋盘背景
     * @param width 宽度
     * @param height 高度
     * @return 棋盘背景图像
     */
    public static BufferedImage createBoardBackground(int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 绘制木纹背景
        GradientPaint woodGrain = new GradientPaint(
                0, 0, new Color(220, 179, 92),
                width, height, new Color(190, 140, 50)
        );
        g2d.setPaint(woodGrain);
        g2d.fillRect(0, 0, width, height);
        
        // 添加木纹纹理
        g2d.setColor(new Color(160, 120, 40, 50));
        for (int i = 0; i < width; i += 20) {
            g2d.drawLine(i, 0, i + width/3, height);
        }
        
        // 添加边框阴影
        g2d.setColor(new Color(0, 0, 0, 80));
        g2d.fillRect(0, height - 5, width, 5);
        g2d.fillRect(width - 5, 0, 5, height);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * 生成随机卡通头像
     * @param size 头像大小
     * @param seed 随机种子（用户名哈希码）
     * @return 卡通头像图像
     */
    public static BufferedImage createCartoonAvatar(int size, int seed) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 使用种子确定头像样式
        int colorIndex = Math.abs(seed) % AVATAR_COLORS.length;
        int shapeIndex = Math.abs(seed / 10) % AVATAR_SHAPES.length;
        
        Color backgroundColor = AVATAR_COLORS[colorIndex];
        String shape = AVATAR_SHAPES[shapeIndex];
        
        // 绘制背景
        g2d.setColor(backgroundColor);
        
        switch (shape) {
            case "circle":
                g2d.fillOval(0, 0, size, size);
                break;
            case "square":
                g2d.fillRoundRect(0, 0, size, size, size/4, size/4);
                break;
            case "triangle":
                int[] xPoints = {size/2, 0, size};
                int[] yPoints = {0, size, size};
                g2d.fillPolygon(xPoints, yPoints, 3);
                break;
            case "star":
                drawStar(g2d, size/2, size/2, size/2, size/5, 5);
                break;
            case "pentagon":
                drawRegularPolygon(g2d, size/2, size/2, size/2, 5);
                break;
        }
        
        // 绘制简单的表情
        g2d.setColor(Color.WHITE);
        
        // 眼睛
        int eyeSize = size / 6;
        g2d.fillOval(size/3 - eyeSize/2, size/3, eyeSize, eyeSize);
        g2d.fillOval(2*size/3 - eyeSize/2, size/3, eyeSize, eyeSize);
        
        // 嘴巴
        g2d.setStroke(new BasicStroke(eyeSize/2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawArc(size/4, size/2, size/2, size/3, 0, 180);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * 绘制星形
     */
    private static void drawStar(Graphics2D g2d, int centerX, int centerY, int outerRadius, int innerRadius, int numPoints) {
        int[] xPoints = new int[numPoints * 2];
        int[] yPoints = new int[numPoints * 2];
        
        double angleStep = Math.PI / numPoints;
        
        for (int i = 0; i < numPoints * 2; i++) {
            int radius = (i % 2 == 0) ? outerRadius : innerRadius;
            double angle = i * angleStep;
            xPoints[i] = (int) (centerX + radius * Math.sin(angle));
            yPoints[i] = (int) (centerY - radius * Math.cos(angle));
        }
        
        g2d.fillPolygon(xPoints, yPoints, numPoints * 2);
    }
    
    /**
     * 绘制正多边形
     */
    private static void drawRegularPolygon(Graphics2D g2d, int centerX, int centerY, int radius, int sides) {
        int[] xPoints = new int[sides];
        int[] yPoints = new int[sides];
        
        double angleStep = 2 * Math.PI / sides;
        
        for (int i = 0; i < sides; i++) {
            double angle = i * angleStep;
            xPoints[i] = (int) (centerX + radius * Math.sin(angle));
            yPoints[i] = (int) (centerY - radius * Math.cos(angle));
        }
        
        g2d.fillPolygon(xPoints, yPoints, sides);
    }
    
    /**
     * 调整图像大小
     * @param originalImage 原始图像
     * @param width 目标宽度
     * @param height 目标高度
     * @return 调整大小后的图像
     */
    public static Image resizeImage(Image originalImage, int width, int height) {
        BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = resizedImage.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(originalImage, 0, 0, width, height, null);
        g2d.dispose();
        return resizedImage;
    }
    
    /**
     * 准备默认资源目录
     */
    public static void prepareResourceDirectory() {
        File resourceDir = new File(RESOURCE_PATH);
        if (!resourceDir.exists()) {
            resourceDir.mkdirs();
        }
    }
    
    /**
     * 创建默认游戏背景图片
     * @return 背景图片路径
     */
    public static String createDefaultBackground() {
        String filename = "default_background.png";
        File file = new File(RESOURCE_PATH + filename);
        
        if (!file.exists()) {
            try {
                BufferedImage image = UIEffectsUtil.create3DBackground(800, 600, new Color(66, 135, 245));
                ImageIO.write(image, "png", file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        return filename;
    }
    
    /**
     * 生成游戏Logo
     * @param text Logo文本
     * @param width 宽度
     * @param height 高度
     * @return Logo图像
     */
    public static BufferedImage createGameLogo(String text, int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 创建背景
        GradientPaint gradient = new GradientPaint(
                0, 0, new Color(66, 135, 245),
                width, height, new Color(147, 101, 184)
        );
        g2d.setPaint(gradient);
        g2d.fillRoundRect(0, 0, width, height, 30, 30);
        
        // 添加边框
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.setStroke(new BasicStroke(3f));
        g2d.drawRoundRect(3, 3, width - 6, height - 6, 27, 27);
        
        // 绘制文本
        Font font = new Font("微软雅黑", Font.BOLD, 48);
        g2d.setFont(font);
        
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textX = (width - textWidth) / 2;
        int textY = ((height - fm.getHeight()) / 2) + fm.getAscent();
        
        // 绘制文本阴影
        g2d.setColor(new Color(0, 0, 0, 80));
        g2d.drawString(text, textX + 3, textY + 3);
        
        // 绘制文本
        g2d.setColor(Color.WHITE);
        g2d.drawString(text, textX, textY);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * 创建装饰性背景图像
     * @param width 图像宽度
     * @param height 图像高度
     * @param baseColor 基础颜色
     * @return 带有装饰图案的背景图像
     */
    public static BufferedImage createDecorativeBackground(int width, int height, Color baseColor) {
        BufferedImage bgImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = bgImage.createGraphics();
        
        // 设置抗锯齿
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 绘制基础背景
        g2d.setColor(baseColor);
        g2d.fillRect(0, 0, width, height);
        
        // 添加一些随机装饰性圆形
        g2d.setColor(new Color(255, 255, 255, 40)); // 半透明白色
        for (int i = 0; i < 40; i++) {
            int size = 20 + (int)(Math.random() * 100);
            int x = (int)(Math.random() * width);
            int y = (int)(Math.random() * height);
            g2d.fillOval(x, y, size, size);
        }
        
        // 添加一些更小的圆点
        g2d.setColor(new Color(0, 0, 0, 10)); // 非常淡的黑色
        for (int i = 0; i < 100; i++) {
            int size = 2 + (int)(Math.random() * 8);
            int x = (int)(Math.random() * width);
            int y = (int)(Math.random() * height);
            g2d.fillOval(x, y, size, size);
        }
        
        // 添加一些线条
        g2d.setColor(new Color(255, 255, 255, 20));
        g2d.setStroke(new BasicStroke(0.5f));
        for (int i = 0; i < 20; i++) {
            int x1 = (int)(Math.random() * width);
            int y1 = (int)(Math.random() * height);
            int x2 = (int)(Math.random() * width);
            int y2 = (int)(Math.random() * height);
            g2d.drawLine(x1, y1, x2, y2);
        }
        
        g2d.dispose();
        return bgImage;
    }
    
    /**
     * 创建奖杯图标
     * @param width 图标宽度
     * @param height 图标高度
     * @param baseColor 基础颜色
     * @return 奖杯图标图像
     */
    public static BufferedImage createTrophyImage(int width, int height, Color baseColor) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 奖杯底座
        int baseWidth = width * 3/5;
        int baseHeight = height/8;
        int baseX = (width - baseWidth) / 2;
        int baseY = height - baseHeight;
        
        // 绘制底座底部
        g2d.setColor(baseColor.darker());
        g2d.fillRoundRect(baseX, baseY, baseWidth, baseHeight, 5, 5);
        
        // 绘制底座中部
        int midBaseWidth = baseWidth + 10;
        int midBaseHeight = baseHeight/2;
        int midBaseX = (width - midBaseWidth) / 2;
        int midBaseY = baseY - midBaseHeight;
        g2d.setColor(baseColor);
        g2d.fillRoundRect(midBaseX, midBaseY, midBaseWidth, midBaseHeight, 3, 3);
        
        // 绘制奖杯柄
        int stemWidth = width/6;
        int stemHeight = height/4;
        int stemX = (width - stemWidth) / 2;
        int stemY = midBaseY - stemHeight;
        g2d.setColor(baseColor.darker());
        g2d.fillRect(stemX, stemY, stemWidth, stemHeight);
        
        // 绘制奖杯杯身
        int cupWidth = width * 2/3;
        int cupHeight = height/2;
        int cupX = (width - cupWidth) / 2;
        int cupY = stemY - cupHeight + 5; // 稍微重叠一点
        
        // 创建杯身渐变
        GradientPaint cupGradient = new GradientPaint(
                cupX, cupY, baseColor,
                cupX + cupWidth, cupY + cupHeight, baseColor.brighter());
        g2d.setPaint(cupGradient);
        
        // 绘制杯身 - 使用路径来创建杯形
        int arcWidth = cupWidth;
        int arcHeight = cupHeight/3;
        
        // 创建杯身形状
        g2d.fillOval(cupX, cupY, cupWidth, arcHeight); // 顶部椭圆
        
        // 杯身两侧
        int handleWidth = cupWidth/4;
        int handleX1 = cupX - handleWidth/2;
        int handleX2 = cupX + cupWidth - handleWidth/2;
        int handleY = cupY + arcHeight/2;
        int handleHeight = cupHeight/2;
        
        // 杯身两侧弧形
        g2d.fillOval(handleX1, handleY, handleWidth, handleHeight);
        g2d.fillOval(handleX2, handleY, handleWidth, handleHeight);
        
        // 杯身主体
        int bodyWidth = cupWidth * 2/3;
        int bodyX = cupX + (cupWidth - bodyWidth)/2;
        g2d.fillRect(bodyX, cupY + arcHeight/2, bodyWidth, cupHeight - arcHeight/2);
        
        // 添加高光
        g2d.setColor(new Color(255, 255, 255, 80));
        g2d.fillOval(cupX + cupWidth/4, cupY + cupHeight/4, cupWidth/6, cupHeight/6);
        
        // 添加星星装饰
        g2d.setColor(Color.WHITE);
        drawStar(g2d, width/2, cupY + cupHeight/4, width/10, width/20, 5);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * 创建平局图标
     * @param width 图标宽度
     * @param height 图标高度
     * @param baseColor 基础颜色
     * @return 平局图标图像
     */
    public static BufferedImage createDrawImage(int width, int height, Color baseColor) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // 创建平等图标 - 两个相等的圆圈
        int circleSize = width/3;
        int circleY = height/2 - circleSize/2;
        int margin = width/6;
        
        // 第一个圆圈
        int circle1X = margin;
        GradientPaint gradient1 = new GradientPaint(
                circle1X, circleY, baseColor,
                circle1X + circleSize, circleY + circleSize, baseColor.darker());
        g2d.setPaint(gradient1);
        g2d.fillOval(circle1X, circleY, circleSize, circleSize);
        
        // 添加高光
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.fillOval(circle1X + circleSize/4, circleY + circleSize/4, circleSize/4, circleSize/4);
        
        // 第二个圆圈
        int circle2X = width - margin - circleSize;
        GradientPaint gradient2 = new GradientPaint(
                circle2X, circleY, baseColor,
                circle2X + circleSize, circleY + circleSize, baseColor.darker());
        g2d.setPaint(gradient2);
        g2d.fillOval(circle2X, circleY, circleSize, circleSize);
        
        // 添加高光
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.fillOval(circle2X + circleSize/4, circleY + circleSize/4, circleSize/4, circleSize/4);
        
        // 绘制中间的等号
        int equalWidth = width - 2*margin - 2*circleSize;
        int equalHeight = circleSize/4;
        int equalX = circle1X + circleSize + margin/2;
        int equalY1 = height/2 - equalHeight - equalHeight/2;
        int equalY2 = height/2 + equalHeight/2;
        
        g2d.setColor(baseColor.darker());
        g2d.fillRoundRect(equalX, equalY1, equalWidth, equalHeight, 5, 5);
        g2d.fillRoundRect(equalX, equalY2, equalWidth, equalHeight, 5, 5);
        
        g2d.dispose();
        return image;
    }
} 