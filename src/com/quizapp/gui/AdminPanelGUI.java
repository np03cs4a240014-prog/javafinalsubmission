package com.quizapp.gui;

import javax.swing.*;
import java.awt.*;

/**
 * AdminPanelGUI provides access to all administrative features.
 * Allows admin to manage questions, players, view statistics and logout.
 */
public class AdminPanelGUI extends JFrame {

    private String adminName;

    /**
     * Constructor.
     *
     * @param adminName Name of logged-in admin
     */
    public AdminPanelGUI(String adminName) {

        this.adminName = adminName;

        setTitle("Admin Panel");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== Header Panel =====
        JLabel headerLabel = new JLabel(
                "Welcome Admin: " + adminName,
                SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        add(headerLabel, BorderLayout.NORTH);

        // ===== Button Panel =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton questionBtn = new JButton("Manage Questions");
        JButton playerBtn = new JButton("Manage Players");
        JButton leaderboardBtn = new JButton("View Leaderboard");
        JButton statisticsBtn = new JButton("View Statistics");
        JButton logoutBtn = new JButton("Logout");

        buttonPanel.add(questionBtn);
        buttonPanel.add(playerBtn);
        buttonPanel.add(leaderboardBtn);
        buttonPanel.add(statisticsBtn);
        buttonPanel.add(logoutBtn);

        add(buttonPanel, BorderLayout.CENTER);

        // ===== Button Actions =====

        // Open Question CRUD
        questionBtn.addActionListener(e -> {
            new QuestionCRUDGUI();
        });

        // Open Player CRUD
        playerBtn.addActionListener(e -> {
            new PlayerCRUDGUI();
        });

        // Open Leaderboard
        leaderboardBtn.addActionListener(e -> {

            String[] options = {"Beginner", "Intermediate", "Advanced"};

            String selectedDifficulty = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Difficulty:",
                    "Leaderboard Difficulty",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (selectedDifficulty != null) {
                new LeaderboardGUI(selectedDifficulty);
            }
        });


        // Open Statistics
        statisticsBtn.addActionListener(e -> {
            new StatisticsGUI();
        });

        // Logout
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        setVisible(true);
    }
}
