import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String username;
    private LocalDateTime dateTime;
    private int correctAnswers;
    private int incorrectAnswers;

    public GameRecord(String username, int correctAnswers, int incorrectAnswers) {
        this.username = username;
        this.dateTime = LocalDateTime.now();
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedDateTime = dateTime.format(formatter);
        return  "username: " + this.username + " | " +
                "dateTime: " + formattedDateTime + " | " +
                "correctAnswers: " + correctAnswers + " | " +
                "incorrectAnswers: " + incorrectAnswers;
    }
}