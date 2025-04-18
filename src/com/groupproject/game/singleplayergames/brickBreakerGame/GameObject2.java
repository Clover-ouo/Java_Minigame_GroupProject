package com.groupproject.game.singleplayergames.brickBreakerGame;

import java.awt.*;

public abstract class GameObject2 {
    protected int x, y;
    protected int width, height;
    protected final int initialX;
    protected final int initialY;
    protected Color color;

    public GameObject2(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.initialX = x;
        this.initialY = y;
        this.color = color;
    }

    public void reset() {
        this.x = initialX;
        this.y = initialY;
    }

    public abstract void draw(Graphics g);

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Common getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
