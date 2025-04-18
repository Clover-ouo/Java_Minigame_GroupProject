package com.groupproject.game.singleplayergames;

import java.io.Serializable;

public class SinglePlayer implements Serializable {
    private String name;
    private int highScore;

    public SinglePlayer(String name) {
        this.name = name;
        this.highScore = 0;
    }

    public String getName() {
        return name;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int score) {
        if(score > highScore) {
            highScore = score;
        }
    }
}