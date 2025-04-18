package com.groupproject.game.singleplayergames.brickBreakerGame.object;

import com.groupproject.game.singleplayergames.brickBreakerGame.GameObject2;
import java.awt.*;

public class Paddle extends GameObject2 {
    public Paddle(int x, int y, int width, int height) {
        super(x, y, width, height, Color.WHITE);
    }

    public void move(boolean rightPressed, boolean leftPressed, int screenWidth) {
        if (rightPressed && x < screenWidth - width) {
            x += 5;
        }
        if (leftPressed && x > 0) {
            x -= 5;
        }
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}
