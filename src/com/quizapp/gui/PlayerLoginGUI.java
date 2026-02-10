package com.quizapp.gui;

import javax.swing.*;

import com.quizapp.model.*;

import java.awt.*;
import java.sql.*;

/**
 * Player login using username and password.
 */
public class PlayerLoginGUI extends JFrame {

    public PlayerLoginGUI() {

        setTitle("Player Login");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2));

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username:")); add(username);
        add(new JLabel("Password:")); add(password);
        add(new JLabel()); add(loginBtn);

        loginBtn.addActionListener(e -> {

            try {
            	Competitor competitor = Competitor.authenticate(username.getText(), new String(password.getPassword()));
            	
            	if (competitor != null) {
            		if (!competitor.canTakeQuiz()) {
                        JOptionPane.showMessageDialog(this,
                                "You have already taken the quiz 5 times.\nNo more attempts allowed.");
                        return;
                    }

                    new QuizGUI(competitor);
                    dispose();
            	}
            	else {
            		JOptionPane.showMessageDialog(this,
                            "Invalid login details.");
            	}
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Login error.");
            }
        });

        setVisible(true);
    }
}
