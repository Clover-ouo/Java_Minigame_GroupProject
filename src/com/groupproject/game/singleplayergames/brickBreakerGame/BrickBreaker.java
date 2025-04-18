package com.groupproject.game.singleplayergames.brickBreakerGame;


import com.groupproject.game.singleplayergames.ScoreManager;
import com.groupproject.game.singleplayergames.brickBreakerGame.object.Ball;
import com.groupproject.game.singleplayergames.brickBreakerGame.object.Paddle;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 10;
    private static final int BRICK_SCORE = 5;

    private Timer timer;
    private Paddle paddle;
    private Ball ball;
    private BrickManager brickManager;
    private ScoreManager scoreManager;
    private boolean gameRunning;
    private boolean rightPressed, leftPressed;
    private boolean gamePaused = false;

    public BrickBreaker(String playerName) {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        scoreManager = new ScoreManager("brickbreaker", playerName);
        initGame();
    }

    private void initGame() {
        paddle = new Paddle(WIDTH/2-50, HEIGHT-50, 100, 15);
        ball = new Ball(WIDTH/2-10, HEIGHT-100, 20, -1, -2);
        brickManager = new BrickManager(5, 8, 75, 30);
        gameRunning = true;
        gamePaused = false;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw score using common ScoreManager
        scoreManager.draw(g, 20, 30);

        paddle.draw(g);
        ball.draw(g);
        brickManager.draw(g);

        if (!gameRunning) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over!", WIDTH/2-100, HEIGHT/2);
            g.drawString("Press SPACE to restart", WIDTH/2-120, HEIGHT/2+40);
        }
        
        if (gamePaused && gameRunning) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Paused", WIDTH/2-100, HEIGHT/2);
            g.drawString("Press P to continue", WIDTH/2-140, HEIGHT/2+40);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning && !gamePaused) {
            paddle.move(rightPressed, leftPressed, WIDTH);
            ball.move();
            checkCollisions();
            brickManager.regenerateBricksIfNeeded();
        }
        repaint();
    }

    private void checkCollisions() {
        // Wall collisions
        if (ball.getX() <= 0 || ball.getX() >= WIDTH-ball.getDiameter()) {
            ball.reverseXDir();
        }
        if (ball.getY() <= 0) {
            ball.reverseYDir();
        }

        // Game over
        if (ball.getY() >= HEIGHT-ball.getDiameter()) {
            gameRunning = false;
            timer.stop();
            scoreManager.saveHighScore();
            scoreManager.resetCurrentScore();
        }

        // Paddle collision
        if (ball.getBounds().intersects(paddle.getBounds())) {
            ball.reverseYDir();
        }

        // Brick collisions
        if (brickManager.checkCollision(ball, scoreManager)) {
            scoreManager.addScore(BRICK_SCORE);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        
        if (key == KeyEvent.VK_RIGHT) rightPressed = true;
        if (key == KeyEvent.VK_LEFT) leftPressed = true;
        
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
        
        if (key == KeyEvent.VK_SPACE && !gameRunning) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) rightPressed = false;
        if (e.getKeyCode() == KeyEvent.VK_LEFT) leftPressed = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    private void restartGame() {
        paddle.reset();
        ball.reset();
        brickManager = new BrickManager(5, 8, 75, 30);
        scoreManager.resetCurrentScore();
        gameRunning = true;
        gamePaused = false;

        if (!timer.isRunning()) {
            timer.start();
        }
    }
    
    private void pauseGame() {
        if (gameRunning && !gamePaused) {
            gamePaused = true;
            timer.stop();
        }
    }
    
    private void resumeGame() {
        if (gameRunning && gamePaused) {
            gamePaused = false;
            timer.start();
        }
    }
    
    private void returnToMainMenu() {
        timer.stop();
        
        if (gameRunning) {
            scoreManager.saveHighScore();
        }
        
        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        frame.dispose();
        
        SwingUtilities.invokeLater(() -> {
            com.groupproject.game.ui.MainMenuUI mainMenu = new com.groupproject.game.ui.MainMenuUI();
            mainMenu.showSinglePlayerGameSelection();
            mainMenu.run();
        });
    }
}