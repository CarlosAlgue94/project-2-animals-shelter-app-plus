package org.nouscolls.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.*;
import org.nouscolls.MainApp;
import org.nouscolls.model.Question;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

import java.util.ArrayList;
import java.util.List;

public class QuizView {
    private final MainApp app;
    private final QuizService quizService;
    private final BorderPane root;

    public QuizView(MainApp app, QuizService quizService) {
        this.app = app;
        this.quizService = quizService;
        this.root = new BorderPane();
        renderCurrentQuestion();
    }

    private void renderCurrentQuestion() {
        root.setPadding(new Insets(24));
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
        statementLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        statementLabel.setWrapText(true);

        VBox optionsBox = new VBox(10);
        List<Button> optionButtons = new ArrayList<>();
        char[] prefixes = {'A', 'B', 'C'};

        Label feedbackLabel = new Label();
        feedbackLabel.setWrapText(true);
        feedbackLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        feedbackLabel.setVisible(false);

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

        for (int i = 0; i < q.getOptions().size(); i++) {
            final int chosenIndex = i;
            Button optBtn = new Button(prefixes[i] + ")  " + q.getOptions().get(i));
            optBtn.getStyleClass().add("option-button");
            optBtn.setMaxWidth(Double.MAX_VALUE);
            optBtn.setWrapText(true);

            optBtn.setOnAction(e -> {
                boolean isCorrect = quizService.submitAnswer(chosenIndex);
                for (Button b : optionButtons) {
                    b.setDisable(true);
                }

                optionButtons.get(q.getCorrectIndex()).getStyleClass().add("option-correct");
                if (isCorrect) {
                    feedbackLabel.setText(I18nManager.get("quiz.feedback.correct"));
                    feedbackLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #2E7D52;");
                } else {
                    optBtn.getStyleClass().add("option-wrong");
                    feedbackLabel.setText(I18nManager.format("quiz.feedback.incorrect", q.getCorrectAnswerText()));
                    feedbackLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #C0392B;");
                }

                feedbackLabel.setVisible(true);
                tipLabel.setVisible(true);
                tipLabel.setManaged(true);
                nextBtn.setDisable(false);
                scoreLabel.setText(I18nManager.format("quiz.score.live", quizService.getCorrectCount()));
            });

            optionButtons.add(optBtn);
            optionsBox.getChildren().add(optBtn);
        }

        nextBtn.setOnAction(e -> {
            if (quizService.advanceToNextQuestion()) {
                renderCurrentQuestion();
            } else {
                quizService.finishAndSaveGame();
                app.showSummaryView();
            }
        });

        HBox bottomBar = new HBox(nextBtn);
        bottomBar.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(statementLabel, optionsBox, feedbackLabel, tipLabel, bottomBar);

        VBox centerLayout = new VBox(16, headerBox, card);
        centerLayout.setAlignment(Pos.CENTER);
        root.setCenter(centerLayout);
    }

    public Parent getView() {
        return root;
    }
}