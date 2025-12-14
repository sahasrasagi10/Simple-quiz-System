package Simple_Quiz_System;

import java.util.List;
import java.util.Scanner;

public class QuizEngine {
    private QuizCategory category;

    public QuizEngine(QuizCategory category) {
        this.category = category;
    }

    public int startQuiz(Scanner sc) {
        int totalScore = 0;
        List<Question> questions = category.getQuestions();

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ":");
            q.display();

            boolean correct;

            if (q.isMcq()) {
                System.out.print("Your answer (1-" + q.getOptionCount() + "): ");
                int choice = InputUtils.readIntSafely(sc);
                correct = q.isCorrectOption(choice);
            } else {
                System.out.print("Your answer: ");
                String ans = sc.nextLine();
                correct = q.isCorrectText(ans);
            }

            if (correct) {
                System.out.println("✅ Correct!");
                totalScore += q.getMarks();
            } else {
                System.out.println("❌ Wrong.");
            }
        }

        return totalScore;
    }
}
