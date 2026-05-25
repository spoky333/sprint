package com.example.sprint2.model;
import java.util.List;

public class Question {
    public static final String TYPE_MCQ = "MCQ";
    public static final String TYPE_FILL = "FILL";

    private String type, questionText, correctAnswerText, explanation;
    private List<String> options;
    private int correctAnswerIndex;

    public Question(String type, String questionText, List<String> options, int correctAnswerIndex, String explanation) {
        this.type = type; this.questionText = questionText; this.options = options;
        this.correctAnswerIndex = correctAnswerIndex; this.explanation = explanation;
    }

    public Question(String type, String questionText, String correctAnswerText, String explanation) {
        this.type = type; this.questionText = questionText;
        this.correctAnswerText = correctAnswerText; this.explanation = explanation;
    }

    public String getType() { return type; }
    public String getQuestionText() { return questionText; }
    public List<String> getOptions() { return options; }
    public int getCorrectAnswerIndex() { return correctAnswerIndex; }
    public String getCorrectAnswerText() { return correctAnswerText; }
    public String getExplanation() { return explanation; }
}