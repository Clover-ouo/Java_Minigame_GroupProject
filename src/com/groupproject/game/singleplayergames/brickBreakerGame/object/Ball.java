package com.groupproject.game.singleplayergames.brickBreakerGame.object;

import com.groupproject.game.singleplayergames.brickBreakerGame.GameObject2;

import java.awt.*;

public class Ball extends GameObject2 {
    private int diameter;
    private int xDirection, yDirection;
    private final int initialXDirection;
    private final int initialYDirection;

    public Ball(int x, int y, int diameter, int xDirection, int yDirection) {
        super(x, y, diameter, diameter, Color.RED);
        this.diameter = diameter;
        this.xDirection = xDirection;
        this.yDirection = yDirection;
        this.initialXDirection = xDirection;
        this.initialYDirection = yDirection;
    }

    @Override
    public void reset() {
        super.reset();
        this.xDirection = initialXDirection;
        this.yDirection = initialYDirection;
    }

    public void move() {
        x += xDirection;
        y += yDirection;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, diameter, diameter);
    }

    public void reverseXDir() {
        xDirection = -xDirection;
    }

    public void reverseYDir() {
        yDirection = -yDirection;
    }

    public int getDiameter() {
        return diameter;
    }
}