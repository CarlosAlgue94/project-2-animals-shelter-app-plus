package org.nouscolls.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import org.nouscolls.MainApp;
import org.nouscolls.model.FailedQuestionAttempt;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

import java.util.List;

public class SummaryView {
    private final MainApp app;
    private final QuizService quizService;
    private final BorderPane root;

    public SummaryView(MainApp app, QuizService quizService) {
        this.app = app;
        this.quizService = quizService;
        this.root = new BorderPane();
        buildUI();
    }

    private void buildUI() {
        root.setPadding(new Insets(24));

        // Top language switcher
        root.setTop(new LanguageBar(() -> {
            quizService.switchSessionLanguage(I18nManager.getCurrentLanguageCode());
            app.showSummaryView();
        }));

        VBox card = new VBox(14);
        card.getStyleClass().add("card");
        card.setMaxWidth(660);

        Label title = new Label(I18nManager.get("summary.title"));
        title.getStyleClass().add("title-label");

        double percentage = quizService.calculateScorePercentage();
        int roundedPct = (int) Math.round(percentage);

        Label playerInfo = new Label(I18nManager.format(
                "summary.player",
                quizService.getCurrentUsername(),
                I18nManager.getCategoryName(quizService.getCurrentCategory())
        ));
        playerInfo.getStyleClass().add("subtitle-label");

        Label statsLabel = new Label(I18nManager.format(
                "summary.stats", quizService.getCorrectCount(), quizService.getIncorrectCount(), roundedPct
        ));
        statsLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2E5A44;");

        String tierKey = switch (quizService.getFeedbackTier(percentage)) {
            case BAD -> "summary.tier.bad";
            case REGULAR -> "summary.tier.regular";
            case GOOD -> "summary.tier.good";
            case PERFECT -> "summary.tier.perfect";
        };
        Label feedbackMsg = new Label(I18nManager.get(tierKey));
        feedbackMsg.getStyleClass().add("tip-box");
        feedbackMsg.setWrapText(true);
        feedbackMsg.setMaxWidth(Double.MAX_VALUE);

        // Missed questions review
        Label failedHeader = new Label(I18nManager.get("summary.failed.header"));
        failedHeader.getStyleClass().add("section-label");

        VBox missedList = new VBox(10);
        List<FailedQuestionAttempt> failed = quizService.getFailedAttempts();

        if (failed.isEmpty()) {
            Label perfectLabel = new Label(I18nManager.get("summary.failed.none"));
            perfectLabel.setStyle("-fx-text-fill: #2E7D52; -fx-font-weight: bold;");
            missedList.getChildren().add(perfectLabel);
        } else {
            for (FailedQuestionAttempt attempt : failed) {
                VBox itemBox = new VBox(4);
                itemBox.setStyle("-fx-background-color: #FAF9F5; -fx-padding: 10; -fx-background-radius: 8; -fx-border-color: #E2DDD2; -fx-border-radius: 8;");

                Label qText = new Label("• " + attempt.getQuestion().getStatement());
                qText.setStyle("-fx-font-weight: bold;");
                qText.setWrapText(true);

                Label userAns = new Label(I18nManager.format("summary.failed.your_answer", attempt.getUserAnswerText()));
                userAns.setStyle("-fx-text-fill: #C0392B;");
                userAns.setWrapText(true);

                Label rightAns = new Label(I18nManager.format("summary.failed.correct_answer", attempt.getCorrectAnswerText()));
                rightAns.setStyle("-fx-text-fill: #2E7D52; -fx-font-weight: bold;");
                rightAns.setWrapText(true);

                itemBox.getChildren().addAll(qText, userAns, rightAns);
                missedList.getChildren().add(itemBox);
            }
        }

        ScrollPane scrollPane = new ScrollPane(missedList);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(220);
        scrollPane.setStyle("-fx-background-color: transparent;");

        // Action buttons
        Button playAgainBtn = new Button(I18nManager.get("summary.play_again"));
        playAgainBtn.getStyleClass().add("btn-primary");
        playAgainBtn.setOnAction(e -> app.showWelcomeView());

        Button historyBtn = new Button(I18nManager.get("summary.history"));
        historyBtn.getStyleClass().add("btn-secondary");
        historyBtn.setOnAction(e -> app.showHistoryView());

        HBox buttons = new HBox(12, playAgainBtn, historyBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(
                title, playerInfo, statsLabel, feedbackMsg,
                new Separator(), failedHeader, scrollPane, buttons
        );

        VBox centerWrapper = new VBox(card);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);
    }

    public Parent getView() {
        return root;
    }
}