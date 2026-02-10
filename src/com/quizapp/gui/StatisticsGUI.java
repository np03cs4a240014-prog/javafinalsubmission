package com.quizapp.gui;

import javax.swing.*;

import com.quizapp.model.DBConnection;

import java.awt.*;
import java.sql.*;

/**
 * Displays required statistical reports:
 * - Total number of players
 * - Highest score per level
 */
public class StatisticsGUI extends JFrame {

    private JTextArea area = new JTextArea();

    public StatisticsGUI() {

        setTitle("Statistical Reports");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);

        loadStatistics();

        setVisible(true);
    }

    /**
     * Loads required statistics from database.
     */
    private void loadStatistics() {

        try (Connection conn = DBConnection.getConnection()) {

            area.setText("===== Statistical Report =====\n\n");

            // ======================================
            // 1️⃣ Total Number of Players
            // ======================================
            String totalSql = "SELECT COUNT(*) AS total_players FROM Competitors";

            PreparedStatement totalStmt = conn.prepareStatement(totalSql);
            ResultSet totalRs = totalStmt.executeQuery();

            if (totalRs.next()) {
                int totalPlayers = totalRs.getInt("total_players");
                area.append("Total Number of Players: "
                        + totalPlayers + "\n\n");
            }

            // ======================================
            // 2️⃣ Highest Score Per Level
            // ======================================
            String highestSql =
                    "SELECT c.level, MAX(s.score) AS highest_score " +
                    "FROM Scores s " +
                    "JOIN Competitors c " +
                    "ON s.competitor_id = c.competitor_id " +
                    "GROUP BY c.level " +
                    "ORDER BY FIELD(c.level, 'Beginner', 'Intermediate', 'Advanced')";

            PreparedStatement highestStmt = conn.prepareStatement(highestSql);
            ResultSet highestRs = highestStmt.executeQuery();

            area.append("Highest Score Per Level:\n\n");

            while (highestRs.next()) {

                String level = highestRs.getString("level");
                int highestScore = highestRs.getInt("highest_score");

                area.append(level + " : "
                        + highestScore + "\n");
            }

        } catch (SQLException e) {
            area.setText("Error loading statistics.");
        }
    }
}
