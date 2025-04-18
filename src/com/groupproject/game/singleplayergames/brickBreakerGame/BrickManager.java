package com.groupproject.game.singleplayergames.brickBreakerGame;

import com.groupproject.game.singleplayergames.ScoreManager;
import com.groupproject.game.singleplayergames.brickBreakerGame.object.Brick;
import com.groupproject.game.singleplayergames.brickBreakerGame.object.Ball;
import java.awt.*;

public class BrickManager {
    private Brick[][] bricks;
    private int rows, cols;
    private int brickWidth, brickHeight;
    private final int BRICK_SCORE = 5; // Moved from ScoreManager

    public BrickManager(int rows, int cols, int brickWidth, int brickHeight) {
        this.rows = rows;
        this.cols = cols;
        this.brickWidth = brickWidth;
        this.brickHeight = brickHeight;

        bricks = new Brick[rows][cols];
        generateBricks();
    }

    private void generateBricks() {
        bricks = new Brick[rows][cols];
        int totalWidth = cols * brickWidth + (cols - 1) * 10;
        int startX = (800 - totalWidth) / 2;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                bricks[i][j] = new Brick(
                        startX + j * (brickWidth + 10),
                        i * (brickHeight + 10) + 50,
                        brickWidth,
                        brickHeight,
                        true
                );
            }
        }
    }

    public boolean allBricksDestroyed() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (bricks[i][j].isVisible()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void regenerateBricksIfNeeded() {
        if (allBricksDestroyed()) {
            generateBricks();
        }
    }

    public void draw(Graphics g) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (bricks[i][j].isVisible()) {
                    g.setColor(new Color((i * 50) % 255, (j * 40) % 255, 150));
                    g.fillRect(
                            bricks[i][j].getX(),
                            bricks[i][j].getY(),
                            bricks[i][j].getWidth(),
                            bricks[i][j].getHeight()
                    );
                    g.setColor(Color.WHITE);
                    g.drawRect(
                            bricks[i][j].getX(),
                            bricks[i][j].getY(),
                            bricks[i][j].getWidth(),
                            bricks[i][j].getHeight()
                    );
                }
            }
        }
    }

    public boolean checkCollision(Ball ball, ScoreManager scoreManager) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (bricks[i][j].isVisible() && ball.getBounds().intersects(bricks[i][j].getBounds())) {
                    bricks[i][j].setVisible(false);
                    scoreManager.addScore(BRICK_SCORE); // Use new ScoreManager method

                    // Determine collision side
                    if (ball.getX() + ball.getDiameter() - 1 <= bricks[i][j].getX() ||
                            ball.getX() + 1 >= bricks[i][j].getX() + bricks[i][j].getWidth()) {
                        ball.reverseXDir();
                    } else {
                        ball.reverseYDir();
                    }
                    return true;
                }
            }
        }
        return false;
    }
}