package com.quizapp.model;

import java.util.*;
import java.sql.*;

/**
 * The Competitor class represents a participant
 * in the competition and quiz system.
 * 
 * It stores personal details, competition scores,
 * and calculates overall performance.
 * 
 * Scores are stored in an integer array as required
 * by the coursework specification.
 * 
 * @author YourName
 * @version 1.0
 */
public class Competitor {

    /** Unique competitor ID */
    private int competitorID;

    /** Name object */
    private Name name;

    /** Competition level (Beginner, Intermediate, Advanced) */
    private String level;

    /** Country of competitor */
    private String country;
    
    /** Username for login */
    private String username;

    /** Password for login */
    private String password;

    /** Array storing competition scores */
    private int[] scores = new int[5];

    /** Tracks number of scores added */
    private int scoreCount = 0;

    /**
     * Constructs a Competitor object.
     *
     * @param competitorID Unique ID
     * @param name Name object
     * @param level Competition level
     * @param country Country of competitor
     * @param numberOfScores Size of score array
     */
    public Competitor(int competitorID, Name name,
                      String level, String country,
                      String username, String password) {

        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
        this.username = username;
        this.password = password;
    }

    /**
     * Adds a quiz score.
     * Player can only take quiz 5 times.
     *
     * @param score Quiz score
     * @return true if added successfully, false if limit reached
     */
    public boolean addScore(int score) {

        if (scoreCount >= 5) {
            return false;   // Limit reached
        }

        scores[scoreCount] = score;
        scoreCount++;
        return true;
    }

    /**
     * Returns number of attempts used.
     */
    public int getScoreCount() {
        return scoreCount;
    }

    /**
     * Returns the score array.
     *
     * @return int[] of scores
     */
    public int[] getScoreArray() {
    	return Arrays.copyOf(scores, scoreCount);
    }

    /**
     * Calculates overall score.
     * 
     * Method: Average of top 3 scores.
     *
     * @return Overall score as double
     */
    public double getOverallScore() {

        if (scoreCount < 3) return 0;

        int[] copy = Arrays.copyOf(scores, scoreCount);
        Arrays.sort(copy);

        return (copy[scoreCount - 1]
                + copy[scoreCount - 2]
                + copy[scoreCount - 3]) / 3.0;
    }

    /**
     * Checks if player can take quiz again.
     */
    public boolean canTakeQuiz() {
        return scoreCount < 5;
    }

    /**
     * Returns detailed competitor information.
     *
     * @return Full details string
     */
    public String getFullDetails() {
        return "Competitor " + competitorID +
                ", Name: " + name.getFullName() +
                ", Country: " + country +
                ", Level: " + level +
                ", Overall Score: " + getOverallScore();
    }

    /**
     * Returns short details format.
     *
     * Format: CN ID (Initials) has overall score X
     *
     * @return Short details string
     */
    public String getShortDetails() {
        return "CN " + competitorID +
                " (" + name.getInitials() +
                ") has overall score " + getOverallScore();
    }

    /** @return Competitor ID */
    public int getCompetitorID() { return competitorID; }

    /** @return Name object */
    public Name getName() { return name; }

    /** @return Level */
    public String getLevel() { return level; }

    /** @return Country */
    public String getCountry() { return country; }
    
    /** @return Username */
    public String getUsername() { return username; }
    
    /** @return Password */
    public String getPassword() { return password; }

    /** CREATE */
    public static void add(Competitor c) throws SQLException {

        String sql = """
            INSERT INTO Competitors
            (competitor_id, first_name, last_name, level, country, username, password)
            VALUES (?,?,?,?,?,?,?)
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, c.getCompetitorID());
            ps.setString(2, c.getName().getFirstName());
            ps.setString(3, c.getName().getLastName());
            ps.setString(4, c.getLevel());
            ps.setString(5, c.getCountry());
            ps.setString(6, c.getUsername());
            ps.setString(7, c.getPassword());

            ps.executeUpdate();
        }
    }

    /** READ (by ID) */
    public static Competitor getById(int id) throws SQLException {

        String sql = "SELECT * FROM Competitors WHERE competitor_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Name name = new Name(
                        rs.getString("first_name"),
                        rs.getString("last_name"));

                return new Competitor(
                        rs.getInt("competitor_id"),
                        name,
                        rs.getString("level"),
                        rs.getString("country"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }
        }
        return null;
    }

    /** READ (all) */
    public static List<Competitor> getAll()
            throws SQLException {

        Map<Integer, Competitor> playerMap = new LinkedHashMap<>();

        try (Connection conn = DBConnection.getConnection()) {

            String competitorSql = "SELECT * FROM Competitors";

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(competitorSql)) {

                while (rs.next()) {

                    Name name = new Name(
                            rs.getString("first_name"),
                            rs.getString("last_name")
                    );

                    Competitor competitor = new Competitor(
                            rs.getInt("competitor_id"),
                            name,
                            rs.getString("level"),
                            rs.getString("country"),
                            rs.getString("username"),
                            rs.getString("password")
                    );

                    playerMap.put(competitor.getCompetitorID(), competitor);
                }
            }

            String scoreSql = """
                SELECT competitor_id, score
                FROM Scores
                ORDER BY competitor_id, score_id
            """;

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(scoreSql)) {

                while (rs.next()) {

                    int competitorId = rs.getInt("competitor_id");
                    int score = rs.getInt("score");

                    Competitor competitor = playerMap.get(competitorId);

                    if (competitor != null) {

                        if (competitor.getScoreCount() < 5) {
                            competitor.addScore(score);
                        }
                    }
                }
            }
        }

        return new ArrayList<>(playerMap.values());
    }

    /** UPDATE */
    public static void update(Competitor c) throws SQLException {

        String sql = """
            UPDATE Competitors SET
            first_name=?, last_name=?, level=?, country=?, username=?, password=?
            WHERE competitor_id=?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName().getFirstName());
            ps.setString(2, c.getName().getLastName());
            ps.setString(3, c.getLevel());
            ps.setString(4, c.getCountry());
            ps.setString(5, c.getUsername());
            ps.setString(6, c.getPassword());
            ps.setInt(7, c.getCompetitorID());

            ps.executeUpdate();
        }
    }

    /** DELETE */
    public static void delete(int id) throws SQLException {

        String sql = "DELETE FROM Competitors WHERE competitor_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    /** AUTHENTICATE **/
    public static Competitor authenticate(String username, String password)
            throws SQLException {

        String playerSql = """
            SELECT *
            FROM Competitors
            WHERE username = ? AND password = ?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement playerStmt = conn.prepareStatement(playerSql)) {

            playerStmt.setString(1, username);
            playerStmt.setString(2, password);

            ResultSet playerRs = playerStmt.executeQuery();

            if (!playerRs.next()) {
                return null; // invalid login
            }

            // Create Competitor object
            Name name = new Name(
                    playerRs.getString("first_name"),
                    playerRs.getString("last_name")
            );

            Competitor competitor = new Competitor(
                    playerRs.getInt("competitor_id"),
                    name,
                    playerRs.getString("level"),
                    playerRs.getString("country"),
                    playerRs.getString("username"),
                    playerRs.getString("password")
            );

            // Load scores
            String scoreSql = """
                SELECT score
                FROM Scores
                WHERE competitor_id = ?
                ORDER BY score_id ASC
            """;

            try (PreparedStatement scoreStmt = conn.prepareStatement(scoreSql)) {

                scoreStmt.setInt(1, competitor.getCompetitorID());

                ResultSet scoreRs = scoreStmt.executeQuery();

                while (scoreRs.next()) {

                    if (competitor.getScoreCount() < 5) {
                        competitor.addScore(scoreRs.getInt("score"));
                    }
                }
            }

            return competitor;
        }
    }
    
    /** SAVE SCORE **/
    public static void saveScore(int competitorId, int score)
            throws SQLException {

        String sql = "INSERT INTO Scores (competitor_id, score) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, competitorId);
            stmt.setInt(2, score);
            stmt.executeUpdate();
        }
    }

}

