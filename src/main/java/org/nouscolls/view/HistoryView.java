package org.nouscolls.view;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.nouscolls.MainApp;
import org.nouscolls.model.GameRecord;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

public class HistoryView {
    private final MainApp app;
    private final QuizService quizService;
    private final BorderPane root;

    public HistoryView(MainApp app, QuizService quizService) {
        this.app = app;
        this.quizService = quizService;
        this.root = new BorderPane();
        buildUI();
    }

    @SuppressWarnings("unchecked")
    private void buildUI() {
        root.setPadding(new Insets(24));

        VBox card = new VBox(16);
        card.getStyleClass().add("card");
        card.setMaxWidth(720);

        Label title = new Label(I18nManager.get("history.title"));
        title.getStyleClass().add("title-label");

        TableView<GameRecord> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(340);

        TableColumn<GameRecord, String> playerCol = new TableColumn<>(I18nManager.get("history.col.player"));
        playerCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUsername()));

        TableColumn<GameRecord, String> catCol = new TableColumn<>(I18nManager.get("history.col.category"));
        catCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategory()));

        TableColumn<GameRecord, Number> correctCol = new TableColumn<>(I18nManager.get("history.col.correct"));
        correctCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCorrectCount()));

        TableColumn<GameRecord, Number> incorrectCol = new TableColumn<>(I18nManager.get("history.col.incorrect"));
        incorrectCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIncorrectCount()));

        TableColumn<GameRecord, String> scoreCol = new TableColumn<>(I18nManager.get("history.col.score"));
        scoreCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getScorePercentage() + "%"));

        TableColumn<GameRecord, String> dateCol = new TableColumn<>(I18nManager.get("history.col.date"));
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPlayedAt()));

        table.getColumns().addAll(playerCol, catCol, correctCol, incorrectCol, scoreCol, dateCol);
        table.setItems(FXCollections.observableArrayList(quizService.getAllStatistics()));

        Button backBtn = new Button(I18nManager.get("history.back"));
        backBtn.getStyleClass().add("btn-primary");
        backBtn.setOnAction(e -> app.showWelcomeView());

        HBox bottom = new HBox(backBtn);
        bottom.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(title, table, bottom);

        VBox centerWrapper = new VBox(card);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);
    }

    public Parent getView() {
        return root;
    }
}