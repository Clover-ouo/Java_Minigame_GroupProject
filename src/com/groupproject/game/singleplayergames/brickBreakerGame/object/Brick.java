package com.groupproject.game.singleplayergames.brickBreakerGame.object;

import com.groupproject.game.singleplayergames.brickBreakerGame.GameObject2;

import java.awt.*;

public class Brick extends GameObject2 {
    private boolean visible;

    public Brick(int x, int y, int width, int height, boolean visible) {
        super(x, y, width, height, new Color(70, 130, 180)); // Default steel blue color
        this.visible = visible;
    }

    @Override
    public void draw(Graphics g) {
        if (visible) {
            g.setColor(color);
            g.fillRect(x, y, width, height);
            g.setColor(Color.WHITE);
            g.drawRect(x, y, width, height);
        }
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }
}

