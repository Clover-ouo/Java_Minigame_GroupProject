package com.groupproject.game.singleplayergames.spaceInvadersGame.object;

import com.groupproject.game.singleplayergames.spaceInvadersGame.GameObject;

import java.awt.*;

public class Alien extends GameObject {
    private int velocityX;
    private final int initialY;

    public Alien(int x, int y, int width, int height, Image img) {
        super(x, y, width, height, img);
        this.initialY = y;
    }

    @Override
    public void update() {
        setX(getX() + velocityX);
    }

    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }

    public void moveDown() {
        setY(getY() + getHeight());
    }

    public void resetPosition() {
        setY(initialY);
    }
}