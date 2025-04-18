package com.groupproject.game.singleplayergames.spaceInvadersGame.object;

import com.groupproject.game.singleplayergames.spaceInvadersGame.GameObject;

import java.awt.*;

public class Ship extends GameObject {
    private final int velocityX;
    private final int initialX;
    private final int initialY;

    public Ship(int x, int y, int width, int height, Image img, int velocityX) {
        super(x, y, width, height, img);
        this.velocityX = velocityX;
        this.initialX = x;
        this.initialY = y;
    }

    public void moveLeft(int boundary) {
        if (getX() - velocityX >= boundary) {
            setX(getX() - velocityX);
        }
    }

    public void moveRight(int boundary) {
        if (getX() + velocityX + getWidth() <= boundary) {
            setX(getX() + velocityX);
        }
    }

    public void resetPosition() {
        setX(initialX);
        setY(initialY);
    }
}