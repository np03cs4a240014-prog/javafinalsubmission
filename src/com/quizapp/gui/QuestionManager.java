package com.quizapp.gui;

import java.sql.*;
import com.quizapp.model.*;
import java.util.*;

/**
 * Manages CRUD operations for Question objects.
 */
public class QuestionManager {

    /** CREATE */
    public static void addQuestion(Question q) throws SQLException {

        String sql = """
            INSERT INTO Questions
            (question_text, option_a, option_b, option_c, option_d, correct_answer, difficulty)
            VALUES (?,?,?,?,?,?,?)
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, q.getText());
            ps.setString(2, q.getOptionA());
            ps.setString(3, q.getOptionB());
            ps.setString(4, q.getOptionC());
            ps.setString(5, q.getOptionD());
            ps.setString(6, String.valueOf(q.getCorrectAnswer()));
            ps.setString(7, q.getDifficulty());

            ps.executeUpdate();
        }
    }

    /** READ (by ID) */
    public static Question getQuestionById(int id) throws SQLException {

        String sql = "SELECT * FROM Questions WHERE question_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Question(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_answer").charAt(0),
                        rs.getString("difficulty")
                );
            }
        }
        return null;
    }

    /** READ (all) */
    public static List<Question> getAllQuestions() throws SQLException {

        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM Questions";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Question(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_answer").charAt(0),
                        rs.getString("difficulty")
                ));
            }
        }
        return list;
    }

    /** UPDATE */
    public static void updateQuestion(Question q) throws SQLException {

        String sql = """
            UPDATE Questions SET
            question_text=?, option_a=?, option_b=?, option_c=?,
            option_d=?, correct_answer=?, difficulty=?
            WHERE question_id=?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, q.getText());
            ps.setString(2, q.getOptionA());
            ps.setString(3, q.getOptionB());
            ps.setString(4, q.getOptionC());
            ps.setString(5, q.getOptionD());
            ps.setString(6, String.valueOf(q.getCorrectAnswer()));
            ps.setString(7, q.getDifficulty());
            ps.setInt(8, q.getQuestionID());

            ps.executeUpdate();
        }
    }

    /** DELETE */
    public static void deleteQuestion(int id) throws SQLException {

        String sql = "DELETE FROM Questions WHERE question_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
    
    /**
     * Loads questions based on difficulty level.
     *
     * @param difficulty Difficulty level (Beginner, Intermediate, Advanced)
     * @return List of Question objects
     */
    public static List<Question> loadQuestions(String difficulty)
            throws SQLException {

        List<Question> questions = new ArrayList<>();

        String sql = "SELECT * FROM Questions WHERE difficulty=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, difficulty);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Question q = new Question(
                        rs.getInt("question_id"),
                        rs.getString("question_text"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_answer").charAt(0),
                        rs.getString("difficulty")
                );

                questions.add(q);
            }
        }

        // Shuffle questions for randomness
        Collections.shuffle(questions);

        return questions.size() > 5
                ? questions.subList(0, 5)
                : questions;
    }

}
