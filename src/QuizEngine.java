import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    private QuestionBank questionBank;
    private ArrayList<GameRecord> gameRecords;
    private static final String BAD_RESULT = "Every great pet guardian starts by learning! Keep exploring how to care for animals and why adoption changes lives.";
    private static final String REGULAR_RESULT = "Good start! You already know the basics of pet care, and with a little more practice you will be ready to give an adopted pet a wonderful home.";
    private static final String GOOD_RESULT = "Impressive job! You have strong knowledge about responsible pet ownership and what shelter animals need to thrive.";
    private static final String PERFECT_RESULT = "Outstanding! A 100% score—you are a true champion for animal welfare and responsible adoption!";
    private String username = "";
    private String questionsCategory = "";

    public QuizEngine() {

        this.questionBank = new QuestionBank();
        this.questionBank.loadQuestions();
        this.gameRecords = new ArrayList<>();
    }

    public void play(boolean askNewUser, boolean askNewCategory) {

        Scanner scanner = new Scanner(System.in);

        if (askNewUser || this.username.isEmpty()) {
            askUsername(scanner);
        }

        if (askNewCategory || this.questionsCategory.isEmpty()) {
            askCategory(scanner);
        }

        int questionsAmount = 0;

        boolean isQuestionsAmountValid = false;

        while (!isQuestionsAmountValid) {
            System.out.print("How many questions from the " + this.questionsCategory.substring(0, 1).toUpperCase() + questionsCategory.substring(1) + " category do you want? (5 - 20): ");
            try {
                questionsAmount = Integer.parseInt(scanner.nextLine().trim());
                if (questionsAmount >= 5 && questionsAmount <= 20 ) {
                    isQuestionsAmountValid = true;
                } else {
                    System.out.println("Invalid questions amount. Amount must be between 5 and 20");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer from 5 to 20.");
            }
        }

        Question[] askedQuestions = this.questionBank.getRandomByCategory(this.questionsCategory, questionsAmount);
        int correctAnswers = 0;

        for (int i = 0; i < askedQuestions.length; i++) {
            System.out.println(askedQuestions[i].getQuestionText());
            for (Answer answer : askedQuestions[i].getAnswers()) {
                System.out.println(answer);
            }

            boolean isAnswerValid = false;
            String inputAnswer = "";

            while (!isAnswerValid) {
                System.out.print("Enter your answer (A | B | C): ");
                inputAnswer = scanner.nextLine().trim();
                if (validateInput(inputAnswer)) {
                    isAnswerValid = true;
                } else {
                    System.out.println("Invalid answer. Please enter A, B or C.");
                }
            }

            Answer[] answers = askedQuestions[i].getAnswers();
            char inputChar = Character.toUpperCase(inputAnswer.charAt(0));
            boolean isUserRight = false;
            Answer correctAnswer = null;
            int j = 0;

            while (j < answers.length) {
                if (answers[j].isCorrect()) {
                    correctAnswer = answers[j];
                }
                if (answers[j].getChoiceLabel() == inputChar && answers[j].isCorrect()) {
                    isUserRight = true;
                }
                j++;
            }
            if (isUserRight) {
                System.out.println("Correct!");
                correctAnswers++;
            } else {
                System.out.println("Incorrect! The correct answer was: " + correctAnswer);
            }
        }

        int incorrectAnswers = questionsAmount - correctAnswers;
        double percentageScore = calculateScore(correctAnswers, questionsAmount);

        System.out.println("\n~~~ Game Summary ~~~");
        System.out.println("Correct answers: " + correctAnswers);
        System.out.println("Incorrect answers: " + incorrectAnswers);
        System.out.println(getFeedBackMessage(percentageScore));

        this.gameRecords.add(new GameRecord(username, correctAnswers, incorrectAnswers));
    }

    public boolean validateInput(String input) {
        return input != null && (input.equalsIgnoreCase("a") || input.equalsIgnoreCase("b") || input.equalsIgnoreCase("c"));
    }

    public double calculateScore(int correctAnswers, int totalQuestions) {
        return (1.0 * correctAnswers / totalQuestions) * 100;
    }

    public String getFeedBackMessage(double score) {
        String formattedScore = String.format("%.2f%%", score);
        if (score <= 33.0) {
            return "Score: " + formattedScore + " - " + BAD_RESULT;
        } else if (score <= 66.0) {
            return "Score: " + formattedScore + " - " + REGULAR_RESULT;
        } else if (score < 100.0) {
            return "Score: " + formattedScore + " - " + GOOD_RESULT;
        } else {
            return "Score: " + formattedScore + " - " + PERFECT_RESULT;
        }
    }

    public ArrayList<GameRecord> getGameRecords() {
        return this.gameRecords;
    }

    public boolean askYesOrNo(Scanner scanner, String question) {
        boolean isValid = false;
        boolean result = false;

        while (!isValid) {
            System.out.print(question + " ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("yes") || input.equalsIgnoreCase("y")) {
                result = true;
                isValid = true;
            } else if (input.equalsIgnoreCase("no") || input.equalsIgnoreCase("n")) {
                result = false;
                isValid = true;
            } else {
                System.out.println("Invalid input. Please enter Yes or No.");
            }
        }
        return result;
    }

    public void askUsername(Scanner scanner) {
        boolean isUsernameValid = false;

        while (!isUsernameValid) {
            System.out.print("What's your username? ");
            this.username = scanner.nextLine().trim();
            if (!this.username.isEmpty()) {
                isUsernameValid = true;
            }
        }
    }

    public void askCategory(Scanner scanner) {
        boolean isCategoryValid = false;

        while (!isCategoryValid) {
            System.out.print("Which category of animals you want to be asked about? (Dogs | Cats | Birds) ");
            String category = scanner.nextLine().trim();
            if (category.equalsIgnoreCase("Dogs")) {
                questionsCategory = "Dogs";
                isCategoryValid = true;
            } else if (category.equalsIgnoreCase("Cats")) {
                questionsCategory = "Cats";
                isCategoryValid = true;
            } else if (category.equalsIgnoreCase("Birds")) {
                questionsCategory = "Birds";
                isCategoryValid = true;
            } else {
                System.out.println("Invalid category. Try again.");
            }
        }
    }
}