package com.groupproject.game.singleplayergames.spaceInvadersGame;

import java.awt.*;

public class GameObject {
    private int x;
    private int y;
    private int width;
    private int height;
    private Image img;
    private boolean alive;

    public GameObject(int x, int y, int width, int height, Image img) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.img = img;
        this.alive = true;
    }

    // Getters and setters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean isAlive() { return alive; }
    public Image getImage() { return img; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setAlive(boolean alive) { this.alive = alive; }

    public void draw(Graphics g) {
        if (alive) {
            g.drawImage(img, x, y, width, height, null);
        }
    }

    public void update() {}
}