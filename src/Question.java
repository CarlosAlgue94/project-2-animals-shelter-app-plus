import java.util.Objects;

public class Question {
    private String questionText;
    private String category;
    private Answer[] answers;

    public Question(String questionText, String category, Answer[] answers) {
        this.questionText = questionText;
        this.category = category;
        this.answers = answers;
    }

    public String getQuestionText() {
        return this.questionText;
    }

    public String getCategory() {
        return this.category;
    }

    public Answer[] getAnswers() {
        return this.answers;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Question question)) return false;
        return Objects.equals(questionText, question.questionText) && Objects.equals(category, question.category) && Objects.deepEquals(answers, question.answers);
    }
}