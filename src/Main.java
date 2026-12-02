import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("~~~ Welcome to the Nous Colls Animal Shelter Responsible Tenancy Quiz ~~~");

        QuizEngine quizEngine = new QuizEngine();
        quizEngine.play(true, true);

        boolean playersWantsToLeave =  false;

        while (!playersWantsToLeave) {
            System.out.print("What do you want to do? (Play again | Exit) ");
            String command = scanner.nextLine();
            if (command.equalsIgnoreCase("play again")) {
                String newUsernameQuestion = "Do you want to use the same username? (Yes | No)";

                boolean keepUsername = quizEngine.askYesOrNo(scanner, newUsernameQuestion);
                boolean askNewUser = !keepUsername;
                boolean askNewCategory = true;

                if (keepUsername) {
                    String newCategoryQuestion = "Do you want to be asked about the same category? (Yes | No)";
                    boolean keepCategory = quizEngine.askYesOrNo(scanner, newCategoryQuestion);
                    askNewCategory = !keepCategory;
                }
                quizEngine.play(askNewUser, askNewCategory);
            }  else if (command.equalsIgnoreCase("exit")) {
                playersWantsToLeave = true;
                showStatistics(quizEngine.getGameRecords());
                System.out.println("Goodbye, and always adopt responsibly!");
            } else {
                System.out.println("Invalid command. Please enter Play again or Exit");
            }
        }
        scanner.close();
    }

    public static void showStatistics(ArrayList<GameRecord> records) {
        for (GameRecord gameRecord : records) {
            System.out.println(gameRecord);
        }
    }
}