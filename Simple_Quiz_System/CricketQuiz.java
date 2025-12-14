package Simple_Quiz_System;

import java.util.ArrayList;
import java.util.List;

public class CricketQuiz implements QuizCategory {

        private List<Question> questions;

        public CricketQuiz() {
                questions = new ArrayList<>();
                loadQuestions();
        }

        private void loadQuestions() {
                // Load all cricket questions from the text file
                this.questions = FileQuestionLoader.loadQuestionsFromFile("questions/cricket_questions.txt");
        }

        @Override
        public String getCategoryName() {
                return "Cricket";
        }

        @Override
        public List<Question> getQuestions() {
                return questions;
        }
}
