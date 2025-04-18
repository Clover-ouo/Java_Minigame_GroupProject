package com.groupproject.game.singleplayergames.spaceInvadersGame;


import com.groupproject.game.singleplayergames.ScoreManager;
import com.groupproject.game.singleplayergames.spaceInvadersGame.object.Alien;
import com.groupproject.game.singleplayergames.spaceInvadersGame.object.Bullet;
import com.groupproject.game.singleplayergames.spaceInvadersGame.object.Ship;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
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

    // Game state
    private ScoreManager scoreManager;
    private boolean gameRunning = false;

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

    private static final int DELAY = 15;
    private static final int ALIEN_SCORE = 10;
    
    private Timer timer;
    private boolean leftPressed, rightPressed;
    private boolean gamePaused = false;

    public SpaceInvaders(String playerName) {
        scoreManager = new ScoreManager("spaceinvaders", playerName);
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
        gameRunning = true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw score using common ScoreManager
        scoreManager.draw(g, 20, 30);

        ship.draw(g);
        
        g.setColor(Color.WHITE);
        for (Bullet bullet : bullets) {
            if (bullet.isAlive()) {
                g.fillRect(bullet.getX(), bullet.getY(), bullet.getWidth(), bullet.getHeight());
            }
        }
        
        for (Alien alien : aliens) {
            alien.draw(g);
        }
        
        if (!gameRunning) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over!", boardWidth/2-100, boardHeight/2);
            g.drawString("Press SPACE to restart", boardWidth/2-150, boardHeight/2+40);
        }
        
        if (gamePaused && gameRunning) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Paused", boardWidth/2-100, boardHeight/2);
            g.drawString("Press P to continue", boardWidth/2-140, boardHeight/2+40);
        }
    }

    private void move() {
        // 移动飞船
        if (leftPressed) {
            ship.moveLeft(0);
        }
        if (rightPressed) {
            ship.moveRight(boardWidth);
        }
        
        // Alien movement
        boolean hitWall = false;

        for (Alien alien : aliens) {
            if (alien.isAlive()) {
                alien.setX(alien.getX() + alienVelocityX);

                if (alien.getX() + alien.getWidth() >= boardWidth || alien.getX() <= 0) {
                    hitWall = true;
                }
            }
        }

        if (hitWall) {
            alienVelocityX *= -1;

            for (Alien alien : aliens) {
                if (alien.isAlive()) {
                    alien.setX(alien.getX() + alienVelocityX * 2);
                    alien.setY(alien.getY() + alienHeight);

                    if (alien.getY() >= ship.getY()) {
                        gameRunning = false;
                        scoreManager.saveHighScore();
                        gameLoop.stop();
                    }
                }
            }
        }

        // Bullet movement and collision
        for (Bullet bullet : new ArrayList<>(bullets)) {
            if (bullet.isAlive()) {
                bullet.update();

                if (bullet.getY() < 0) {
                    bullet.setAlive(false);
                    continue;
                }

                for (Alien alien : aliens) {
                    if (alien.isAlive() && detectCollision(bullet, alien)) {
                        bullet.setAlive(false);
                        alien.setAlive(false);
                        alienCount--;
                        scoreManager.addScore(100);
                        break;
                    }
                }
            }
        }

        bullets.removeIf(bullet -> !bullet.isAlive());

        // Next level
        if (alienCount == 0) {
            scoreManager.addScore(alienColumns * alienRows * 100);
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
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = true;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
        if (key == KeyEvent.VK_SPACE) {
            if (!gameRunning) {
                resetGame();
            } else if (!gamePaused) {
                fireBullet();
            }
        }
        
        if (key == KeyEvent.VK_P && gameRunning) {
            if (gamePaused) {
                resumeGame();
            } else {
                pauseGame();
            }
        }
        
        if (key == KeyEvent.VK_ESCAPE) {
            returnToMainMenu();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_LEFT) {
            leftPressed = false;
        }
        if (key == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }

    private void resetGame() {
        ship.resetPosition();
        bullets.clear();
        aliens.clear();
        gameRunning = true;
        scoreManager.resetCurrentScore();
        alienColumns = 3;
        alienRows = 2;
        alienVelocityX = 1;
        createAliens();
        gameLoop.start();
    }
    
    private void fireBullet() {
        bullets.add(new Bullet(
            ship.getX() + ship.getWidth() * 15/32,
            ship.getY(),
            bulletWidth,
            bulletHeight,
            bulletVelocityY
        ));
    }
    
    private void pauseGame() {
        if (gameRunning && !gamePaused) {
            gamePaused = true;
            gameLoop.stop();
        }
    }
    
    private void resumeGame() {
        if (gameRunning && gamePaused) {
            gamePaused = false;
            gameLoop.start();
        }
    }
    
    private void returnToMainMenu() {
        gameLoop.stop();
        
        if (gameRunning) {
            scoreManager.saveHighScore();
        }
        
        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        frame.dispose();
        
        // 创建并显示游戏选择界面，而不是返回到GameLauncher
        SwingUtilities.invokeLater(() -> {
            com.groupproject.game.ui.MainMenuUI mainMenu = new com.groupproject.game.ui.MainMenuUI();
            mainMenu.showSinglePlayerGameSelection(); // 直接显示单人游戏选择界面
            mainMenu.run();
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning && !gamePaused) {
            move();
        }
        repaint();
    }
}