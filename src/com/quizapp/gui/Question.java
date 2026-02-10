package com.quizapp.gui;

/**
 * Represents a quiz question.
 */
public class Question {

    private int questionID;
    private String text;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private char correctAnswer;
    private String difficulty;

    /**
     * Full constructor.
     */
    public Question(int questionID, String text,
                    String optionA, String optionB,
                    String optionC, String optionD,
                    char correctAnswer, String difficulty) {

        this.questionID = questionID;
        this.text = text;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = Character.toUpperCase(correctAnswer);
        this.difficulty = difficulty;
    }

    /**
     * Checks if selected answer is correct.
     *
     * @param selectedAnswer The selected option (A/B/C/D)
     * @return true if correct
     */
    public boolean isCorrect(char selectedAnswer) {
        return Character.toUpperCase(selectedAnswer) == correctAnswer;
    }

    public int getQuestionID() { return questionID; }
    public String getText() { return text; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public char getCorrectAnswer() { return correctAnswer; }
    public String getDifficulty() { return difficulty; }
}
