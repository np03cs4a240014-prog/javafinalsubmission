package com.quizapp.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The CompetitorList class manages a collection
 * of Competitor objects.
 * 
 * Responsibilities:
 * - Store competitors
 * - Find competitor by ID
 * - Generate reports
 * - Calculate statistics
 * 
 * This class follows the Single Responsibility Principle.
 * 
 * @author YourName
 * @version 1.0
 */
public class CompetitorList {

    /** List storing all competitors */
    private List<Competitor> competitors;

    /**
     * Constructs a CompetitorList.
     */
    public CompetitorList(List<Competitor> competitors) {
        this.competitors = competitors;
    }


    /**
     * Adds a competitor to the list.
     *
     * @param c Competitor object
     */
    public void addCompetitor(Competitor c) {
        competitors.add(c);
    }

    /**
     * Finds competitor by ID.
     *
     * @param id Competitor ID
     * @return Competitor object or null
     */
    public Competitor findByID(int id) {
        for (Competitor c : competitors) {
            if (c.getCompetitorID() == id)
                return c;
        }
        return null;
    }

    /**
     * Prints full report of all competitors.
     */
    public void printReport() {

        System.out.println("---- Competitor Report ----");

        for (Competitor c : competitors) {
            System.out.println(c.getFullDetails());
        }

        printTopPerformer();
        printStatistics();
    }

    /**
     * Displays competitor with highest score.
     */
    private void printTopPerformer() {

        if (competitors.isEmpty()) return;

        Competitor top = competitors.get(0);

        for (Competitor c : competitors) {
            if (c.getOverallScore() > top.getOverallScore()) {
                top = c;
            }
        }

        System.out.println("\nTop Performer: "
                + top.getName().getFullName()
                + " Score: " + top.getOverallScore());
    }
    

    private void printStatistics() {

        Map<Integer, Integer> frequency = new HashMap<>();

        for (Competitor c : competitors) {
            for (int score : c.getScoreArray()) {
                frequency.put(score,
                        frequency.getOrDefault(score, 0) + 1);
            }
        }

        System.out.println("\nScore Frequency:");
        for (int score : frequency.keySet()) {
            System.out.println("Score " + score +
                    " = " + frequency.get(score));
        }
    }
}

