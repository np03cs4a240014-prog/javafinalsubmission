package com.quizapp.gui;

import javax.swing.*;

import com.quizapp.model.*;

import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * GUI for performing full CRUD operations on Competitor objects.
 * Uses Competitor class and PlayerManager.
 */
public class PlayerCRUDGUI extends JFrame {

    private JTextArea displayArea = new JTextArea();

    public PlayerCRUDGUI() {

        setTitle("Player Management");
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

        addBtn.addActionListener(e -> addPlayer());
        viewBtn.addActionListener(e -> viewAllPlayers());
        updateBtn.addActionListener(e -> updatePlayer());
        deleteBtn.addActionListener(e -> deletePlayer());
        refreshBtn.addActionListener(e -> viewAllPlayers());

        viewAllPlayers();
        setVisible(true);
    }

    /**
     * Adds a new Competitor using Competitor object.
     */
    private void addPlayer() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Player ID:"));

            String first = JOptionPane.showInputDialog("First Name:");
            String last = JOptionPane.showInputDialog("Last Name:");

            // Level Dropdown
            String[] levels = {"Beginner", "Intermediate", "Advanced"};

            String level = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Level:",
                    "Player Level",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    levels,
                    levels[0]
            );

            if (level == null) return; // Cancel pressed
            
            String country = JOptionPane.showInputDialog("Country:");
            String username = JOptionPane.showInputDialog("Username:");
            String password = JOptionPane.showInputDialog("Password:");

            Name name = new Name(first, last);

            Competitor competitor = new Competitor(
                    id, name, level, country, username, password);

            Competitor.add(competitor);

            JOptionPane.showMessageDialog(this, "Player Added.");
            viewAllPlayers();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error adding player.");
        }
    }

    /**
     * Displays all Competitors.
     */
    private void viewAllPlayers() {

        try {
            List<Competitor> players = Competitor.getAll();
            displayArea.setText("");

            for (Competitor c : players) {
                displayArea.append(
                        c.getCompetitorID() + " | "
                                + c.getName().getFullName() + " | "
                                + c.getLevel() + "\n"
                );
            }

        } catch (SQLException e) {
            displayArea.setText("Error loading players.");
        }
    }

    /**
     * Updates existing Competitor using Competitor object.
     */
    private void updatePlayer() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Player ID to update:"));

            Competitor existing = Competitor.getById(id);

            if (existing == null) {
                JOptionPane.showMessageDialog(this, "Player not found.");
                return;
            }

            String first = JOptionPane.showInputDialog("First Name:",
                    existing.getName().getFirstName());
            String last = JOptionPane.showInputDialog("Last Name:",
                    existing.getName().getLastName());

            // Level Dropdown (Preselected)
            String[] levels = {"Beginner", "Intermediate", "Advanced"};

            String level = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Level:",
                    "Player Level",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    levels,
                    existing.getLevel()  // Preselect current level
            );

            if (level == null) return; // Cancel pressed
            
            String country = JOptionPane.showInputDialog("Country:",
                    existing.getCountry());
            String username = JOptionPane.showInputDialog("Username:",
                    existing.getUsername());
            String password = JOptionPane.showInputDialog("Password:",
                    existing.getPassword());

            Name name = new Name(first, last);

            Competitor updated = new Competitor(
                    id, name, level, country, username, password);

            Competitor.update(updated);

            JOptionPane.showMessageDialog(this, "Player Updated.");
            viewAllPlayers();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating player.");
        }
    }

    /**
     * Deletes Competitor.
     */
    private void deletePlayer() {

        try {
            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Player ID to delete:"));

            Competitor.delete(id);

            JOptionPane.showMessageDialog(this, "Player Deleted.");
            viewAllPlayers();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting player.");
        }
    }
}
