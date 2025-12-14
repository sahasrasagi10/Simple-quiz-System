package Simple_Quiz_System;

public class Result<T extends Number> {
    private Participant participant;
    private String categoryName;
    private T score;

    public Result(Participant participant, String categoryName, T score) {
        this.participant = participant;
        this.categoryName = categoryName;
        this.score = score;
    }

    public Participant getParticipant() {
        return participant;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public T getScore() {
        return score;
    }
}
