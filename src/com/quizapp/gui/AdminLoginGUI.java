package com.quizapp.gui;

import javax.swing.*;
import java.awt.*;

/**
 * Admin login screen.
 */
public class AdminLoginGUI extends JFrame {

    public AdminLoginGUI() {

        setTitle("Admin Login");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2));

        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Username:"));
        add(user);
        add(new JLabel("Password:"));
        add(pass);
        add(new JLabel());
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            try {
                if (AdminManager.checkAdmin(
                        user.getText(),
                        new String(pass.getPassword()))) {

                    new AdminPanelGUI(user.getText());
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Invalid login");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Database error");
            }
        });

        setVisible(true);
    }
}
