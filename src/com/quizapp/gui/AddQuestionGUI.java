package com.quizapp.gui;

import javax.swing.*;

import com.quizapp.model.DBConnection;

import java.awt.*;
import java.sql.*;

/**
 * GUI for adding quiz questions.
 */
public class AddQuestionGUI extends JFrame {

    public AddQuestionGUI() {

        setTitle("Add Question");
        setSize(1027, 600);

        JTextField question = new JTextField();
        question.setBounds(506, 1, 506, 70);
        JTextField a = new JTextField();
        a.setBounds(506, 71, 506, 70);
        JTextField b = new JTextField();
        b.setBounds(506, 141, 506, 70);
        JTextField c = new JTextField();
        c.setBounds(506, 211, 506, 70);
        JTextField d = new JTextField();
        d.setBounds(506, 281, 506, 70);
        JTextField correct = new JTextField();
        correct.setBounds(506, 351, 506, 70);

        JComboBox<String> level =
                new JComboBox<>(new String[]{
                        "Beginner","Intermediate","Advanced"});
        level.setBounds(506, 421, 506, 70);

        JButton saveBtn = new JButton("Save");
        saveBtn.setBounds(506, 491, 506, 70);
        getContentPane().setLayout(null);

        JLabel label = new JLabel("Question:");
        label.setBounds(81, 28, 302, 60);
        getContentPane().add(label); getContentPane().add(question);
        JLabel label_1 = new JLabel("Option A:");
        label_1.setBounds(75, 71, 431, 70);
        getContentPane().add(label_1); getContentPane().add(a);
        JLabel label_2 = new JLabel("Option B:");
        label_2.setBounds(75, 141, 431, 70);
        getContentPane().add(label_2); getContentPane().add(b);
        JLabel label_3 = new JLabel("Option C:");
        label_3.setBounds(75, 211, 431, 60);
        getContentPane().add(label_3); getContentPane().add(c);
        JLabel label_4 = new JLabel("Option D:");
        label_4.setBounds(75, 281, 431, 70);
        getContentPane().add(label_4); getContentPane().add(d);
        JLabel label_5 = new JLabel("Correct (A/B/C/D):");
        label_5.setBounds(81, 351, 425, 70);
        getContentPane().add(label_5); getContentPane().add(correct);
        JLabel label_6 = new JLabel("Difficulty:");
        label_6.setBounds(75, 421, 431, 70);
        getContentPane().add(label_6); getContentPane().add(level);
        JLabel label_7 = new JLabel();
        label_7.setBounds(0, 491, 506, 70);
        getContentPane().add(label_7); getContentPane().add(saveBtn);

        saveBtn.addActionListener(e -> {

            try (Connection conn =
                         DBConnection.getConnection()) {

                String sql =
                        "INSERT INTO Questions " +
                        "(question_text,option_a,option_b," +
                        "option_c,option_d,correct_answer,difficulty) " +
                        "VALUES (?,?,?,?,?,?,?)";

                PreparedStatement stmt =
                        conn.prepareStatement(sql);

                stmt.setString(1, question.getText());
                stmt.setString(2, a.getText());
                stmt.setString(3, b.getText());
                stmt.setString(4, c.getText());
                stmt.setString(5, d.getText());
                stmt.setString(6, correct.getText());
                stmt.setString(7,
                        level.getSelectedItem().toString());

                stmt.executeUpdate();

                JOptionPane.showMessageDialog(this,
                        "Question Added");

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error saving question.");
            }
        });

        setVisible(true);
    }
}
