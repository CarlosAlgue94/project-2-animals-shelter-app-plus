package org.nouscolls.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private String id;
    private String username;
    private String category;
    private int correctCount;
    private int incorrectCount;
    private int scorePercentage;
    private String playedAt;

    public GameRecord(String username, String category, int correctCount, int incorrectCount) {
        this.username = username.trim();
        this.category = category;
        this.correctCount = correctCount;
        this.incorrectCount = incorrectCount;
        int total = correctCount + incorrectCount;
        this.scorePercentage = total > 0 ? (int) Math.round((correctCount * 100.0) / total) : 0;
        this.playedAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public GameRecord(String id, String username, String category, int correctCount,
                      int incorrectCount, int scorePercentage, String playedAt) {
        this.id = id;
        this.username = username;
        this.category = category;
        this.correctCount = correctCount;
        this.incorrectCount = incorrectCount;
        this.scorePercentage = scorePercentage;
        this.playedAt = playedAt;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getCategory() { return category; }
    public int getCorrectCount() { return correctCount; }
    public int getIncorrectCount() { return incorrectCount; }
    public int getScorePercentage() { return scorePercentage; }
    public String getPlayedAt() { return playedAt; }
}