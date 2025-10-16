package com.kjk.quiz;

public class Question {
    private String question, optionA, optionB, optionC, optionD;
    private char correct;

    public Question(String q, String a, String b, String c, String d, char correct) {
        this.question = q;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correct = correct;
    }

    public String getQuestion() { return question; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public char getCorrect() { return correct; }
}
