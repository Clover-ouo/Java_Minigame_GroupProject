package com.groupproject.game.singleplayergames;


import java.awt.*;
import java.io.*;

public class ScoreManager {
    private static final String SCORES_DIR = "scores";
    private final String gameName;
    private final String playerName;
    private int currentScore;
    private int highScore;

    public ScoreManager(String gameName, String playerName) {
        this.gameName = gameName;
        this.playerName = playerName;
        this.currentScore = 0;
        loadHighScore();
    }

    private void loadHighScore() {
        File scoresDir = new File(SCORES_DIR);
        if (!scoresDir.exists()) scoresDir.mkdir();

        File scoreFile = new File(scoresDir, gameName + "_" + playerName + ".txt");
        if (scoreFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(scoreFile))) {
                String line = reader.readLine();
                if (line != null) highScore = Integer.parseInt(line.trim());
            } catch (IOException | NumberFormatException e) {
                System.err.println("Error reading high score: " + e.getMessage());
            }
        }
    }

    public void saveHighScore() {
        if (currentScore <= highScore) return;

        highScore = currentScore;
        File scoresDir = new File(SCORES_DIR);
        if (!scoresDir.exists()) scoresDir.mkdir();

        try (PrintWriter writer = new PrintWriter(new File(scoresDir, gameName + "_" + playerName + ".txt"))) {
            writer.println(highScore);
        } catch (IOException e) {
            System.err.println("Error saving high score: " + e.getMessage());
        }
    }

    public void addScore(int points) {
        currentScore += points;
    }

    public void resetCurrentScore() {
        currentScore = 0;
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public int getHighScore() {
        return highScore;
    }

    public void draw(Graphics g, int x, int y) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + currentScore, x, y);
        g.drawString("High Score: " + highScore, x + 250, y);
    }
}
