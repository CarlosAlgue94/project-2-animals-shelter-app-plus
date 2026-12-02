package org.nouscolls.view;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import org.nouscolls.MainApp;
import org.nouscolls.model.Question;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class QuizView {
    private final MainApp app;
    private final QuizService quizService;
    private final BorderPane root;
    private Integer selectedOptionInCurrent = null;

    public QuizView(MainApp app, QuizService quizService) {
        this.app = app;
        this.quizService = quizService;
        this.root = new BorderPane();
        this.root.setFocusTraversable(true);
        renderCurrentQuestion();
    }

    private void renderCurrentQuestion() {
        root.setPadding(new Insets(24));

        // Top language switcher
        root.setTop(new LanguageBar(() -> {
            quizService.switchSessionLanguage(I18nManager.getCurrentLanguageCode());
            renderCurrentQuestion();
        }));

        Question q = quizService.getCurrentQuestion();
        int currentNum = quizService.getCurrentQuestionNumber();
        int total = quizService.getTotalQuestions();

        // Header with counter, score & progress bar
        Label counterLabel = new Label(I18nManager.format("quiz.question.counter", currentNum, total));
        counterLabel.getStyleClass().add("section-label");

        Label scoreLabel = new Label(I18nManager.format("quiz.score.live", quizService.getCorrectCount()));
        scoreLabel.getStyleClass().add("section-label");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox topInfo = new HBox(counterLabel, spacer, scoreLabel);

        ProgressBar progressBar = new ProgressBar((double) (currentNum - 1) / total);
        progressBar.setMaxWidth(Double.MAX_VALUE);

        VBox headerBox = new VBox(8, topInfo, progressBar);
        headerBox.setMaxWidth(640);
        headerBox.setAlignment(Pos.CENTER);

        // Question card
        VBox card = new VBox(16);
        card.getStyleClass().add("card");
        card.setMaxWidth(640);

        Label statementLabel = new Label(q.getStatement());
        statementLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #25211E;");
        statementLabel.setWrapText(true);

        VBox optionsBox = new VBox(10);
        List<Button> optionButtons = new ArrayList<>();
        char[] prefixes = {'A', 'B', 'C'};

        Label feedbackLabel = new Label();
        feedbackLabel.setWrapText(true);
        feedbackLabel.setMaxWidth(Double.MAX_VALUE);
        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false);

        Label tipLabel = new Label("💡 " + q.getEducationalTip());
        tipLabel.getStyleClass().add("tip-box");
        tipLabel.setWrapText(true);
        tipLabel.setMaxWidth(Double.MAX_VALUE);
        tipLabel.setVisible(false);
        tipLabel.setManaged(false);

        boolean isLast = (currentNum == total);
        Button nextBtn = new Button(I18nManager.get(isLast ? "quiz.finish" : "quiz.next"));
        nextBtn.getStyleClass().add("btn-primary");
        nextBtn.setDisable(true);

        Button quitBtn = new Button(I18nManager.get("quiz.quit"));
        quitBtn.getStyleClass().add("btn-secondary");
        quitBtn.setOnAction(e -> confirmQuit());

        for (int i = 0; i < q.getOptions().size(); i++) {
            final int chosenIndex = i;
            Button optBtn = new Button(prefixes[i] + ")  " + q.getOptions().get(i));
            optBtn.getStyleClass().add("option-button");
            optBtn.setMaxWidth(Double.MAX_VALUE);
            optBtn.setWrapText(true);

            optBtn.setOnAction(e -> {
                if (selectedOptionInCurrent != null) return;
                selectedOptionInCurrent = chosenIndex;

                boolean isCorrect = quizService.submitAnswer(chosenIndex);
                applyAnsweredVisualState(q, chosenIndex, isCorrect, optionButtons, feedbackLabel, tipLabel, nextBtn);
                scoreLabel.setText(I18nManager.format("quiz.score.live", quizService.getCorrectCount()));
                root.requestFocus();
            });

            optionButtons.add(optBtn);
            optionsBox.getChildren().add(optBtn);
        }

        // Restore visual state if user switched language after answering this question
        if (selectedOptionInCurrent != null) {
            boolean wasCorrect = (selectedOptionInCurrent == q.getCorrectIndex());
            applyAnsweredVisualState(q, selectedOptionInCurrent, wasCorrect, optionButtons, feedbackLabel, tipLabel, nextBtn);
        }

        nextBtn.setOnAction(e -> {
            selectedOptionInCurrent = null;
            if (quizService.advanceToNextQuestion()) {
                renderCurrentQuestion();
            } else {
                quizService.finishAndSaveGame();
                app.showSummaryView();
            }
        });

        // Keyboard shortcuts: A/B/C (case-insensitive) to answer, Enter/Space to advance
        root.setOnKeyPressed((KeyEvent event) -> {
            KeyCode code = event.getCode();
            String text = event.getText() != null ? event.getText().toUpperCase() : "";
            if (selectedOptionInCurrent == null) {
                int idx = -1;
                if (code == KeyCode.A || "A".equals(text)) idx = 0;
                else if (code == KeyCode.B || "B".equals(text)) idx = 1;
                else if (code == KeyCode.C || "C".equals(text)) idx = 2;

                if (idx >= 0 && idx < optionButtons.size()) {
                    optionButtons.get(idx).fire();
                    event.consume();
                }
            } else if ((code == KeyCode.ENTER || code == KeyCode.SPACE) && !nextBtn.isDisabled()) {
                nextBtn.fire();
                event.consume();
            }
        });

        Region bottomSpacer = new Region();
        HBox.setHgrow(bottomSpacer, Priority.ALWAYS);
        HBox bottomBar = new HBox(12, quitBtn, bottomSpacer, nextBtn);
        bottomBar.setAlignment(Pos.CENTER);

        card.getChildren().addAll(statementLabel, optionsBox, feedbackLabel, tipLabel, bottomBar);

        VBox centerLayout = new VBox(16, headerBox, card);
        centerLayout.setAlignment(Pos.CENTER);
        root.setCenter(centerLayout);

        Platform.runLater(root::requestFocus);
    }

    private void applyAnsweredVisualState(Question q, int chosenIndex, boolean isCorrect,
                                          List<Button> optionButtons, Label feedbackLabel,
                                          Label tipLabel, Button nextBtn) {
        for (Button b : optionButtons) {
            b.setDisable(true);
        }
        optionButtons.get(q.getCorrectIndex()).getStyleClass().add("option-correct");
        if (isCorrect) {
            feedbackLabel.setText(I18nManager.get("quiz.feedback.correct"));
            feedbackLabel.setStyle("-fx-font-size: 14.5px; -fx-font-weight: bold; -fx-text-fill: #25211E; " +
                    "-fx-background-color: #DCE8D9; -fx-border-color: #6E5D4F; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 8 12;");
        } else {
            optionButtons.get(chosenIndex).getStyleClass().add("option-wrong");
            feedbackLabel.setText(I18nManager.format("quiz.feedback.incorrect", q.getCorrectAnswerText()));
            feedbackLabel.setStyle("-fx-font-size: 14.5px; -fx-font-weight: bold; -fx-text-fill: #25211E; " +
                    "-fx-background-color: #FBE9E9; -fx-border-color: #D96B6B; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 8 12;");
        }
        feedbackLabel.setVisible(true);
        feedbackLabel.setManaged(true);
        tipLabel.setVisible(true);
        tipLabel.setManaged(true);
        nextBtn.setDisable(false);
    }

    private void confirmQuit() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(root.getScene().getWindow());
        alert.setTitle(I18nManager.get("quiz.quit.title"));
        alert.setHeaderText(I18nManager.get("quiz.quit.header"));
        alert.setContentText(I18nManager.get("quiz.quit.content"));
        alert.getDialogPane().getStylesheets().addAll(root.getScene().getStylesheets());
        alert.getDialogPane().setStyle("-fx-background-color: #F7F4EF;");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            app.showWelcomeView();
        } else {
            root.requestFocus();
        }
    }

    public Parent getView() {
        return root;
    }
}