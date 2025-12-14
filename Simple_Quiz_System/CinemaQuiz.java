package Simple_Quiz_System;

import java.util.ArrayList;

import java.util.List;

public class CinemaQuiz implements QuizCategory {
    private List<Question> questions;

    public CinemaQuiz() {
        questions = new ArrayList<>();
        loadQuestions();
    }

    // Q1 – fill in the blank
    private void loadQuestions() {
        this.questions = FileQuestionLoader.loadQuestionsFromFile("questions/cinema_questions.txt");
    }

    @Override
    public String getCategoryName() {
        return "Cinema";
    }

    @Override
    public List<Question> getQuestions() {
        return questions;
    }
}
