package org.nouscolls.view;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.converter.IntegerStringConverter;
import org.nouscolls.MainApp;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

public class WelcomeView {
    private final MainApp app;
    private final QuizService quizService;
    private final BorderPane root;

    public WelcomeView(MainApp app, QuizService quizService) {
        this.app = app;
        this.quizService = quizService;
        this.root = new BorderPane();
        buildUI();
    }

    private void buildUI() {
        root.setPadding(new Insets(24));

        // Top bar: Language selector (EN | CA | ES)
        HBox langBar = new HBox(8);
        langBar.setAlignment(Pos.CENTER_RIGHT);
        for (String lang : new String[]{"EN", "CA", "ES"}) {
            Button langBtn = new Button(lang);
            langBtn.getStyleClass().add(
                    I18nManager.getCurrentLanguageCode().equalsIgnoreCase(lang) ? "btn-primary" : "btn-secondary"
            );
            langBtn.setOnAction(e -> {
                I18nManager.setLanguage(lang);
                app.showWelcomeView();
            });
            langBar.getChildren().add(langBtn);
        }
        root.setTop(langBar);

        // Center card
        VBox card = new VBox(16);
        card.getStyleClass().add("card");
        card.setMaxWidth(560);
        card.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label(I18nManager.get("app.title"));
        title.getStyleClass().add("title-label");
        title.setWrapText(true);

        Label subtitle = new Label(I18nManager.get("app.subtitle"));
        subtitle.getStyleClass().add("subtitle-label");

        // Username field
        Label userLabel = new Label(I18nManager.get("welcome.username.label"));
        userLabel.getStyleClass().add("section-label");
        TextField usernameField = new TextField(quizService.getCurrentUsername());
        usernameField.setPromptText(I18nManager.get("welcome.username.prompt"));

        // Category radio buttons (5 categories in FlowPane)
        Label catLabel = new Label(I18nManager.get("welcome.category.label"));
        catLabel.getStyleClass().add("section-label");

        ToggleGroup catGroup = new ToggleGroup();

        RadioButton rbDogs = new RadioButton(I18nManager.get("cat.dogs"));
        rbDogs.setUserData("DOGS");
        rbDogs.setToggleGroup(catGroup);

        RadioButton rbCats = new RadioButton(I18nManager.get("cat.cats"));
        rbCats.setUserData("CATS");
        rbCats.setToggleGroup(catGroup);

        RadioButton rbBirds = new RadioButton(I18nManager.get("cat.birds"));
        rbBirds.setUserData("BIRDS");
        rbBirds.setToggleGroup(catGroup);

        RadioButton rbSmallMammals = new RadioButton(I18nManager.get("cat.small_mammals"));
        rbSmallMammals.setUserData("SMALL_MAMMALS");
        rbSmallMammals.setToggleGroup(catGroup);

        RadioButton rbReptiles = new RadioButton(I18nManager.get("cat.reptiles_amphibians"));
        rbReptiles.setUserData("REPTILES_AMPHIBIANS");
        rbReptiles.setToggleGroup(catGroup);

        switch (quizService.getCurrentCategory()) {
            case "CATS" -> rbCats.setSelected(true);
            case "BIRDS" -> rbBirds.setSelected(true);
            case "SMALL_MAMMALS" -> rbSmallMammals.setSelected(true);
            case "REPTILES_AMPHIBIANS" -> rbReptiles.setSelected(true);
            default -> rbDogs.setSelected(true);
        }

        FlowPane catBox = new FlowPane(20, 10, rbDogs, rbCats, rbBirds, rbSmallMammals, rbReptiles);

        // Question amount spinner (5 to 20) with safe numeric validation
        Label amountLabel = new Label(I18nManager.get("welcome.amount.label"));
        amountLabel.getStyleClass().add("section-label");
        Spinner<Integer> amountSpinner = new Spinner<>(5, 20, 10);
        amountSpinner.setEditable(true);
        amountSpinner.setPrefWidth(100);
        configureSafeSpinner(amountSpinner, 5, 20, 10);

        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-label");
        errorLabel.setVisible(false);
        errorLabel.setManaged(false);

        // Action buttons
        Button startBtn = new Button(I18nManager.get("welcome.start"));
        startBtn.getStyleClass().add("btn-primary");
        startBtn.setMaxWidth(Double.MAX_VALUE);

        Button historyBtn = new Button(I18nManager.get("welcome.history"));
        historyBtn.getStyleClass().add("btn-secondary");
        historyBtn.setMaxWidth(Double.MAX_VALUE);

        Runnable startGameAction = () -> {
            String username = usernameField.getText();
            if (!quizService.isValidUsername(username)) {
                errorLabel.setText(I18nManager.get("error.username"));
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                usernameField.requestFocus();
                return;
            }
            errorLabel.setVisible(false);
            errorLabel.setManaged(false);

            String selectedCat = catGroup.getSelectedToggle().getUserData().toString();
            int amount = amountSpinner.getValue();

            quizService.startNewSession(username, selectedCat, I18nManager.getCurrentLanguageCode(), amount);
            app.showQuizView();
        };

        startBtn.setOnAction(e -> startGameAction.run());
        usernameField.setOnAction(e -> startGameAction.run());
        historyBtn.setOnAction(e -> app.showHistoryView());

        card.getChildren().addAll(
                title, subtitle, new Separator(),
                userLabel, usernameField,
                catLabel, catBox,
                amountLabel, amountSpinner,
                errorLabel,
                startBtn, historyBtn
        );

        VBox centerWrapper = new VBox(card);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);

        Platform.runLater(usernameField::requestFocus);
    }

    private void configureSafeSpinner(Spinner<Integer> spinner, int min, int max, int defaultValue) {
        TextFormatter<Integer> formatter = new TextFormatter<>(
                new IntegerStringConverter(),
                defaultValue,
                change -> change.getControlNewText().matches("\\d{0,2}") ? change : null
        );
        spinner.getEditor().setTextFormatter(formatter);
        spinner.focusedProperty().addListener((obs, wasFocused, isFocused) -> {
            if (!isFocused) {
                String text = spinner.getEditor().getText();
                try {
                    int val = Integer.parseInt(text);
                    if (val < min) val = min;
                    if (val > max) val = max;
                    spinner.getValueFactory().setValue(val);
                } catch (NumberFormatException ex) {
                    spinner.getValueFactory().setValue(defaultValue);
                }
            }
        });
    }

    public Parent getView() {
        return root;
    }
}