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
 * Image Resource Manager, responsible for loading and caching images used in the game
 */
public class ImageResourceManager {
    // Resource path constants
    private static final String RESOURCE_PATH = "src/com/groupproject/game/resources/images/";
    
    // Image resource cache
    private static Map<String, Image> imageCache = new HashMap<>();
    
    // Parameters for generating random cartoon avatars
    private static final Color[] AVATAR_COLORS = {
            new Color(66, 135, 245),  // Blue
            new Color(255, 107, 107), // Red
            new Color(95, 201, 74),   // Green
            new Color(254, 205, 54),  // Yellow
            new Color(147, 101, 184)  // Purple
    };
    
    private static final String[] AVATAR_SHAPES = {
            "circle", "square", "triangle", "star", "pentagon"
    };
    
    /**
     * Load an image resource
     * @param filename File name
     * @return Image object, returns null if loading fails
     */
    public static Image loadImage(String filename) {
        // Check cache
        if (imageCache.containsKey(filename)) {
            return imageCache.get(filename);
        }
        
        // Load image
        try {
            File file = new File(RESOURCE_PATH + filename);
            if (file.exists()) {
                Image image = ImageIO.read(file);
                imageCache.put(filename, image);
                return image;
            } else {
                System.err.println("Image file not found: " + filename);
                return null;
            }
        } catch (IOException e) {
            System.err.println("Failed to load image: " + filename);
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Generate cartoon stone image
     * @param color Stone color
     * @param size Stone size
     * @return Stone image
     */
    public static BufferedImage createStoneImage(Color color, int size) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Create 3D effect stone
        int radius = size / 2;
        UIEffectsUtil.draw3DStone(g2d, radius, radius, radius - 2, color);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * Generate cartoon board background
     * @param width Width
     * @param height Height
     * @return Board background image
     */
    public static BufferedImage createBoardBackground(int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw wood grain background
        GradientPaint woodGrain = new GradientPaint(
                0, 0, new Color(220, 179, 92),
                width, height, new Color(190, 140, 50)
        );
        g2d.setPaint(woodGrain);
        g2d.fillRect(0, 0, width, height);
        
        // Add wood grain texture
        g2d.setColor(new Color(160, 120, 40, 50));
        for (int i = 0; i < width; i += 20) {
            g2d.drawLine(i, 0, i + width/3, height);
        }
        
        // Add border shadow
        g2d.setColor(new Color(0, 0, 0, 80));
        g2d.fillRect(0, height - 5, width, 5);
        g2d.fillRect(width - 5, 0, 5, height);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * Generate random cartoon avatar
     * @param size Avatar size
     * @param seed Random seed (username hash code)
     * @return Cartoon avatar image
     */
    public static BufferedImage createCartoonAvatar(int size, int seed) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Use seed to determine avatar style
        int colorIndex = Math.abs(seed) % AVATAR_COLORS.length;
        int shapeIndex = Math.abs(seed / 10) % AVATAR_SHAPES.length;
        
        Color backgroundColor = AVATAR_COLORS[colorIndex];
        String shape = AVATAR_SHAPES[shapeIndex];
        
        // Draw background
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
        
        // Draw simple expression
        g2d.setColor(Color.WHITE);
        
        // Eyes
        int eyeSize = size / 6;
        g2d.fillOval(size/3 - eyeSize/2, size/3, eyeSize, eyeSize);
        g2d.fillOval(2*size/3 - eyeSize/2, size/3, eyeSize, eyeSize);
        
        // Mouth
        g2d.setStroke(new BasicStroke(eyeSize/2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawArc(size/4, size/2, size/2, size/3, 0, 180);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * Draw star shape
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
     * Draw regular polygon
     */
    private static void drawRegularPolygon(Graphics2D g2d, int centerX, int centerY, int radius, int sides) {
        int[] xPoints = new int[sides];
        int[] yPoints = new int[sides];
        
        for (int i = 0; i < sides; i++) {
            double angle = 2.0 * Math.PI * i / sides;
            xPoints[i] = (int) (centerX + radius * Math.cos(angle));
            yPoints[i] = (int) (centerY + radius * Math.sin(angle));
        }
        
        g2d.fillPolygon(xPoints, yPoints, sides);
    }
    
    /**
     * Adjust image size
     * @param originalImage Original image
     * @param width Target width
     * @param height Target height
     * @return Adjusted image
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
     * Prepare default resource directory
     */
    public static void prepareResourceDirectory() {
        File resourceDir = new File(RESOURCE_PATH);
        if (!resourceDir.exists()) {
            resourceDir.mkdirs();
        }
    }
    
    /**
     * Create default game background image
     * @return Background image path
     */
    public static String createDefaultBackground() {
        String filename = "default_background.png";
        File outputFile = new File(RESOURCE_PATH + filename);
        
        // If the file already exists, return the path
        if (outputFile.exists()) {
            return filename;
        }
        
        // Create the directory if it doesn't exist
        File parentDir = outputFile.getParentFile();
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }
        
        // Create a default background
        int width = 1280;
        int height = 720;
        BufferedImage background = createDecorativeBackground(width, height, new Color(30, 30, 50));
        
        try {
            ImageIO.write(background, "PNG", outputFile);
            return filename;
        } catch (IOException e) {
            System.err.println("Failed to save default background: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Create game logo
     * @param text Logo text
     * @param width Width
     * @param height Height
     * @return Logo image
     */
    public static BufferedImage createGameLogo(String text, int width, int height) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Create background
        GradientPaint gradient = new GradientPaint(
                0, 0, new Color(66, 135, 245),
                width, height, new Color(147, 101, 184)
        );
        g2d.setPaint(gradient);
        g2d.fillRoundRect(0, 0, width, height, 30, 30);
        
        // Add border
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.setStroke(new BasicStroke(3f));
        g2d.drawRoundRect(3, 3, width - 6, height - 6, 27, 27);
        
        // Draw text
        Font font = new Font("微软雅黑", Font.BOLD, 48);
        g2d.setFont(font);
        
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textX = (width - textWidth) / 2;
        int textY = ((height - fm.getHeight()) / 2) + fm.getAscent();
        
        // Draw text shadow
        g2d.setColor(new Color(0, 0, 0, 80));
        g2d.drawString(text, textX + 3, textY + 3);
        
        // Draw text
        g2d.setColor(Color.WHITE);
        g2d.drawString(text, textX, textY);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * Create decorative background image
     * @param width Image width
     * @param height Image height
     * @param baseColor Base color
     * @return Background image with decorative pattern
     */
    public static BufferedImage createDecorativeBackground(int width, int height, Color baseColor) {
        BufferedImage bgImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = bgImage.createGraphics();
        
        // Set anti-aliasing
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw base background
        g2d.setColor(baseColor);
        g2d.fillRect(0, 0, width, height);
        
        // Add some random decorative circles
        g2d.setColor(new Color(255, 255, 255, 40)); // Semi-transparent white
        for (int i = 0; i < 40; i++) {
            int size = 20 + (int)(Math.random() * 100);
            int x = (int)(Math.random() * width);
            int y = (int)(Math.random() * height);
            g2d.fillOval(x, y, size, size);
        }
        
        // Add some smaller dots
        g2d.setColor(new Color(0, 0, 0, 10)); // Very faint black
        for (int i = 0; i < 100; i++) {
            int size = 2 + (int)(Math.random() * 8);
            int x = (int)(Math.random() * width);
            int y = (int)(Math.random() * height);
            g2d.fillOval(x, y, size, size);
        }
        
        // Add some lines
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
     * Create trophy icon
     * @param width Icon width
     * @param height Icon height
     * @param baseColor Base color
     * @return Trophy icon image
     */
    public static BufferedImage createTrophyImage(int width, int height, Color baseColor) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Trophy base
        int baseWidth = width * 3/5;
        int baseHeight = height/8;
        int baseX = (width - baseWidth) / 2;
        int baseY = height - baseHeight;
        
        // Draw base bottom
        g2d.setColor(baseColor.darker());
        g2d.fillRoundRect(baseX, baseY, baseWidth, baseHeight, 5, 5);
        
        // Draw base middle
        int midBaseWidth = baseWidth + 10;
        int midBaseHeight = baseHeight/2;
        int midBaseX = (width - midBaseWidth) / 2;
        int midBaseY = baseY - midBaseHeight;
        g2d.setColor(baseColor);
        g2d.fillRoundRect(midBaseX, midBaseY, midBaseWidth, midBaseHeight, 3, 3);
        
        // Draw trophy stem
        int stemWidth = width/6;
        int stemHeight = height/4;
        int stemX = (width - stemWidth) / 2;
        int stemY = midBaseY - stemHeight;
        g2d.setColor(baseColor.darker());
        g2d.fillRect(stemX, stemY, stemWidth, stemHeight);
        
        // Draw trophy cup
        int cupWidth = width * 2/3;
        int cupHeight = height/2;
        int cupX = (width - cupWidth) / 2;
        int cupY = stemY - cupHeight + 5; // Slightly overlap
        
        // Create cup gradient
        GradientPaint cupGradient = new GradientPaint(
                cupX, cupY, baseColor,
                cupX + cupWidth, cupY + cupHeight, baseColor.brighter());
        g2d.setPaint(cupGradient);
        
        // Draw cup - Use path to create cup shape
        int arcWidth = cupWidth;
        int arcHeight = cupHeight/3;
        
        // Create cup shape
        g2d.fillOval(cupX, cupY, cupWidth, arcHeight); // Top ellipse
        
        // Cup sides
        int handleWidth = cupWidth/4;
        int handleX1 = cupX - handleWidth/2;
        int handleX2 = cupX + cupWidth - handleWidth/2;
        int handleY = cupY + arcHeight/2;
        int handleHeight = cupHeight/2;
        
        // Cup sides curves
        g2d.fillOval(handleX1, handleY, handleWidth, handleHeight);
        g2d.fillOval(handleX2, handleY, handleWidth, handleHeight);
        
        // Cup body
        int bodyWidth = cupWidth * 2/3;
        int bodyX = cupX + (cupWidth - bodyWidth)/2;
        g2d.fillRect(bodyX, cupY + arcHeight/2, bodyWidth, cupHeight - arcHeight/2);
        
        // Add highlight
        g2d.setColor(new Color(255, 255, 255, 80));
        g2d.fillOval(cupX + cupWidth/4, cupY + cupHeight/4, cupWidth/6, cupHeight/6);
        
        // Add star decoration
        g2d.setColor(Color.WHITE);
        drawStar(g2d, width/2, cupY + cupHeight/4, width/10, width/20, 5);
        
        g2d.dispose();
        return image;
    }
    
    /**
     * Create draw icon
     * @param width Icon width
     * @param height Icon height
     * @param baseColor Base color
     * @return Draw icon image
     */
    public static BufferedImage createDrawImage(int width, int height, Color baseColor) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Create equal icon - Two equal circles
        int circleSize = width/3;
        int circleY = height/2 - circleSize/2;
        int margin = width/6;
        
        // First circle
        int circle1X = margin;
        GradientPaint gradient1 = new GradientPaint(
                circle1X, circleY, baseColor,
                circle1X + circleSize, circleY + circleSize, baseColor.darker());
        g2d.setPaint(gradient1);
        g2d.fillOval(circle1X, circleY, circleSize, circleSize);
        
        // Add highlight
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.fillOval(circle1X + circleSize/4, circleY + circleSize/4, circleSize/4, circleSize/4);
        
        // Second circle
        int circle2X = width - margin - circleSize;
        GradientPaint gradient2 = new GradientPaint(
                circle2X, circleY, baseColor,
                circle2X + circleSize, circleY + circleSize, baseColor.darker());
        g2d.setPaint(gradient2);
        g2d.fillOval(circle2X, circleY, circleSize, circleSize);
        
        // Add highlight
        g2d.setColor(new Color(255, 255, 255, 100));
        g2d.fillOval(circle2X + circleSize/4, circleY + circleSize/4, circleSize/4, circleSize/4);
        
        // Draw middle equal sign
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
    
    /**
     * Create game icon
     * @param gameType Game type
     * @param size Icon size
     * @return Game icon image
     */
    public static BufferedImage createGameIcon(String gameType, int size) {
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Set basic attributes
        int padding = size / 8;
        int iconSize = size - 2 * padding;
        
        // Draw different icons based on game type
        switch (gameType) {
            case "Space Invaders":
                drawSpaceInvaderIcon(g2d, padding, padding, iconSize, iconSize);
                break;
            case "Brick Breaker":
                drawBrickBreakerIcon(g2d, padding, padding, iconSize, iconSize);
                break;
            case "Single Player":
                drawSinglePlayerIcon(g2d, padding, padding, iconSize, iconSize);
                break;
            case "Multi Player":
                drawMultiPlayerIcon(g2d, padding, padding, iconSize, iconSize);
                break;
            default:
                // Default draw game controller icon
                drawDefaultGameIcon(g2d, padding, padding, iconSize, iconSize);
                break;
        }
        
        g2d.dispose();
        return image;
    }
    
    /**
     * Draw Space Invaders icon
     */
    private static void drawSpaceInvaderIcon(Graphics2D g2d, int x, int y, int width, int height) {
        // Space Invader icon
        g2d.setColor(new Color(50, 205, 50));
        
        // Draw Space Invader head
        int headWidth = width * 3 / 4;
        int headHeight = height / 3;
        g2d.fillRect(x + (width - headWidth) / 2, y, headWidth, headHeight);
        
        // Draw Space Invader eyes
        g2d.setColor(Color.BLACK);
        int eyeSize = headWidth / 6;
        int eyeY = y + headHeight / 3;
        g2d.fillOval(x + width / 3 - eyeSize / 2, eyeY, eyeSize, eyeSize);
        g2d.fillOval(x + width * 2 / 3 - eyeSize / 2, eyeY, eyeSize, eyeSize);
        
        // Draw Space Invader body
        g2d.setColor(new Color(50, 205, 50));
        int bodyWidth = width;
        int bodyHeight = height * 2 / 3;
        g2d.fillRect(x, y + headHeight, bodyWidth, bodyHeight);
        
        // Draw Space Invader antenna
        int antennaWidth = width / 8;
        int antennaHeight = height / 6;
        g2d.fillRect(x + width / 4 - antennaWidth / 2, y - antennaHeight, antennaWidth, antennaHeight);
        g2d.fillRect(x + width * 3 / 4 - antennaWidth / 2, y - antennaHeight, antennaWidth, antennaHeight);
        
        // Draw Space Invader legs
        int legWidth = width / 6;
        int legHeight = height / 4;
        
        // Left legs
        g2d.fillRect(x, y + height - legHeight, legWidth, legHeight);
        g2d.fillRect(x + legWidth * 2, y + height - legHeight, legWidth, legHeight);
        
        // Right legs
        g2d.fillRect(x + width - legWidth, y + height - legHeight, legWidth, legHeight);
        g2d.fillRect(x + width - legWidth * 3, y + height - legHeight, legWidth, legHeight);
    }
    
    /**
     * Draw Brick Breaker icon
     */
    private static void drawBrickBreakerIcon(Graphics2D g2d, int x, int y, int width, int height) {
        // Background
        g2d.setColor(new Color(240, 240, 240));
        g2d.fillRect(x, y, width, height);
        
        // Draw bricks
        int brickWidth = width / 4;
        int brickHeight = height / 8;
        int rows = 3;
        int cols = 4;
        
        Color[] brickColors = {
                new Color(255, 0, 0),    // Red
                new Color(255, 165, 0),  // Orange
                new Color(255, 255, 0),  // Yellow
                new Color(0, 255, 0),    // Green
                new Color(0, 0, 255),    // Blue
                new Color(128, 0, 128)   // Purple
        };
        
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                g2d.setColor(brickColors[(row * cols + col) % brickColors.length]);
                g2d.fillRect(x + col * brickWidth, y + row * brickHeight, brickWidth, brickHeight);
                
                // Brick border
                g2d.setColor(new Color(100, 100, 100));
                g2d.drawRect(x + col * brickWidth, y + row * brickHeight, brickWidth, brickHeight);
            }
        }
        
        // Draw paddle
        int paddleWidth = width / 3;
        int paddleHeight = height / 15;
        int paddleY = y + height - paddleHeight - height / 15;
        g2d.setColor(new Color(70, 130, 180));
        g2d.fillRoundRect(x + (width - paddleWidth) / 2, paddleY, paddleWidth, paddleHeight, paddleHeight, paddleHeight);
        
        // Draw ball
        int ballSize = width / 10;
        g2d.setColor(new Color(255, 69, 0));
        g2d.fillOval(x + width / 2 - ballSize / 2, paddleY - ballSize - 5, ballSize, ballSize);
    }
    
    /**
     * Draw Single Player icon
     */
    private static void drawSinglePlayerIcon(Graphics2D g2d, int x, int y, int width, int height) {
        // Background
        g2d.setColor(new Color(220, 220, 220));
        g2d.fillRoundRect(x, y, width, height, 10, 10);
        
        // Head
        int headSize = width / 3;
        int headX = x + width / 2 - headSize / 2;
        int headY = y + height / 5;
        g2d.setColor(new Color(255, 200, 150));
        g2d.fillOval(headX, headY, headSize, headSize);
        
        // Body
        int bodyWidth = width / 2;
        int bodyHeight = height / 2;
        int bodyX = x + width / 2 - bodyWidth / 2;
        int bodyY = headY + headSize;
        g2d.setColor(new Color(30, 144, 255));
        g2d.fillRoundRect(bodyX, bodyY, bodyWidth, bodyHeight, 5, 5);
        
        // Controller
        int controllerWidth = width / 2;
        int controllerHeight = height / 6;
        int controllerX = x + width / 2 - controllerWidth / 2;
        int controllerY = bodyY + bodyHeight / 2;
        g2d.setColor(new Color(50, 50, 50));
        g2d.fillRoundRect(controllerX, controllerY, controllerWidth, controllerHeight, 5, 5);
        
        // Controller buttons
        int buttonSize = controllerWidth / 8;
        g2d.setColor(new Color(200, 200, 200));
        g2d.fillOval(controllerX + controllerWidth / 4 - buttonSize / 2, 
                    controllerY + controllerHeight / 2 - buttonSize / 2, 
                    buttonSize, buttonSize);
        g2d.fillOval(controllerX + controllerWidth * 3 / 4 - buttonSize / 2, 
                    controllerY + controllerHeight / 2 - buttonSize / 2, 
                    buttonSize, buttonSize);
    }
    
    /**
     * Draw Multi Player icon
     */
    private static void drawMultiPlayerIcon(Graphics2D g2d, int x, int y, int width, int height) {
        // Background
        g2d.setColor(new Color(220, 220, 220));
        g2d.fillRoundRect(x, y, width, height, 10, 10);
        
        int headSize = width / 4;
        int bodyWidth = width / 3;
        int bodyHeight = height / 2;
        
        // First player
        int player1X = x + width / 3 - bodyWidth / 2;
        
        // Head
        g2d.setColor(new Color(255, 200, 150));
        g2d.fillOval(player1X - headSize / 2, y + height / 5, headSize, headSize);
        
        // Body
        g2d.setColor(new Color(30, 144, 255));
        g2d.fillRoundRect(player1X - bodyWidth / 2, y + height / 5 + headSize, 
                         bodyWidth, bodyHeight, 5, 5);
        
        // Second player
        int player2X = x + width * 2 / 3;
        
        // Head
        g2d.setColor(new Color(255, 200, 150));
        g2d.fillOval(player2X - headSize / 2, y + height / 5, headSize, headSize);
        
        // Body
        g2d.setColor(new Color(255, 69, 0));
        g2d.fillRoundRect(player2X - bodyWidth / 2, y + height / 5 + headSize, 
                         bodyWidth, bodyHeight, 5, 5);
        
        // VS symbol
        g2d.setColor(new Color(50, 50, 50));
        g2d.setFont(new Font("Arial", Font.BOLD, width / 6));
        FontMetrics fm = g2d.getFontMetrics();
        String vs = "VS";
        int vsWidth = fm.stringWidth(vs);
        g2d.drawString(vs, x + width / 2 - vsWidth / 2, y + height / 2 + fm.getAscent() / 2);
    }
    
    /**
     * Draw default game icon
     */
    private static void drawDefaultGameIcon(Graphics2D g2d, int x, int y, int width, int height) {
        // Controller body
        g2d.setColor(new Color(50, 50, 50));
        g2d.fillRoundRect(x, y + height / 4, width, height / 2, 20, 20);
        
        // D-pad
        int dpadSize = width / 4;
        int dpadX = x + width / 4 - dpadSize / 2;
        int dpadY = y + height / 2 - dpadSize / 2;
        
        g2d.setColor(new Color(30, 30, 30));
        g2d.fillRect(dpadX, dpadY, dpadSize, dpadSize);
        
        // Buttons
        int buttonSize = width / 10;
        int buttonAreaX = x + width * 3 / 4 - buttonSize;
        int buttonAreaY = y + height / 2 - buttonSize;
        
        // A button
        g2d.setColor(new Color(255, 0, 0));
        g2d.fillOval(buttonAreaX + buttonSize, buttonAreaY, buttonSize, buttonSize);
        
        // B button
        g2d.setColor(new Color(0, 255, 0));
        g2d.fillOval(buttonAreaX, buttonAreaY + buttonSize, buttonSize, buttonSize);
        
        // X button
        g2d.setColor(new Color(0, 0, 255));
        g2d.fillOval(buttonAreaX, buttonAreaY - buttonSize, buttonSize, buttonSize);
        
        // Y button
        g2d.setColor(new Color(255, 255, 0));
        g2d.fillOval(buttonAreaX - buttonSize, buttonAreaY, buttonSize, buttonSize);
    }
} 