public class Answer {
    private char choiceLabel;
    private String optionText;
    private boolean isCorrect;

    public Answer(char choiceLabel, String optionText, boolean isCorrect) {
        this.choiceLabel = Character.toUpperCase(choiceLabel);
        this.optionText = optionText;
        this.isCorrect = isCorrect;
    }

    public char getChoiceLabel() {
        return this.choiceLabel;
    }

    public boolean isCorrect() {
        return this.isCorrect;
    }

    @Override
    public String toString() {
        return choiceLabel + ": " + optionText;
    }
}