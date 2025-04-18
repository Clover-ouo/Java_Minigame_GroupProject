package com.groupproject.game.singleplayergames.spaceInvadersGame.object;

import com.groupproject.game.singleplayergames.spaceInvadersGame.GameObject;

public class Bullet extends GameObject {
    private final int velocityY;

    public Bullet(int x, int y, int width, int height, int velocityY) {
        super(x, y, width, height, null);
        this.velocityY = velocityY;
    }

    @Override
    public void update() {
        setY(getY() + velocityY);
    }
}