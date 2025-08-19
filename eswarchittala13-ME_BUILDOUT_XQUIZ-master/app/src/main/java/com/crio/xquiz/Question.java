package com.crio.xquiz;

import java.util.*;

public class Question {
    private String questionText;
    private String answer;
    private List<String> choices;

    // Constructor with validation
    public Question(String questionText, List<String> choices, String answer) {
        if (questionText == null || questionText.trim().isEmpty()) {
            System.out.println("Question text cannot be null or empty!");
        } else if (choices == null || choices.isEmpty()) {
            System.out.println("Choices cannot be null or empty!");
        } else if (answer == null || answer.trim().isEmpty()) {
            System.out.println("Answer cannot be null or empty!");
        } else if (!choices.contains(answer)) {
            System.out.println("Answer is not present among the choices!");
        } else {
            this.questionText = questionText;
            this.choices = choices;
            this.answer = answer;
        }
    }

    // Getter for answer
    public String getAnswer() {
        return answer;
    }

    // Getter for questionText
    public String getQuestionText() {
        return questionText;
    }

    // Getter for choices
    public List<String> getChoices() {
        return choices;
    }

    // Check if provided answer matches the correct answer
    public boolean checkAnswer(String answer) {
        return this.answer.equals(answer);
    }

    // Display the question and choices
    public void display() {
        System.out.println(getQuestionText());
        for (int i = 0; i < choices.size(); i++) {
            int choiceNumber = i + 1;
            System.out.println(choiceNumber + ":" + choices.get(i));
        }
    }
}
