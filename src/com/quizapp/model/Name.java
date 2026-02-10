package com.quizapp.model;

/**
 * The Name class represents a person's name.
 * It stores the first and last name of a competitor.
 * 
 * This class is used inside the Competitor class.
 * 
 * @author YourName
 * @version 1.0
 */
public class Name {

    /** First name of the competitor */
    private String firstName;

    /** Last name of the competitor */
    private String lastName;

    /**
     * Constructs a Name object.
     *
     * @param firstName The first name
     * @param lastName  The last name
     */
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Returns the full name.
     *
     * @return Full name as a String
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Returns initials of the name.
     *
     * @return Initials as a String
     */
    public String getInitials() {
        return "" + firstName.charAt(0) + lastName.charAt(0);
    }

    /** @return First name */
    public String getFirstName() { return firstName; }

    /** @return Last name */
    public String getLastName() { return lastName; }
}

