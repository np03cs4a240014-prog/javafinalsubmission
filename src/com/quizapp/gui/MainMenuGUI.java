package com.quizapp.gui;

import javax.swing.*;
import java.awt.*;

/**
 * Main menu GUI for the application.
 * Allows user to choose Player mode or Admin mode.
 */
public class MainMenuGUI extends JFrame {

    public MainMenuGUI() {

        setTitle("Competition Quiz System");
        setSize(300, 250);
        setLayout(new GridLayout(5, 1));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton registerBtn = new JButton("Register");
        JButton loginBtn = new JButton("Login");
        JButton adminBtn = new JButton("Admin");

        add(registerBtn);
        add(loginBtn);
        add(adminBtn);

        registerBtn.addActionListener(e ->
                new PlayerRegisterGUI());

        loginBtn.addActionListener(e ->
                new PlayerLoginGUI());

        adminBtn.addActionListener(e ->
                new AdminLoginGUI());

        setVisible(true);
    }
}
