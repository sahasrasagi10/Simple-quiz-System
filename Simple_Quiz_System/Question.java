package Simple_Quiz_System;

import java.util.List;

public class Question {

    private String text;
    private List<String> options; // null for fill-in-the-blank
    private int correctOptionIndex; // used only for MCQ
    private String correctTextAnswer; // used only for fill-in-the-blank
    private int marks;
    private boolean mcq;

    // --------- Constructor for MCQ ---------
    public Question(String text, List<String> options,
            int correctOptionIndex, int marks) {
        this.text = text;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.marks = marks;
        this.mcq = true;
        this.correctTextAnswer = null;
    }

    // --------- Constructor for Fill in the Blank ---------
    public Question(String text, String correctTextAnswer, int marks) {
        this.text = text;
        this.correctTextAnswer = correctTextAnswer;
        this.marks = marks;
        this.mcq = false;
        this.options = null;
        this.correctOptionIndex = -1;
    }

    public void display() {
        System.out.println(text);
        if (mcq && options != null) {
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }
        }
    }

    public boolean isMcq() {
        return mcq;
    }

    public boolean isCorrectOption(int userChoice) {
        return mcq && (userChoice - 1 == correctOptionIndex);
    }

    public boolean isCorrectText(String userAnswer) {
        if (!mcq && correctTextAnswer != null) {
            return correctTextAnswer.equalsIgnoreCase(userAnswer.trim());
        }
        return false;
    }

    public int getMarks() {
        return marks;
    }

    public int getOptionCount() {
        return options == null ? 0 : options.size();
    }
}
