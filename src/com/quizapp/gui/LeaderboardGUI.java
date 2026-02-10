package com.quizapp.gui;

import javax.swing.*;

import com.quizapp.model.DBConnection;

import java.awt.*;
import java.sql.*;

/**
 * Displays high scores sorted by difficulty level.
 */
public class LeaderboardGUI extends JFrame {

	public LeaderboardGUI(String difficulty) {

	    setTitle("Leaderboard - " + difficulty);
	    setSize(400, 300);

	    JTextArea area = new JTextArea();
	    add(new JScrollPane(area));

	    try (Connection conn = DBConnection.getConnection()) {

	        String sql =
	                "SELECT c.first_name, c.last_name, " +
	                "MAX(s.score) AS highscore " +
	                "FROM Competitors c " +
	                "JOIN Scores s " +
	                "ON c.competitor_id = s.competitor_id " +
	                "WHERE c.level = ? " +
	                "GROUP BY c.competitor_id, c.first_name, c.last_name " +
	                "ORDER BY highscore DESC";

	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setString(1, difficulty);

	        ResultSet rs = stmt.executeQuery();

	        int rank = 1;

	        while (rs.next()) {

	            String fullName =
	                    rs.getString("first_name") + " " +
	                    rs.getString("last_name");

	            double highscore = rs.getDouble("highscore");

	            area.append(rank++ + ". " +
	                    fullName + " - " +
	                    highscore + "\n");
	        }

	    } catch (Exception e) {
	        area.setText("Error loading leaderboard.");
	    }

	    setVisible(true);
	}

}
