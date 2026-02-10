package com.quizapp.gui;

import javax.swing.*;

import com.quizapp.model.DBConnection;

import java.awt.*;
import java.sql.*;

/**
 * Player registration with username and password.
 */
public class PlayerRegisterGUI extends JFrame {

    public PlayerRegisterGUI() {

        setTitle("Player Registration");
        setSize(350, 300);
        setLayout(new GridLayout(7, 2));

        JTextField firstName = new JTextField();
        JTextField lastName = new JTextField();
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        JComboBox<String> level =
                new JComboBox<>(new String[]{
                        "Beginner","Intermediate","Advanced"});

        JButton registerBtn = new JButton("Register");

        add(new JLabel("First Name:")); add(firstName);
        add(new JLabel("Last Name:")); add(lastName);
        add(new JLabel("Username:")); add(username);
        add(new JLabel("Password:")); add(password);
        add(new JLabel("Level:")); add(level);
        add(new JLabel()); add(registerBtn);

        registerBtn.addActionListener(e -> {

            try (Connection conn =
                         DBConnection.getConnection()) {

                String sql =
                    "INSERT INTO Competitors " +
                    "(competitor_id,first_name,last_name," +
                    "level,country,username,password) " +
                    "VALUES (?,?,?,?,?,?,?)";

                PreparedStatement stmt =
                        conn.prepareStatement(sql);

                int id = (int)(Math.random()*10000);

                stmt.setInt(1, id);
                stmt.setString(2, firstName.getText());
                stmt.setString(3, lastName.getText());
                stmt.setString(4,
                        level.getSelectedItem().toString());
                stmt.setString(5, "Unknown");
                stmt.setString(6, username.getText());
                stmt.setString(7,
                        new String(password.getPassword()));

                stmt.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Registration successful!");

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Registration failed (username may exist).");
            }
        });

        setVisible(true);
    }
}
