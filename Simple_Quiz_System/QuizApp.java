package Simple_Quiz_System;

import java.util.Scanner;

public class QuizApp {

    private static final String RESULTS_FILE = "quiz_results.csv";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--------------- QUIZ SYSTEM ---------------");

        AuthService authService = new AuthService();
        Participant participant = null;

        // MAIN MENU: sign up / login / exit
        while (participant == null) {
            System.out.println("\n1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int menuChoice = InputUtils.readIntSafely(sc);

            if (menuChoice == 1) {
                authService.signup(sc); // create new account
            } else if (menuChoice == 2) {
                participant = authService.login(sc); // try to log in
                if (participant == null) {
                    System.out.println("Login failed 3 times. Back to main menu.");
                }
            } else if (menuChoice == 3) {
                System.out.println("Goodbye!");
                sc.close();
                return;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        // ----- CHOOSE CATEGORY -----
        QuizCategory quizCategory = chooseCategory(sc);
        if (quizCategory == null) {
            System.out.println("Invalid category choice. Exiting...");
            sc.close();
            return;
        }

        System.out.println("\nWelcome, " + participant.getName()
                + "! You selected category: " + quizCategory.getCategoryName());
        System.out.println("-------------------------------------------");

        // ----- RUN QUIZ -----
        QuizEngine engine = new QuizEngine(quizCategory);
        int score = engine.startQuiz(sc);

        // ----- STORE RESULT -----
        Result<Integer> result = new Result<>(participant,
                quizCategory.getCategoryName(),
                score);
        FileManager.saveResultToCsv(RESULTS_FILE, result);

        System.out.println("\nFinal Score for " + participant.getName() + ": " + score);
        System.out.println("Thank you for playing!");

        sc.close();
    }

    private static QuizCategory chooseCategory(Scanner sc) {
        System.out.println("\nChoose a category:");
        System.out.println("1. Cinema");
        System.out.println("2. Cricket");
        System.out.println("3. General Knowledge");
        System.out.print("Enter your choice (1-3): ");

        int choice = InputUtils.readIntSafely(sc);

        switch (choice) {
            case 1:
                return new CinemaQuiz();
            case 2:
                return new CricketQuiz();
            case 3:
                return new GeneralKnowledgeQuiz();
            default:
                return null;
        }
    }
}
