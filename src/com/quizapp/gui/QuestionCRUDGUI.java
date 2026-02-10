package com.quizapp.gui;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * GUI for performing full CRUD operations on Question objects.
 * Uses Question class and QuestionManager.
 */
public class QuestionCRUDGUI extends JFrame {

    private JTextArea displayArea = new JTextArea();

    public QuestionCRUDGUI() {

        setTitle("Question Management");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5));

        JButton addBtn = new JButton("Add");
        JButton viewBtn = new JButton("View All");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");

        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addQuestion());
        viewBtn.addActionListener(e -> viewAllQuestions());
        updateBtn.addActionListener(e -> updateQuestion());
        deleteBtn.addActionListener(e -> deleteQuestion());
        refreshBtn.addActionListener(e -> viewAllQuestions());

        viewAllQuestions();
        setVisible(true);
    }

    /**
     * Adds a new Question using Question object.
     */
    private void addQuestion() {

        try {
            String text = JOptionPane.showInputDialog("Question:");
            String a = JOptionPane.showInputDialog("Option A:");
            String b = JOptionPane.showInputDialog("Option B:");
            String c = JOptionPane.showInputDialog("Option C:");
            String d = JOptionPane.showInputDialog("Option D:");
            char correct = JOptionPane.showInputDialog("Correct (A/B/C/D):")
                    .toUpperCase().charAt(0);
            String difficulty = JOptionPane.showInputDialog("Difficulty:");

            Question question = new Question(
                    0, text, a, b, c, d, correct, difficulty);

            QuestionManager.addQuestion(question);

            JOptionPane.showMessageDialog(this, "Question Added.");
            viewAllQuestions();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding question.");
        }
    }

    /**
     * Displays all questions.
     */
    private void viewAllQuestions() {

        try {
            List<Question> questions = QuestionManager.getAllQuestions();
            displayArea.setText("");

            for (Question q : questions) {
                displayArea.append(
                        q.getQuestionID() + " | "
                                + q.getText() + " | "
                                + q.getDifficulty() + "\n"
                );
            }

        } catch (SQLException e) {
            displayArea.setText("Error loading questions.");
        }
    }

    /**
     * Updates a Question using Question object.
     */
    private void updateQuestion() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Question ID to update:"));

            Question existing = QuestionManager.getQuestionById(id);

            if (existing == null) {
                JOptionPane.showMessageDialog(this, "Question not found.");
                return;
            }

            String text = JOptionPane.showInputDialog("New Question:", existing.getText());
            String a = JOptionPane.showInputDialog("Option A:", existing.getOptionA());
            String b = JOptionPane.showInputDialog("Option B:", existing.getOptionB());
            String c = JOptionPane.showInputDialog("Option C:", existing.getOptionC());
            String d = JOptionPane.showInputDialog("Option D:", existing.getOptionD());
            char correct = JOptionPane.showInputDialog("Correct (A/B/C/D):",
                    existing.getCorrectAnswer())
                    .toUpperCase().charAt(0);
            String difficulty = JOptionPane.showInputDialog("Difficulty:",
                    existing.getDifficulty());

            Question updated = new Question(
                    id, text, a, b, c, d, correct, difficulty);

            QuestionManager.updateQuestion(updated);

            JOptionPane.showMessageDialog(this, "Question Updated.");
            viewAllQuestions();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating question.");
        }
    }

    /**
     * Deletes a Question.
     */
    private void deleteQuestion() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Question ID to delete:"));

            QuestionManager.deleteQuestion(id);

            JOptionPane.showMessageDialog(this, "Question Deleted.");
            viewAllQuestions();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting question.");
        }
    }
}
