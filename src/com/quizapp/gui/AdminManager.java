package com.quizapp.gui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.quizapp.model.DBConnection;

/**
 * AdminManager handles all admin-related
 * database operations such as authentication
 * and question management.
 */
public class AdminManager {

    /**
     * Checks admin login credentials.
     *
     * @param username Admin username
     * @param password Admin password
     * @return true if credentials are valid
     */
    public static boolean checkAdmin(String username, String password) {

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT * FROM Admins WHERE username=? AND password=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Adds a new question to database.
     */
    public static void addQuestion(String text,
                                   String a,
                                   String b,
                                   String c,
                                   String d,
                                   char correct,
                                   String difficulty) {

        try (Connection conn = DBConnection.getConnection()) {

            String sql =
                    "INSERT INTO Questions " +
                    "(question_text, option_a, option_b, option_c, option_d, correct_answer, difficulty) " +
                    "VALUES (?,?,?,?,?,?,?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, text);
            stmt.setString(2, a);
            stmt.setString(3, b);
            stmt.setString(4, c);
            stmt.setString(5, d);
            stmt.setString(6, String.valueOf(correct));
            stmt.setString(7, difficulty);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Deletes question by ID.
     */
    public static void deleteQuestion(int questionID) {

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "DELETE FROM Questions WHERE question_id=?";

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, questionID);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

