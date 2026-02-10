package com.quizapp.gui;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import com.quizapp.model.*;

/**
 * Quiz GUI where player answers questions.
 */
public class QuizGUI extends JFrame {

    private List<Question> questions;
    private int index = 0;
    private int correct = 0;
    private Competitor competitor;

    private JLabel questionLabel = new JLabel();
    private JRadioButton a = new JRadioButton();
    private JRadioButton b = new JRadioButton();
    private JRadioButton c = new JRadioButton();
    private JRadioButton d = new JRadioButton();
    private ButtonGroup group = new ButtonGroup();
    private JButton nextBtn = new JButton("Next");

    public QuizGUI(Competitor competitor) {

        this.competitor = competitor;

        try {
            questions =
                QuestionManager.loadQuestions(competitor.getLevel());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to load questions");
            return;
        }

        setTitle("Quiz");
        setSize(500, 300);
        setLayout(new GridLayout(6, 1));

        group.add(a);
        group.add(b);
        group.add(c);
        group.add(d);

        add(questionLabel);
        add(a);
        add(b);
        add(c);
        add(d);
        add(nextBtn);

        loadQuestion();

        nextBtn.addActionListener(e -> checkAnswer());

        setVisible(true);
    }

    private void loadQuestion() {
        Question q = questions.get(index);
        questionLabel.setText(q.getText());
        a.setText(q.getOptionA());
        b.setText(q.getOptionB());
        c.setText(q.getOptionC());
        d.setText(q.getOptionD());
        group.clearSelection();
    }

    private void checkAnswer() {

        char selected = ' ';
        if (a.isSelected()) selected = 'A';
        if (b.isSelected()) selected = 'B';
        if (c.isSelected()) selected = 'C';
        if (d.isSelected()) selected = 'D';

        if (questions.get(index).isCorrect(selected))
            correct++;

        index++;

        if (index < questions.size()) {
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Correct answers: " + correct);
            try {
	            boolean added = competitor.addScore(correct);
	
	            if (!added) {
	                JOptionPane.showMessageDialog(this,
	                        "Quiz attempt limit reached.");
	                return;
	            }
	            
	            Competitor.saveScore(competitor.getCompetitorID(), correct);
            }
            catch (Exception e) {
            	JOptionPane.showMessageDialog(this,
                        "Error saving score.");
			}

            dispose();
        }
    }
}
