package org.nouscolls.view;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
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
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.TextAlignment;
import javafx.util.StringConverter;
import org.nouscolls.MainApp;
import org.nouscolls.model.GameRecord;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

import java.util.List;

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
        root.setPadding(new Insets(20, 40, 18, 40));

        DoubleBinding contentWidthBinding = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getWidth() - 120, 620), 940),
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

        // --- TOP BRAND HEADER ---
        root.setTop(buildTopBrandBar());

        // --- HERO TITLE SECTION ---
        Label kickerLabel = new Label(I18nManager.get("history.kicker"));
        kickerLabel.getStyleClass().add("history-kicker");

        Label titleLabel = new Label(I18nManager.get("history.title"));
        titleLabel.getStyleClass().add("history-main-title");

        Label subtitleLabel = new Label(I18nManager.get("history.subtitle"));
        subtitleLabel.getStyleClass().add("history-subtitle");

        VBox heroHeader = new VBox(4, kickerLabel, titleLabel, subtitleLabel);
        heroHeader.setAlignment(Pos.CENTER);

        // --- FILTER BAR (Player Search + Category Filter) ---
        TextField searchField = new TextField();
        searchField.setPromptText("🔍  " + I18nManager.get("history.filter.search"));
        HBox.setHgrow(searchField, Priority.ALWAYS);

        ComboBox<String> categoryFilter = new ComboBox<>();
        categoryFilter.getStyleClass().add("history-filter-combo");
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
        filterBar.setAlignment(Pos.CENTER);

        // --- RECORDS TABLE ---
        List<GameRecord> allRecords = quizService.getAllStatistics();
        GameRecord justPlayedRecord = quizService.getLastSavedRecord();

        TableView<GameRecord> table = new TableView<>();
        table.getStyleClass().add("history-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setPrefHeight(330);
        table.setMinHeight(240);
        table.setPlaceholder(new Label(I18nManager.get("history.empty")));

        // Clip inner table rows cleanly so they never overlap the outer rounded border
        Rectangle tableClip = new Rectangle();
        tableClip.setArcWidth(29);
        tableClip.setArcHeight(29);
        tableClip.widthProperty().bind(table.widthProperty());
        tableClip.heightProperty().bind(table.heightProperty());
        table.setClip(tableClip);

        StackPane tableWrapper = new StackPane(table);
        tableWrapper.getStyleClass().add("history-table-wrapper");

        // 1. Player Column with Initial Avatar + "JUST PLAYED" badge on latest session entry
        TableColumn<GameRecord, String> playerCol = new TableColumn<>(I18nManager.get("history.col.player"));
        playerCol.setMinWidth(265);
        playerCol.setPrefWidth(285);
        playerCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getUsername()));
        playerCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String name, boolean empty) {
                super.updateItem(name, empty);
                if (empty || name == null) {
                    setGraphic(null);
                    setText(null);
                    return;
                }
                String initial = name.isBlank() ? "?" : name.trim().substring(0, 1).toUpperCase();
                Label avatar = new Label(initial);
                avatar.getStyleClass().add("history-avatar");

                Label nameLbl = new Label(name);
                nameLbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #25211E; -fx-font-size: 13.5px;");
                nameLbl.setMinWidth(Region.USE_PREF_SIZE);

                HBox box = new HBox(10, avatar, nameLbl);
                box.setAlignment(Pos.CENTER_LEFT);

                GameRecord rowRecord = getTableRow() != null ? getTableRow().getItem() : null;
                boolean isJustPlayed = rowRecord != null && justPlayedRecord != null &&
                        rowRecord.getUsername().equals(justPlayedRecord.getUsername()) &&
                        rowRecord.getCategory().equals(justPlayedRecord.getCategory()) &&
                        rowRecord.getPlayedAt().equals(justPlayedRecord.getPlayedAt());
                if (isJustPlayed) {
                    Label recentBadge = new Label(I18nManager.get("history.badge.recent"));
                    recentBadge.getStyleClass().add("history-recent-badge");
                    recentBadge.setMinWidth(Region.USE_PREF_SIZE);
                    HBox.setMargin(recentBadge, new Insets(0, 0, 0, 12));
                    box.getChildren().add(recentBadge);
                }

                setGraphic(box);
                setText(null);
            }
        });

        // 2. Category Column
        TableColumn<GameRecord, String> catCol = new TableColumn<>(I18nManager.get("history.col.category"));
        catCol.setMinWidth(155);
        catCol.setCellValueFactory(c -> new SimpleStringProperty(
                I18nManager.getCategoryName(c.getValue().getCategory())
        ));

        // 3. Corrects Column (Centered)
        TableColumn<GameRecord, Number> correctCol = new TableColumn<>(I18nManager.get("history.col.correct"));
        correctCol.setMinWidth(80);
        correctCol.setStyle("-fx-alignment: CENTER;");
        correctCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCorrectCount()));

        // 4. Incorrects Column (Centered)
        TableColumn<GameRecord, Number> incorrectCol = new TableColumn<>(I18nManager.get("history.col.incorrect"));
        incorrectCol.setMinWidth(80);
        incorrectCol.setStyle("-fx-alignment: CENTER;");
        incorrectCol.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getIncorrectCount()));

        // 5. % Score Column with Rounded Pill
        TableColumn<GameRecord, String> scoreCol = new TableColumn<>(I18nManager.get("history.col.score"));
        scoreCol.setMinWidth(95);
        scoreCol.setStyle("-fx-alignment: CENTER;");
        scoreCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getScorePercentage() + "%"));
        scoreCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String scoreText, boolean empty) {
                super.updateItem(scoreText, empty);
                if (empty || scoreText == null) {
                    setGraphic(null);
                    setText(null);
                    return;
                }
                Label pill = new Label(scoreText);
                pill.getStyleClass().add("history-score-pill");
                pill.setMinWidth(Region.USE_PREF_SIZE);
                HBox wrapper = new HBox(pill);
                wrapper.setAlignment(Pos.CENTER);
                setGraphic(wrapper);
                setText(null);
            }
        });

        // 6. Date Column
        TableColumn<GameRecord, String> dateCol = new TableColumn<>(I18nManager.get("history.col.date"));
        dateCol.setMinWidth(140);
        dateCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPlayedAt()));

        table.getColumns().addAll(playerCol, catCol, correctCol, incorrectCol, scoreCol, dateCol);

        ObservableList<GameRecord> masterData = FXCollections.observableArrayList(allRecords);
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

        Label tableSubNote = new Label(I18nManager.get("history.footer.note"));
        tableSubNote.setStyle("-fx-font-size: 11px; -fx-text-fill: #25211E;");

        VBox tableBlock = new VBox(8, filterBar, tableWrapper, tableSubNote);
        tableBlock.setAlignment(Pos.CENTER);

        // --- WARM CLOSING SECTION + CTA ---
        Label closingTitle = new Label(I18nManager.get("history.closing.title"));
        closingTitle.getStyleClass().add("history-closing-title");

        Label closingSub = new Label(I18nManager.get("history.closing.sub"));
        closingSub.getStyleClass().add("history-closing-sub");
        closingSub.setWrapText(true);
        closingSub.setTextAlignment(TextAlignment.CENTER);
        closingSub.setMinHeight(Region.USE_PREF_SIZE);

        Button backBtn = new Button(I18nManager.get("history.back") + "    →");
        backBtn.getStyleClass().add("summary-primary-btn");
        backBtn.setOnAction(e -> app.showWelcomeView());

        VBox closingBlock = new VBox(8, closingTitle, closingSub, backBtn);
        closingBlock.setAlignment(Pos.CENTER);
        VBox.setMargin(backBtn, new Insets(8, 0, 0, 0));

        VBox centralColumn = new VBox(18, heroHeader, tableBlock, closingBlock);
        centralColumn.prefWidthProperty().bind(contentWidthBinding);
        centralColumn.maxWidthProperty().bind(contentWidthBinding);
        centralColumn.setMaxHeight(Region.USE_PREF_SIZE);
        centralColumn.setAlignment(Pos.CENTER);

        VBox centerWrapper = new VBox(centralColumn);
        centerWrapper.setAlignment(Pos.CENTER);
        centerWrapper.setPadding(new Insets(4, 0, 8, 0));

        ScrollPane outerScroll = new ScrollPane(centerWrapper);
        outerScroll.setFitToWidth(true);
        outerScroll.setFitToHeight(true);
        outerScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        outerScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        outerScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-padding: 0;");

        root.setCenter(outerScroll);

        // --- SUBTLE FOOTER ---
        root.setBottom(buildFooterBar());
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

        LanguageBar languageBar = new LanguageBar(app::showHistoryView);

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