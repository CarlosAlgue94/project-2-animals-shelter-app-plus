package org.nouscolls.service;

import org.nouscolls.model.FailedQuestionAttempt;
import org.nouscolls.model.GameRecord;
import org.nouscolls.model.Question;
import org.nouscolls.repository.DataRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizService {

    public enum FeedbackTier {
        BAD,
        REGULAR,
        GOOD,
        PERFECT
    }

    private final DataRepository repository;

    private String currentUsername = "";
    private String currentCategory = "DOGS";
    private String currentLanguage = "EN";

    private List<Integer> sessionPoolIndices = new ArrayList<>();
    private List<Question> sessionQuestions = new ArrayList<>();
    private List<FailedQuestionAttempt> failedAttempts = new ArrayList<>();
    private List<Integer> failedQuestionSessionIndices = new ArrayList<>();
    private int currentQuestionIndex = 0;
    private int correctCount = 0;
    private GameRecord lastSavedRecord = null;

    public QuizService(DataRepository repository) {
        this.repository = repository;
    }

    public boolean isValidUsername(String username) {
        if (username == null) return false;
        String trimmed = username.trim();
        return !trimmed.isEmpty() && trimmed.length() <= 20;
    }

    public void startNewSession(String username, String category, String language, int amount) {
        if (!isValidUsername(username)) {
            throw new IllegalArgumentException("Username must be between 1 and 20 characters.");
        }
        if (amount < 5 || amount > 20) {
            throw new IllegalArgumentException("Question amount must be between 5 and 20.");
        }

        this.currentUsername = username.trim();
        this.currentCategory = category.toUpperCase();
        this.currentLanguage = language.toUpperCase();

        List<Question> pool = repository.findQuestionsByCategoryAndLanguage(this.currentCategory, this.currentLanguage);
        if (pool.size() < amount) {
            throw new IllegalStateException("Not enough questions in database for category " + this.currentCategory);
        }

        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < pool.size(); i++) {
            indices.add(i);
        }
        Collections.shuffle(indices);

        this.sessionPoolIndices = new ArrayList<>(indices.subList(0, amount));
        this.sessionQuestions = new ArrayList<>();
        for (int idx : this.sessionPoolIndices) {
            this.sessionQuestions.add(pool.get(idx));
        }

        this.failedAttempts = new ArrayList<>();
        this.failedQuestionSessionIndices = new ArrayList<>();
        this.currentQuestionIndex = 0;
        this.correctCount = 0;
    }

    public void switchSessionLanguage(String newLanguage) {
        String targetLang = newLanguage.toUpperCase();
        if (this.currentLanguage.equals(targetLang) || sessionPoolIndices.isEmpty()) {
            this.currentLanguage = targetLang;
            return;
        }

        List<Question> translatedPool = repository.findQuestionsByCategoryAndLanguage(this.currentCategory, targetLang);
        if (translatedPool.size() <= Collections.max(sessionPoolIndices)) {
            return;
        }

        List<Question> translatedSession = new ArrayList<>();
        for (int poolIdx : sessionPoolIndices) {
            translatedSession.add(translatedPool.get(poolIdx));
        }
        this.sessionQuestions = translatedSession;
        this.currentLanguage = targetLang;

        List<FailedQuestionAttempt> updatedFailed = new ArrayList<>();
        for (int i = 0; i < failedAttempts.size(); i++) {
            int sessionIdx = failedQuestionSessionIndices.get(i);
            int chosenOpt = failedAttempts.get(i).getSelectedOptionIndex();
            updatedFailed.add(new FailedQuestionAttempt(sessionQuestions.get(sessionIdx), chosenOpt));
        }
        this.failedAttempts = updatedFailed;
    }

    public Question getCurrentQuestion() {
        if (currentQuestionIndex >= 0 && currentQuestionIndex < sessionQuestions.size()) {
            return sessionQuestions.get(currentQuestionIndex);
        }
        return null;
    }

    public boolean submitAnswer(int selectedOptionIndex) {
        Question current = getCurrentQuestion();
        if (current == null) {
            throw new IllegalStateException("No active question to answer.");
        }

        boolean isCorrect = (selectedOptionIndex == current.getCorrectIndex());
        if (isCorrect) {
            correctCount++;
        } else {
            failedAttempts.add(new FailedQuestionAttempt(current, selectedOptionIndex));
            failedQuestionSessionIndices.add(currentQuestionIndex);
        }
        return isCorrect;
    }

    public boolean advanceToNextQuestion() {
        currentQuestionIndex++;
        return currentQuestionIndex < sessionQuestions.size();
    }

    public GameRecord finishAndSaveGame() {
        int total = sessionQuestions.size();
        int incorrectCount = total - correctCount;
        GameRecord record = new GameRecord(currentUsername, currentCategory, correctCount, incorrectCount);
        repository.saveGameRecord(record);
        this.lastSavedRecord = record;
        return record;
    }

    public GameRecord getLastSavedRecord() {
        return lastSavedRecord;
    }

    public double calculateScorePercentage() {
        if (sessionQuestions.isEmpty()) return 0.0;
        return (100.0 * correctCount) / sessionQuestions.size();
    }

    public FeedbackTier getFeedbackTier(double score) {
        if (score <= 33.0) {
            return FeedbackTier.BAD;
        } else if (score <= 66.0) {
            return FeedbackTier.REGULAR;
        } else if (score < 100.0) {
            return FeedbackTier.GOOD;
        } else {
            return FeedbackTier.PERFECT;
        }
    }

    public List<GameRecord> getAllStatistics() {
        return repository.findAllGameRecords();
    }

    public String getCurrentUsername() { return currentUsername; }
    public String getCurrentCategory() { return currentCategory; }
    public String getCurrentLanguage() { return currentLanguage; }
    public int getCurrentQuestionNumber() { return currentQuestionIndex + 1; }
    public int getTotalQuestions() { return sessionQuestions.size(); }
    public int getCorrectCount() { return correctCount; }
    public int getIncorrectCount() { return sessionQuestions.size() - correctCount; }
    public List<FailedQuestionAttempt> getFailedAttempts() { return Collections.unmodifiableList(failedAttempts); }
}