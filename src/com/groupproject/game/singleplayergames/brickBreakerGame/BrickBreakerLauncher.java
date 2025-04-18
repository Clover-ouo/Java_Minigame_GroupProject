package com.groupproject.game.singleplayergames.brickBreakerGame;

import com.groupproject.game.singleplayergames.PlayerNameDialog;
import com.groupproject.game.GameLauncher;
import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class BrickBreakerLauncher extends JFrame {
    public BrickBreakerLauncher() {
        setTitle("Brick Breaker");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        PlayerNameDialog dialog = new PlayerNameDialog(this);
        dialog.setVisible(true);
        String playerName = dialog.getPlayerName();

        // Check if user chose to return to main menu
        if (dialog.shouldReturnToMainMenu()) {
            dispose();
            SwingUtilities.invokeLater(() -> {
                com.groupproject.game.ui.MainMenuUI mainMenu = new com.groupproject.game.ui.MainMenuUI();
                mainMenu.run();
            });
            return;
        }

        if (playerName == null || playerName.isEmpty()) {
            dispose();
            try {
                GameLauncher.main(new String[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return;
        }

        BrickBreaker gamePanel = new BrickBreaker(playerName);
        add(gamePanel);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                try {
                    GameLauncher.main(new String[0]);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(() -> new BrickBreakerLauncher());
    }
}
