package com.crio.xquiz;

import java.util.*;

public class Quiz {
    private String quizName;
    private List<Question> questions;
    private int finalScore;

    // Constructor
    public Quiz(String quizName) {
        if (quizName == null || quizName.trim().isEmpty()) {
            System.out.println("Quiz Name cannot be null or empty!");
        } else {
            this.quizName = quizName;
            this.questions = new ArrayList<>();
            this.finalScore = 0;
        }
    }

    // Getter for quizName
    public String getQuizName() {
        return quizName;
    }

    // Getter for questions
    public List<Question> getQuestions() {
        return questions;
    }

    // Getter for finalScore
    public int getFinalScore() {
        return finalScore;
    }

    // Method to add a question
    public void addQuestion(Question question) {
        if (question == null) {
            System.out.println("Question cannot be null!");
        } else {
            questions.add(question);
        }
    }

    // Method to attempt the quiz
    public void attemptQuiz() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < questions.size(); ++i) {
            questions.get(i).display();
            int opt = sc.nextInt();
            if (opt < 1 || opt > questions.get(i).getChoices().size()) {
                System.out.println("Please choose a number between 1 and " + questions.get(i).getChoices().size());
                i--; // Retry the same question
            } else if (questions.get(i).checkAnswer(questions.get(i).getChoices().get(opt - 1))) {
                finalScore++;
            }
        }
        sc.close();
    }

    // Method to reveal answer key
    public void revealAnswerKey() {
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Question no. " + (i + 1) + " : " + questions.get(i).getQuestionText() +
                               "\nAnswer no. " + (i + 1) + " : " + questions.get(i).getAnswer());
        }
    }
}
