
package Simple_Quiz_System;

import java.io.*;
import java.util.*;

public class FileQuestionLoader {

    public static List<Question> loadQuestionsFromFile(String filePath) {
        List<Question> questions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {

                line = line.trim();
                if (line.isEmpty() || line.startsWith("#"))
                    continue;

                String[] parts = line.split("\\|");

                if (parts.length == 2) {
                    // Fill-in-the-blank
                    String qText = parts[0].trim();
                    String ans = parts[1].trim();
                    questions.add(new Question(qText, ans, 1));
                } else if (parts.length == 3) {
                    // MCQ
                    String qText = parts[0].trim();
                    List<String> options = Arrays.asList(parts[1].split("\\s*,\\s*"));
                    int correctIdx = Integer.parseInt(parts[2].trim()) - 1;
                    questions.add(new Question(qText, options, correctIdx, 1));
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading questions from " + filePath + ": " + e.getMessage());
        }

        return questions;
    }
}
