package org.nouscolls.view;

import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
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
        root.setPadding(new Insets(20, 40, 18, 40));

        // Responsive column width matching Figma proportions
        DoubleBinding contentWidthBinding = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getWidth() - 120, 480), 760),
                root.widthProperty()
        );

        root.widthProperty().addListener((obs, oldV, newV) -> {
            boolean isCompact = newV.doubleValue() < 900 || root.getHeight() < 650;
            if (isCompact) {
                if (!root.getStyleClass().contains("compact")) root.getStyleClass().add("compact");
            } else {
                root.getStyleClass().remove("compact");
            }
        });

        // --- TOP BRAND HEADER (Nous Colls + Slogan + LanguageBar) ---
        root.setTop(buildTopBrandBar());

        Question q = quizService.getCurrentQuestion();
        int currentNum = quizService.getCurrentQuestionNumber();
        int total = quizService.getTotalQuestions();

        // --- PROGRESS BAR + COUNTER ROW ---
        double progressValue = selectedOptionInCurrent != null
                ? (double) currentNum / total
                : (double) (currentNum - 1) / total;

        ProgressBar progressBar = new ProgressBar(progressValue);
        progressBar.getStyleClass().add("quiz-progress");
        progressBar.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(progressBar, Priority.ALWAYS);

        Label counterLabel = new Label(I18nManager.format("quiz.question.counter", currentNum, total));
        counterLabel.setStyle("-fx-font-size: 12.5px; -fx-text-fill: #6E5D4F; -fx-font-weight: bold;");

        Label scoreBadge = new Label(I18nManager.format("quiz.score.live", quizService.getCorrectCount()));
        scoreBadge.setStyle(
                "-fx-background-color: #EFEAE1; -fx-border-color: #C9BFB2; -fx-border-radius: 999px; " +
                        "-fx-background-radius: 999px; -fx-padding: 3px 10px; -fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #25211E;"
        );

        HBox progressRow = new HBox(14, progressBar, counterLabel, scoreBadge);
        progressRow.setAlignment(Pos.CENTER);

        // --- SAGE GREEN QUESTION CARD ---
        VBox questionCard = new VBox(12);
        questionCard.getStyleClass().add("quiz-question-card");
        questionCard.setAlignment(Pos.CENTER);

        String categoryName = I18nManager.getCategoryName(quizService.getCurrentCategory()).toUpperCase();
        Label kickerLabel = new Label(categoryName + "  •  A LITTLE THING WORTH KNOWING");
        kickerLabel.getStyleClass().add("quiz-category-kicker");

        Label statementLabel = new Label(q.getStatement());
        statementLabel.getStyleClass().add("quiz-statement-label");
        statementLabel.setWrapText(true);
        statementLabel.setMinHeight(Region.USE_PREF_SIZE);

        questionCard.getChildren().addAll(kickerLabel, statementLabel);

        // --- PILL-SHAPED OPTION BUTTONS (A, B, C) ---
        VBox optionsBox = new VBox(12);
        List<Button> optionButtons = new ArrayList<>();
        char[] prefixes = {'A', 'B', 'C'};

        Label feedbackLabel = new Label();
        feedbackLabel.setWrapText(true);
        feedbackLabel.setMaxWidth(Double.MAX_VALUE);
        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false);

        Label tipLabel = new Label("💡 " + q.getEducationalTip());
        tipLabel.getStyleClass().add("quiz-tip-card");
        tipLabel.setWrapText(true);
        tipLabel.setMaxWidth(Double.MAX_VALUE);
        tipLabel.setVisible(false);
        tipLabel.setManaged(false);

        boolean isLast = (currentNum == total);
        Button nextBtn = new Button(I18nManager.get(isLast ? "quiz.finish" : "quiz.next") + "   →");
        nextBtn.getStyleClass().add("quiz-next-btn");
        nextBtn.setDisable(true);

        for (int i = 0; i < q.getOptions().size(); i++) {
            final int chosenIndex = i;
            Button optBtn = createPillOptionButton(String.valueOf(prefixes[i]), q.getOptions().get(i), contentWidthBinding);

            optBtn.setOnAction(e -> {
                if (selectedOptionInCurrent != null) return;
                selectedOptionInCurrent = chosenIndex;

                boolean isCorrect = quizService.submitAnswer(chosenIndex);
                progressBar.setProgress((double) currentNum / total);
                applyAnsweredVisualState(q, chosenIndex, isCorrect, optionButtons, feedbackLabel, tipLabel, nextBtn);
                scoreBadge.setText(I18nManager.format("quiz.score.live", quizService.getCorrectCount()));
                root.requestFocus();
            });

            optionButtons.add(optBtn);
            optionsBox.getChildren().add(optBtn);
        }

        // Restore state if user switched language mid-question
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

        // Keyboard shortcuts: A/B/C to answer, Enter/Space to continue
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

        // --- BOTTOM ACTION BAR (Centered Next CTA + Subtle Quit Button) ---
        Button quitBtn = new Button(I18nManager.get("quiz.quit"));
        quitBtn.setStyle(
                "-fx-background-color: transparent; -fx-text-fill: #6E5D4F; -fx-font-size: 13px; " +
                        "-fx-font-weight: bold; -fx-cursor: hand; -fx-underline: true;"
        );
        quitBtn.setOnAction(e -> confirmQuit());

        StackPane bottomActionPane = new StackPane();
        bottomActionPane.setPadding(new Insets(8, 0, 0, 0));
        StackPane.setAlignment(nextBtn, Pos.CENTER);
        StackPane.setAlignment(quitBtn, Pos.CENTER_LEFT);
        bottomActionPane.getChildren().addAll(quitBtn, nextBtn);

        VBox centralColumn = new VBox(20, progressRow, questionCard, optionsBox, feedbackLabel, tipLabel, bottomActionPane);
        centralColumn.prefWidthProperty().bind(contentWidthBinding);
        centralColumn.maxWidthProperty().bind(contentWidthBinding);
        centralColumn.setMaxHeight(Region.USE_PREF_SIZE);
        centralColumn.setAlignment(Pos.CENTER);

        ScrollPane centerScroll = new ScrollPane(centralColumn);
        centerScroll.setFitToWidth(true);
        centerScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        centerScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        centerScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-padding: 0;");

        VBox centerWrapper = new VBox(centralColumn);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);

        // --- SUBTLE FOOTER ---
        root.setBottom(buildFooterBar());

        Platform.runLater(root::requestFocus);
    }

    private HBox buildTopBrandBar() {
        Label pawIcon = new Label("🐾");
        pawIcon.setStyle("-fx-font-size: 20px; -fx-text-fill: #8A9A86;");

        Label brandTitle = new Label("Nous Colls");
        brandTitle.setStyle("-fx-font-family: 'Patrick Hand', 'Lato', sans-serif; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #6E5D4F;");

        Label brandSub = new Label("PROTECTORA D'ANIMALS");
        brandSub.setStyle("-fx-font-size: 8.5px; -fx-font-weight: bold; -fx-text-fill: #8C827A;");

        VBox brandTexts = new VBox(0, brandTitle, brandSub);
        HBox brandBox = new HBox(8, pawIcon, brandTexts);
        brandBox.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label mottoLabel = new Label("A little learning. A lot of love.");
        mottoLabel.setStyle("-fx-font-family: 'Patrick Hand', 'Lato', sans-serif; -fx-font-size: 14px; -fx-text-fill: #8C827A;");

        LanguageBar languageBar = new LanguageBar(() -> {
            quizService.switchSessionLanguage(I18nManager.getCurrentLanguageCode());
            renderCurrentQuestion();
        });

        HBox rightHeader = new HBox(18, mottoLabel, languageBar);
        rightHeader.setAlignment(Pos.CENTER_RIGHT);

        HBox header = new HBox(brandBox, spacer, rightHeader);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(0, 0, 14, 0));
        return header;
    }

    private HBox buildFooterBar() {
        Label leftFooter = new Label("Protectora d'Animals Nous Colls");
        leftFooter.setStyle("-fx-font-size: 11px; -fx-text-fill: #9C9288;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label rightFooter = new Label("Learning to care, one question at a time.");
        rightFooter.setStyle("-fx-font-size: 11px; -fx-text-fill: #9C9288;");

        HBox footer = new HBox(leftFooter, spacer, rightFooter);
        footer.setPadding(new Insets(12, 0, 0, 0));
        return footer;
    }

    private Button createPillOptionButton(String letter, String optionText, DoubleBinding containerWidthBinding) {
        Label badge = new Label(letter);
        badge.getStyleClass().add("quiz-option-badge");

        Label text = new Label(optionText);
        text.getStyleClass().add("quiz-option-text");
        text.setWrapText(true);
        text.setTextOverrun(OverrunStyle.CLIP);
        text.setMinHeight(Region.USE_PREF_SIZE);
        text.maxWidthProperty().bind(containerWidthBinding.subtract(95));
        text.prefWidthProperty().bind(containerWidthBinding.subtract(95));

        HBox content = new HBox(16, badge, text);
        content.setAlignment(Pos.CENTER_LEFT);
        content.prefWidthProperty().bind(containerWidthBinding.subtract(36));
        content.maxWidthProperty().bind(containerWidthBinding.subtract(36));

        Button btn = new Button();
        btn.getStyleClass().add("quiz-option-pill");
        btn.setGraphic(content);
        btn.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setMinHeight(56);
        btn.setPrefHeight(Region.USE_PREF_SIZE);
        btn.setMaxHeight(Region.USE_PREF_SIZE);
        return btn;
    }

    private void applyAnsweredVisualState(Question q, int chosenIndex, boolean isCorrect,
                                          List<Button> optionButtons, Label feedbackLabel,
                                          Label tipLabel, Button nextBtn) {
        for (Button b : optionButtons) {
            b.setDisable(true);
        }
        optionButtons.get(q.getCorrectIndex()).getStyleClass().add("quiz-option-correct");

        if (isCorrect) {
            feedbackLabel.setText(I18nManager.get("quiz.feedback.correct"));
            feedbackLabel.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #1B5E20; " +
                    "-fx-background-color: #DCE8D9; -fx-border-color: #5A7D56; -fx-border-radius: 12px; -fx-background-radius: 12px; -fx-padding: 10px 14px;");
        } else {
            optionButtons.get(chosenIndex).getStyleClass().add("quiz-option-wrong");
            feedbackLabel.setText(I18nManager.format("quiz.feedback.incorrect", q.getCorrectAnswerText()));
            feedbackLabel.setStyle("-fx-font-size: 13.5px; -fx-font-weight: bold; -fx-text-fill: #922B21; " +
                    "-fx-background-color: #FBE9E9; -fx-border-color: #D96B6B; -fx-border-radius: 12px; -fx-background-radius: 12px; -fx-padding: 10px 14px;");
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