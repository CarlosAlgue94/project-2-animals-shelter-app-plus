package org.nouscolls.model;

public class FailedQuestionAttempt {
    private final Question question;
    private final int selectedOptionIndex;

    public FailedQuestionAttempt(Question question, int selectedOptionIndex) {
        this.question = question;
        this.selectedOptionIndex = selectedOptionIndex;
    }

    public Question getQuestion() {
        return question;
    }

    public int getSelectedOptionIndex() {
        return selectedOptionIndex;
    }

    public String getUserAnswerText() {
        if (selectedOptionIndex >= 0 && selectedOptionIndex < question.getOptions().size()) {
            return question.getOptions().get(selectedOptionIndex);
        }
        return "-";
    }

    public String getCorrectAnswerText() {
        return question.getCorrectAnswerText();
    }
}