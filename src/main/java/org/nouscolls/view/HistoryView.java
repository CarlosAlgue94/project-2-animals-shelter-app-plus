package org.nouscolls.view;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;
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

        // Top language switcher
        root.setTop(new LanguageBar(app::showHistoryView));

        VBox card = new VBox(16);
        card.getStyleClass().add("card");
        card.setMaxWidth(760);

        Label title = new Label(I18nManager.get("history.title"));
        title.getStyleClass().add("title-label");

        // Filter bar: player search + category selector
        TextField searchField = new TextField();
        searchField.setPromptText(I18nManager.get("history.filter.search"));
        HBox.setHgrow(searchField, Priority.ALWAYS);

        ComboBox<String> categoryFilter = new ComboBox<>();
        categoryFilter.getItems().addAll(
                "ALL", "DOGS", "CATS", "BIRDS", "SMALL_MAMMALS", "REPTILES_AMPHIBIANS"
        );
        categoryFilter.setValue("ALL");
        categoryFilter.setConverter(new StringConverter<>() {
            @Override
            public String toString(String code) {
                if (code == null || "ALL".equals(code)) {
                    return I18nManager.get("history.filter.all");
                }
                return I18nManager.getCategoryName(code);
            }

            @Override
            public String fromString(String string) {
                return "ALL";
            }
        });

        HBox filterBar = new HBox(12, searchField, categoryFilter);
        filterBar.setAlignment(Pos.CENTER_LEFT);

        // Table setup
        TableView<GameRecord> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(330);
        table.setPlaceholder(new Label(I18nManager.get("history.empty")));

        TableColumn<GameRecord, String> playerCol = new TableColumn<>(I18nManager.get("history.col.player"));
        playerCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUsername()));

        TableColumn<GameRecord, String> catCol = new TableColumn<>(I18nManager.get("history.col.category"));
        catCol.setCellValueFactory(c -> new SimpleStringProperty(
                I18nManager.getCategoryName(c.getValue().getCategory())
        ));

        TableColumn<GameRecord, Number> correctCol = new TableColumn<>(I18nManager.get("history.col.correct"));
        correctCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCorrectCount()));

        TableColumn<GameRecord, Number> incorrectCol = new TableColumn<>(I18nManager.get("history.col.incorrect"));
        incorrectCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIncorrectCount()));

        TableColumn<GameRecord, String> scoreCol = new TableColumn<>(I18nManager.get("history.col.score"));
        scoreCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getScorePercentage() + "%"));

        TableColumn<GameRecord, String> dateCol = new TableColumn<>(I18nManager.get("history.col.date"));
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPlayedAt()));

        table.getColumns().addAll(playerCol, catCol, correctCol, incorrectCol, scoreCol, dateCol);

        ObservableList<GameRecord> masterData = FXCollections.observableArrayList(quizService.getAllStatistics());
        FilteredList<GameRecord> filteredData = new FilteredList<>(masterData, p -> true);

        Runnable updatePredicate = () -> {
            String query = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
            String selectedCat = categoryFilter.getValue();

            filteredData.setPredicate(record -> {
                boolean matchesPlayer = query.isEmpty() ||
                        (record.getUsername() != null && record.getUsername().toLowerCase().contains(query));
                boolean matchesCategory = selectedCat == null || "ALL".equals(selectedCat) ||
                        selectedCat.equalsIgnoreCase(record.getCategory());
                return matchesPlayer && matchesCategory;
            });
        };

        searchField.textProperty().addListener((obs, oldVal, newVal) -> updatePredicate.run());
        categoryFilter.valueProperty().addListener((obs, oldVal, newVal) -> updatePredicate.run());

        SortedList<GameRecord> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(sortedData);

        Button backBtn = new Button(I18nManager.get("history.back"));
        backBtn.getStyleClass().add("btn-primary");
        backBtn.setOnAction(e -> app.showWelcomeView());

        HBox bottom = new HBox(backBtn);
        bottom.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(title, filterBar, table, bottom);

        VBox centerWrapper = new VBox(card);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);
    }

    public Parent getView() {
        return root;
    }
}