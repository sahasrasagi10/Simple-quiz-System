package Simple_Quiz_System;

import java.util.List;

public interface QuizCategory {
    String getCategoryName();

    List<Question> getQuestions();
}
