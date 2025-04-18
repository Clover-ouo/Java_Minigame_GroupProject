package com.groupproject.game.singleplayergames;

import javax.swing.*;
import java.awt.*;

public class PlayerNameDialog extends JDialog {
    private JTextField nameField;
    private String playerName;
    private boolean cancelled = false;
    private boolean returnToMainMenu = false;  // Flag for returning to main menu

    public PlayerNameDialog(Frame parent) {
        super(parent, "Enter Player Name", true);
        setupUI();
    }

    private void setupUI() {
        setLayout(new BorderLayout());
        setSize(350, 180);
        setLocationRelativeTo(getParent());
        setResizable(false);

        // Create main panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Use GridBagLayout for layout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Add label
        JLabel label = new JLabel("Please enter your name:");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(label, gbc);
        
        // Add text field
        nameField = new JTextField(20);
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(nameField, gbc);
        
        // Add button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        // Create start game button
        JButton okButton = new JButton("Start Game");
        okButton.setFont(new Font("Arial", Font.PLAIN, 14));
        okButton.addActionListener(e -> {
            playerName = nameField.getText().trim();
            if (!playerName.isEmpty()) {
                setVisible(false);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter your name", "Notice", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        // Create cancel button
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.PLAIN, 14));
        cancelButton.addActionListener(e -> {
            cancelled = true;
            setVisible(false);
        });
        
        // Create return to main menu button
        JButton returnButton = new JButton("Return to Main Menu");
        returnButton.setFont(new Font("Arial", Font.PLAIN, 14));
        returnButton.addActionListener(e -> {
            returnToMainMenu = true;
            setVisible(false);
        });
        
        // Add buttons to panel
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(returnButton);
        
        // Set default button and enter key response
        getRootPane().setDefaultButton(okButton);
        nameField.addActionListener(e -> okButton.doClick());
        
        // Add components to dialog
        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public String getPlayerName() {
        if (cancelled || returnToMainMenu) {
            return null;
        }
        return playerName == null || playerName.isEmpty() ? "Anonymous Player" : playerName;
    }
    
    // Return whether should return to main menu
    public boolean shouldReturnToMainMenu() {
        return returnToMainMenu;
    }
}
