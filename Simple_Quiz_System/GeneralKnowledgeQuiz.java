package Simple_Quiz_System;

import java.util.ArrayList;
import java.util.List;

public class GeneralKnowledgeQuiz implements QuizCategory {

        private List<Question> questions;

        public GeneralKnowledgeQuiz() {
                questions = new ArrayList<>();
                loadQuestions();
        }

        private void loadQuestions() {
                // Load all GK questions from the text file
                this.questions = FileQuestionLoader.loadQuestionsFromFile("questions/gk_questions.txt");
        }

        @Override
        public String getCategoryName() {
                return "General Knowledge";
        }

        @Override
        public List<Question> getQuestions() {
                return questions;
        }
}
