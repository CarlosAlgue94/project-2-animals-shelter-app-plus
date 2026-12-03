package org.nouscolls.view;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.StrokeLineCap;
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
        root.setPadding(new Insets(20, 40, 18, 40));

        DoubleBinding cardWidthBinding = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getWidth() - 120, 480), 740),
                root.widthProperty()
        );

        // Limita la altura máxima de la tarjeta para que sus 4 esquinas redondeadas
        // siempre sean visibles entre la cabecera y el pie de página
        DoubleBinding maxCardHeightBinding = Bindings.createDoubleBinding(
                () -> Math.max(root.getHeight() - 165, 380),
                root.heightProperty()
        );

        root.widthProperty().addListener((obs, oldV, newV) -> {
            boolean isCompact = newV.doubleValue() < 900 || root.getHeight() < 650;
            if (isCompact) {
                if (!root.getStyleClass().contains("compact")) root.getStyleClass().add("compact");
            } else {
                root.getStyleClass().remove("compact");
            }
        });

        // --- TOP BRAND HEADER ---
        root.setTop(buildTopBrandBar());

        // --- OUTER SUMMARY CARD (mantiene borde redondeado y sombra intactos) ---
        VBox summaryCard = new VBox();
        summaryCard.getStyleClass().add("summary-card");
        summaryCard.prefWidthProperty().bind(cardWidthBinding);
        summaryCard.maxWidthProperty().bind(cardWidthBinding);
        summaryCard.maxHeightProperty().bind(maxCardHeightBinding);
        summaryCard.setAlignment(Pos.CENTER);

        // --- INNER SCROLLABLE CONTENT ---
        VBox cardContent = new VBox(16);
        cardContent.setAlignment(Pos.CENTER);
        cardContent.setPadding(new Insets(2, 8, 2, 2));

        Label kickerLabel = new Label(I18nManager.get("summary.kicker"));
        kickerLabel.getStyleClass().add("summary-kicker");

        double percentage = quizService.calculateScorePercentage();
        int roundedPct = (int) Math.round(percentage);

        String tierKey = switch (quizService.getFeedbackTier(percentage)) {
            case BAD -> "summary.tier.bad";
            case REGULAR -> "summary.tier.regular";
            case GOOD -> "summary.tier.good";
            case PERFECT -> "summary.tier.perfect";
        };

        Label tierTitle = new Label(I18nManager.get(tierKey));
        tierTitle.getStyleClass().add("summary-tier-title");
        tierTitle.setWrapText(true);
        tierTitle.setMinHeight(Region.USE_PREF_SIZE);

        Label playerInfo = new Label(I18nManager.format(
                "summary.player",
                quizService.getCurrentUsername(),
                I18nManager.getCategoryName(quizService.getCurrentCategory())
        ));
        playerInfo.getStyleClass().add("summary-player-sub");
        playerInfo.setWrapText(true);
        playerInfo.setMinHeight(Region.USE_PREF_SIZE);

        VBox headerTexts = new VBox(6, kickerLabel, tierTitle, playerInfo);
        headerTexts.setAlignment(Pos.CENTER);

        // --- CIRCULAR SCORE RING ---
        StackPane scoreRing = buildScoreRing(percentage, roundedPct);
        VBox.setMargin(scoreRing, new Insets(4, 0, 4, 0));

        // --- CORRECT / INCORRECT PILLS ---
        Label correctPill = new Label("✓   " + I18nManager.format("summary.pill.corrects", quizService.getCorrectCount()));
        correctPill.getStyleClass().add("summary-pill-correct");

        Label incorrectPill = new Label("✕   " + I18nManager.format("summary.pill.incorrects", quizService.getIncorrectCount()));
        incorrectPill.getStyleClass().add("summary-pill-incorrect");

        HBox pillsRow = new HBox(14, correctPill, incorrectPill);
        pillsRow.setAlignment(Pos.CENTER);

        // --- ACTION BUTTONS ---
        Button playAgainBtn = new Button(I18nManager.get("summary.play_again") + "    →");
        playAgainBtn.getStyleClass().add("summary-primary-btn");
        playAgainBtn.setOnAction(e -> app.showWelcomeView());

        Button historyBtn = new Button(I18nManager.get("summary.history"));
        historyBtn.getStyleClass().add("summary-secondary-btn");
        historyBtn.setOnAction(e -> app.showHistoryView());

        HBox buttonsRow = new HBox(14, playAgainBtn, historyBtn);
        buttonsRow.setAlignment(Pos.CENTER);
        VBox.setMargin(buttonsRow, new Insets(4, 0, 0, 0));

        cardContent.getChildren().addAll(headerTexts, scoreRing, pillsRow, buttonsRow);

        // --- MISSED QUESTIONS REVIEW ---
        List<FailedQuestionAttempt> failed = quizService.getFailedAttempts();
        if (!failed.isEmpty()) {
            Separator sep = new Separator();
            VBox.setMargin(sep, new Insets(4, 0, 0, 0));

            Label failedHeader = new Label(I18nManager.get("summary.failed.header"));
            failedHeader.getStyleClass().add("section-label");
            failedHeader.setStyle("-fx-text-fill: #F7F4EF; -fx-font-weight: bold; -fx-font-size: 13.5px;");
            failedHeader.setMaxWidth(Double.MAX_VALUE);

            VBox missedList = new VBox(8);
            for (FailedQuestionAttempt attempt : failed) {
                VBox itemBox = new VBox(4);
                itemBox.getStyleClass().add("summary-missed-item");

                Label qText = new Label("• " + attempt.getQuestion().getStatement());
                qText.setStyle("-fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #25211E;");
                qText.setWrapText(true);
                qText.setMinHeight(Region.USE_PREF_SIZE);

                Label userAns = new Label(I18nManager.format("summary.failed.your_answer", attempt.getUserAnswerText()));
                userAns.setStyle("-fx-text-fill: #B03A2E; -fx-font-weight: bold; -fx-font-size: 12.5px;");
                userAns.setWrapText(true);
                userAns.setMinHeight(Region.USE_PREF_SIZE);

                Label rightAns = new Label(I18nManager.format("summary.failed.correct_answer", attempt.getCorrectAnswerText()));
                rightAns.setStyle("-fx-text-fill: #1B5E20; -fx-font-weight: bold; -fx-font-size: 12.5px;");
                rightAns.setWrapText(true);
                rightAns.setMinHeight(Region.USE_PREF_SIZE);

                itemBox.getChildren().addAll(qText, userAns, rightAns);
                missedList.getChildren().add(itemBox);
            }

            cardContent.getChildren().addAll(sep, failedHeader, missedList);
        }

        Label kindNote = new Label(I18nManager.get("summary.kind.note"));
        kindNote.setStyle("-fx-font-size: 11.5px; -fx-text-fill: #F7F4EF;");
        cardContent.getChildren().add(kindNote);

        // ScrollPane interno dentro del padding de .summary-card
        ScrollPane innerScroll = new ScrollPane(cardContent);
        innerScroll.setFitToWidth(true);
        innerScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        innerScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        innerScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-padding: 0;");
        VBox.setVgrow(innerScroll, Priority.ALWAYS);

        summaryCard.getChildren().add(innerScroll);

        VBox centerWrapper = new VBox(summaryCard);
        centerWrapper.setAlignment(Pos.CENTER);
        centerWrapper.setPadding(new Insets(4, 0, 8, 0));

        root.setCenter(centerWrapper);

        // --- SUBTLE FOOTER ---
        root.setBottom(buildFooterBar());
    }

    private StackPane buildScoreRing(double percentage, int roundedPct) {
        double radius = 70;
        double strokeWidth = 6.5;
        double boxSize = (radius + strokeWidth) * 2 + 4;

        Pane ringCanvas = new Pane();
        ringCanvas.setPrefSize(boxSize, boxSize);
        ringCanvas.setMinSize(boxSize, boxSize);
        ringCanvas.setMaxSize(boxSize, boxSize);

        double center = boxSize / 2.0;

        // Background track circle filled with Sorra (#F7F4EF) for crisp contrast on Sage Green
        Circle trackCircle = new Circle(center, center, radius);
        trackCircle.setFill(Color.web("#F7F4EF"));
        trackCircle.setStroke(Color.web("#D8CFC2"));
        trackCircle.setStrokeWidth(strokeWidth);

        // Foreground progress arc in Peach Orange (#F4A261)
        Arc progressArc = new Arc(center, center, radius, radius, 90, -(percentage / 100.0) * 360.0);
        progressArc.setType(ArcType.OPEN);
        progressArc.setFill(Color.TRANSPARENT);
        progressArc.setStroke(Color.web("#F4A261"));
        progressArc.setStrokeWidth(strokeWidth);
        progressArc.setStrokeLineCap(StrokeLineCap.ROUND);

        ringCanvas.getChildren().addAll(trackCircle, progressArc);

        Label pctLabel = new Label(roundedPct + "%");
        pctLabel.getStyleClass().add("summary-score-pct");

        Label scoreCaption = new Label(I18nManager.get("summary.score.caption"));
        scoreCaption.getStyleClass().add("summary-score-caption");

        VBox centerText = new VBox(0, pctLabel, scoreCaption);
        centerText.setAlignment(Pos.CENTER);

        StackPane ringContainer = new StackPane(ringCanvas, centerText);
        ringContainer.setPrefSize(boxSize, boxSize);
        ringContainer.setMinSize(boxSize, boxSize);
        ringContainer.setMaxSize(boxSize, boxSize);
        return ringContainer;
    }

    private HBox buildTopBrandBar() {
        Label pawIcon = new Label("🐾");
        pawIcon.setStyle("-fx-font-size: 20px; -fx-text-fill: #8A9A86;");

        Label brandTitle = new Label("Nous Colls");
        brandTitle.setStyle("-fx-font-family: 'Patrick Hand', 'Lato', sans-serif; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #25211E;");

        Label brandSub = new Label(I18nManager.get("brand.shelter"));
        brandSub.setStyle("-fx-font-size: 8.5px; -fx-font-weight: bold; -fx-text-fill: #25211E;");

        VBox brandTexts = new VBox(0, brandTitle, brandSub);
        HBox brandBox = new HBox(8, pawIcon, brandTexts);
        brandBox.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label mottoLabel = new Label(I18nManager.get("brand.motto"));
        mottoLabel.setStyle("-fx-font-family: 'Patrick Hand', 'Lato', sans-serif; -fx-font-size: 14px; -fx-text-fill: #25211E;");

        LanguageBar languageBar = new LanguageBar(() -> {
            quizService.switchSessionLanguage(I18nManager.getCurrentLanguageCode());
            app.showSummaryView();
        });

        HBox rightHeader = new HBox(18, mottoLabel, languageBar);
        rightHeader.setAlignment(Pos.CENTER_RIGHT);

        HBox header = new HBox(brandBox, spacer, rightHeader);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(0, 0, 14, 0));
        return header;
    }

    private HBox buildFooterBar() {
        Label leftFooter = new Label(I18nManager.get("brand.footer.left"));
        leftFooter.setStyle("-fx-font-size: 11px; -fx-text-fill: #25211E;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label rightFooter = new Label(I18nManager.get("brand.footer.right"));
        rightFooter.setStyle("-fx-font-size: 11px; -fx-text-fill: #25211E;");

        HBox footer = new HBox(leftFooter, spacer, rightFooter);
        footer.setPadding(new Insets(12, 0, 0, 0));
        return footer;
    }

    public Parent getView() {
        return root;
    }
}