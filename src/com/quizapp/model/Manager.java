package com.quizapp.model;

import java.util.*;
import java.sql.*;

import com.quizapp.gui.*;

/**
 * The Manager class is the entry point of the application.
 * 
 * Responsibilities:
 * - Controls program execution
 * - Loads competitors
 * - Generates reports
 * - Launches quiz GUI
 * 
 * This class contains the main method.
 * 
 * @author YourName
 * @version 1.0
 */
public class Manager {

    /**
     * Main method – program entry point.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        try {

        	List<Competitor> data = Competitor.getAll();

        	CompetitorList list = new CompetitorList(data);

            list.printReport();

            Scanner sc = new Scanner(System.in);
            System.out.println("\nEnter Competitor ID:");
            int id = sc.nextInt();

            Competitor c = list.findByID(id);

            if (c != null) {
                System.out.println(c.getShortDetails());
            } else {
                System.out.println("Invalid Competitor ID.");
            }

        } catch (SQLException e) {
            System.out.println("Database connection error: "
                    + e.getMessage());
        }
    }
}

