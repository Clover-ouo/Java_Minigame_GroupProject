package com.groupproject.game.singleplayergames.spaceInvadersGame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class SpaceInvaders extends JPanel implements ActionListener, KeyListener {
    // Board dimensions
    private final int tileSize = 32;
    private final int rows = 16;
    private final int columns = 16;
    private final int boardWidth = tileSize * columns;
    private final int boardHeight = tileSize * rows;

    // Game entities
    private Ship ship;
    private ArrayList<Alien> aliens;
    private ArrayList<Bullet> bullets;

    // Player and score
    private final String playerName;
    private int highScore = 0;
    private int score = 0;
    private boolean gameOver = false;

    // Alien configuration
    private int alienRows = 2;
    private int alienColumns = 3;
    private int alienCount = 0;
    private int alienVelocityX = 1;
    private final int alienWidth = tileSize * 2;
    private final int alienHeight = tileSize;

    // Bullet configuration
    private final int bulletWidth = tileSize / 8;
    private final int bulletHeight = tileSize / 2;
    private final int bulletVelocityY = -10;

    // Images
    private ArrayList<Image> alienImgArray;
    private Image shipImg;

    // Game timer
    private Timer gameLoop;

    public SpaceInvaders(String playerName) {
        this.playerName = playerName;
        loadHighScore();
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(this);

        // Load images
        try {
            shipImg = new ImageIcon(getClass().getResource("/com/groupproject/game/resources/images/ship.png")).getImage();
            Image alienImg = new ImageIcon(getClass().getResource("/com/groupproject/game/resources/images/alien.png")).getImage();
            Image alienCyanImg = new ImageIcon(getClass().getResource("/com/groupproject/game/resources/images/alien-cyan.png")).getImage();
            Image alienMagentaImg = new ImageIcon(getClass().getResource("/com/groupproject/game/resources/images/alien-magenta.png")).getImage();
            Image alienYellowImg = new ImageIcon(getClass().getResource("/com/groupproject/game/resources/images/alien-yellow.png")).getImage();

            alienImgArray = new ArrayList<>();
            alienImgArray.add(alienImg);
            alienImgArray.add(alienCyanImg);
            alienImgArray.add(alienMagentaImg);
            alienImgArray.add(alienYellowImg);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading images!");
            System.exit(1);
        }

        // Initialize game objects
        int shipX = tileSize * columns / 2 - tileSize;
        int shipY = tileSize * rows - tileSize * 2;
        ship = new Ship(shipX, shipY, tileSize*2, tileSize, shipImg, tileSize);
        aliens = new ArrayList<>();
        bullets = new ArrayList<>();

        // Set up game timer
        gameLoop = new Timer(1000 / 60, this);
        createAliens();
        gameLoop.start();
    }

    private void loadHighScore() {
        File scoresDir = new File("scores");
        if (!scoresDir.exists()) scoresDir.mkdir();

        File scoreFile = new File(scoresDir, playerName + ".txt");
        if (scoreFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(scoreFile))) {
                String line = reader.readLine();
                if (line != null) highScore = Integer.parseInt(line.trim());
            } catch (IOException | NumberFormatException e) {
                System.err.println("Error reading high score: " + e.getMessage());
            }
        }
    }

    private void saveHighScore() {
        File scoresDir = new File("scores");
        if (!scoresDir.exists()) scoresDir.mkdir();

        try (PrintWriter writer = new PrintWriter(new File(scoresDir, playerName + ".txt"))) {
            writer.println(highScore);
        } catch (IOException e) {
            System.err.println("Error saving high score: " + e.getMessage());
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        // Draw ship
        ship.draw(g);

        // Draw aliens
        for (Alien alien : aliens) {
            alien.draw(g);
        }

        // Draw bullets
        g.setColor(Color.WHITE);
        for (Bullet bullet : bullets) {
            if (bullet.isAlive()) {
                g.fillRect(bullet.getX(), bullet.getY(), bullet.getWidth(), bullet.getHeight());
            }
        }

        // Draw scores
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 30);
        g.drawString("High Score: " + highScore, 10, 60);

        // Draw game over message
        if (gameOver) {
            Font gameOverFont = new Font("Arial", Font.BOLD, 48);
            FontMetrics metrics = g.getFontMetrics(gameOverFont);

            String text = "GAME OVER";
            int x = (boardWidth - metrics.stringWidth(text)) / 2;
            int y = (boardHeight - metrics.getHeight()) / 2 + metrics.getAscent();

            g.setFont(gameOverFont);
            g.setColor(Color.RED);
            g.drawString(text, x, y);

            Font restartFont = new Font("Arial", Font.PLAIN, 24);
            metrics = g.getFontMetrics(restartFont);
            text = "Press ENTER to restart";
            x = (boardWidth - metrics.stringWidth(text)) / 2;
            y += metrics.getHeight() + 10;

            g.setFont(restartFont);
            g.drawString(text, x, y);
        }
    }

    private void move() {
        // Alien movement
        boolean hitWall = false;

        for (Alien alien : aliens) {
            if (alien.isAlive()) {
                // Update alien position first
                alien.setX(alien.getX() + alienVelocityX);

                // Check wall collision after movement
                if (alien.getX() + alien.getWidth() >= boardWidth || alien.getX() <= 0) {
                    hitWall = true;
                }
            }
        }

        // Handle wall collision
        if (hitWall) {
            alienVelocityX *= -1;

            // Adjust positions and move down
            for (Alien alien : aliens) {
                if (alien.isAlive()) {
                    // Move back by 2 steps in new direction
                    alien.setX(alien.getX() + alienVelocityX * 2);
                    // Move down one row
                    alien.setY(alien.getY() + alienHeight);

                    // Original game over condition check
                    if (alien.getY() >= ship.getY()) {
                        gameOver = true;
                    }
                }
            }
        }

        // Bullet movement and collision
        for (Bullet bullet : new ArrayList<>(bullets)) {  // Use copy to avoid concurrent modification
            if (bullet.isAlive()) {
                bullet.update();

                // Remove bullets that go off screen
                if (bullet.getY() < 0) {
                    bullet.setAlive(false);
                    continue;
                }

                // Check collisions
                for (Alien alien : aliens) {
                    if (alien.isAlive() && detectCollision(bullet, alien)) {
                        bullet.setAlive(false);
                        alien.setAlive(false);
                        alienCount--;
                        score += 100;
                        break;  // One bullet can only hit one alien
                    }
                }
            }
        }

        // Clean up dead bullets
        bullets.removeIf(bullet -> !bullet.isAlive());

        // Next level
        if (alienCount == 0) {
            score += alienColumns * alienRows * 100;
            alienColumns = Math.min(alienColumns + 1, columns/2 - 2);
            alienRows = Math.min(alienRows + 1, rows - 6);
            aliens.clear();
            bullets.clear();
            createAliens();
        }
    }

    private void createAliens() {
        Random random = new Random();
        for (int c = 0; c < alienColumns; c++) {
            for (int r = 0; r < alienRows; r++) {
                Image img = alienImgArray.get(random.nextInt(alienImgArray.size()));
                Alien alien = new Alien(
                        tileSize + c * alienWidth,
                        tileSize + r * alienHeight,
                        alienWidth,
                        alienHeight,
                        img
                );
                alien.setVelocityX(alienVelocityX);
                aliens.add(alien);
            }
        }
        alienCount = (int) aliens.stream().filter(GameObject::isAlive).count();
    }

    private boolean detectCollision(GameObject a, GameObject b) {
        return a.getX() < b.getX() + b.getWidth() &&
                a.getX() + a.getWidth() > b.getX() &&
                a.getY() < b.getY() + b.getHeight() &&
                a.getY() + a.getHeight() > b.getY();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            move();
            repaint();
        } else {
            if (score > highScore) {
                highScore = score;
                saveHighScore();
            }
            gameLoop.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {
        if (gameOver) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                // Reset game state
                ship.resetPosition();
                bullets.clear();
                aliens.clear();
                gameOver = false;
                score = 0;
                alienColumns = 3;
                alienRows = 2;
                alienVelocityX = 1;
                createAliens();
                gameLoop.start();
            }
        } else {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    ship.moveLeft(0);
                    break;
                case KeyEvent.VK_RIGHT:
                    ship.moveRight(boardWidth);
                    break;
                case KeyEvent.VK_SPACE:
                    bullets.add(new Bullet(
                            ship.getX() + ship.getWidth() * 15/32,
                            ship.getY(),
                            bulletWidth,
                            bulletHeight,
                            bulletVelocityY
                    ));
                    break;
            }
        }
    }
}