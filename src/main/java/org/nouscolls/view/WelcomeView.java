package org.nouscolls.view;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import org.nouscolls.MainApp;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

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
        // Top language switcher with bottom breathing room
        LanguageBar languageBar = new LanguageBar(app::showWelcomeView);
        BorderPane.setMargin(languageBar, new Insets(0, 0, 16, 0));
        root.setTop(languageBar);
        root.setPadding(new Insets(18, 36, 24, 36));

        // --- RESPONSIVE BREAKPOINTS (Simulating CSS Media Queries) ---
        DoubleBinding containerWidth = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getWidth() - 72, 680), 1240),
                root.widthProperty()
        );
        DoubleBinding cardHeightBinding = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getHeight() - 120, 460), 570),
                root.heightProperty()
        );

        DoubleBinding heroWidthBinding = containerWidth.multiply(0.45);
        DoubleBinding formWidthBinding = containerWidth.multiply(0.51);

        // Toggle .compact CSS class below 1024px width or 660px height
        root.widthProperty().addListener((obs, oldV, newV) -> updateBreakpointClass());
        root.heightProperty().addListener((obs, oldV, newV) -> updateBreakpointClass());

        // --- LEFT COLUMN: Responsive Hero Image Card ---
        StackPane heroPane = buildHeroImagePane(heroWidthBinding, cardHeightBinding);

        // --- RIGHT COLUMN: Responsive Configuration Card ---
        VBox card = new VBox(12);
        card.getStyleClass().add("card");
        card.prefWidthProperty().bind(formWidthBinding);
        card.maxWidthProperty().bind(formWidthBinding);
        card.prefHeightProperty().bind(cardHeightBinding);
        card.minHeightProperty().bind(cardHeightBinding);
        card.maxHeightProperty().bind(cardHeightBinding);
        card.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label(I18nManager.get("app.title"));
        title.getStyleClass().add("title-label");
        title.setWrapText(true);
        title.setMinHeight(Region.USE_PREF_SIZE);

        Label subtitle = new Label(I18nManager.get("app.subtitle"));
        subtitle.getStyleClass().add("subtitle-label");
        subtitle.setWrapText(true);
        subtitle.setMinHeight(Region.USE_PREF_SIZE);

        // Player name input
        Label nameLabel = new Label(I18nManager.get("welcome.username.label"));
        nameLabel.getStyleClass().add("section-label");

        TextField nameField = new TextField();
        nameField.setPromptText(I18nManager.get("welcome.username.prompt"));
        if (quizService.getCurrentUsername() != null && !quizService.getCurrentUsername().isBlank()) {
            nameField.setText(quizService.getCurrentUsername());
        }

        // Category radio buttons
        Label categoryLabel = new Label(I18nManager.get("welcome.category.label"));
        categoryLabel.getStyleClass().add("section-label");

        ToggleGroup categoryGroup = new ToggleGroup();
        Map<String, String> categories = new LinkedHashMap<>();
        categories.put("DOGS", I18nManager.getCategoryName("DOGS"));
        categories.put("CATS", I18nManager.getCategoryName("CATS"));
        categories.put("BIRDS", I18nManager.getCategoryName("BIRDS"));
        categories.put("SMALL_MAMMALS", I18nManager.getCategoryName("SMALL_MAMMALS"));
        categories.put("REPTILES_AMPHIBIANS", I18nManager.getCategoryName("REPTILES_AMPHIBIANS"));

        FlowPane categoryPane = new FlowPane(14, 8);
        String previousCat = quizService.getCurrentCategory();
        boolean firstSelected = false;

        for (Map.Entry<String, String> entry : categories.entrySet()) {
            RadioButton rb = new RadioButton(entry.getValue());
            rb.setUserData(entry.getKey());
            rb.setToggleGroup(categoryGroup);
            if (previousCat != null && previousCat.equals(entry.getKey())) {
                rb.setSelected(true);
                firstSelected = true;
            }
            categoryPane.getChildren().add(rb);
        }
        if (!firstSelected && !categoryGroup.getToggles().isEmpty()) {
            categoryGroup.getToggles().get(0).setSelected(true);
        }

        // Number of questions spinner
        Label countLabel = new Label(I18nManager.get("welcome.amount.label"));
        countLabel.getStyleClass().add("section-label");

        Spinner<Integer> countSpinner = new Spinner<>(5, 15, 10);
        countSpinner.setEditable(true);
        countSpinner.setPrefWidth(130);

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
        historyBtn.setOnAction(e -> app.showHistoryView());

        startBtn.setOnAction(e -> {
            String rawName = nameField.getText() == null ? "" : nameField.getText().trim();
            if (rawName.isEmpty() || rawName.length() > 20) {
                showError(errorLabel, I18nManager.get("error.username"));
                return;
            }

            Toggle selectedToggle = categoryGroup.getSelectedToggle();
            if (selectedToggle == null) {
                return;
            }

            String categoryCode = (String) selectedToggle.getUserData();
            int questionCount = countSpinner.getValue();

            try {
                quizService.startNewSession(rawName, categoryCode, I18nManager.getCurrentLanguageCode(), questionCount);
                app.showQuizView();
            } catch (Exception ex) {
                showError(errorLabel, ex.getMessage());
            }
        });

        card.getChildren().addAll(
                title, subtitle, new Separator(),
                nameLabel, nameField,
                categoryLabel, categoryPane,
                countLabel, countSpinner,
                errorLabel, startBtn, historyBtn
        );

        HBox splitLayout = new HBox(24, heroPane, card);
        splitLayout.setAlignment(Pos.CENTER);

        VBox centerWrapper = new VBox(splitLayout);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);
    }

    private void updateBreakpointClass() {
        boolean isCompact = root.getWidth() < 1024 || root.getHeight() < 670;
        if (isCompact) {
            if (!root.getStyleClass().contains("compact")) {
                root.getStyleClass().add("compact");
            }
        } else {
            root.getStyleClass().remove("compact");
        }
    }

    private StackPane buildHeroImagePane(DoubleBinding widthBinding, DoubleBinding heightBinding) {
        StackPane heroContainer = new StackPane();
        heroContainer.prefWidthProperty().bind(widthBinding);
        heroContainer.maxWidthProperty().bind(widthBinding);
        heroContainer.prefHeightProperty().bind(heightBinding);
        heroContainer.minHeightProperty().bind(heightBinding);
        heroContainer.maxHeightProperty().bind(heightBinding);
        heroContainer.setStyle(
                "-fx-background-color: #8A9A86;" +
                        "-fx-background-radius: 16px;" +
                        "-fx-border-color: #6E5D4F;" +
                        "-fx-border-radius: 16px;" +
                        "-fx-border-width: 1.5px;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(37, 33, 30, 0.16), 18, 0, 0, 6);"
        );

        InputStream imgStream = getClass().getResourceAsStream("/images/hero-shelter.jpg");
        if (imgStream != null) {
            Image image = new Image(imgStream);
            ImageView imageView = new ImageView(image);
            imageView.setPreserveRatio(false);
            imageView.setSmooth(true);

            Rectangle clip = new Rectangle();
            clip.setArcWidth(29);
            clip.setArcHeight(29);
            imageView.setClip(clip);

            widthBinding.addListener((obs, oldW, newW) ->
                    updateHeroViewport(imageView, clip, image, newW.doubleValue(), heightBinding.get()));
            heightBinding.addListener((obs, oldH, newH) ->
                    updateHeroViewport(imageView, clip, image, widthBinding.get(), newH.doubleValue()));
            updateHeroViewport(imageView, clip, image, 400, 520);

            heroContainer.getChildren().add(imageView);
        } else {
            Label placeholder = new Label("Nous Colls\nProtectora d'Animals");
            placeholder.getStyleClass().add("title-label");
            placeholder.setStyle("-fx-text-alignment: center;");
            heroContainer.getChildren().add(placeholder);
        }

        return heroContainer;
    }

    private void updateHeroViewport(ImageView imageView, Rectangle clip, Image image, double boxW, double boxH) {
        double targetWidth = Math.max(boxW - 3, 100);
        double targetHeight = Math.max(boxH - 3, 100);

        double imgRatio = image.getWidth() / image.getHeight();
        double boxRatio = targetWidth / targetHeight;

        if (imgRatio > boxRatio) {
            double cropWidth = image.getHeight() * boxRatio;
            double cropX = (image.getWidth() - cropWidth) / 2.0;
            imageView.setViewport(new Rectangle2D(cropX, 0, cropWidth, image.getHeight()));
        } else {
            double cropHeight = image.getWidth() / boxRatio;
            double cropY = (image.getHeight() - cropHeight) / 2.0;
            imageView.setViewport(new Rectangle2D(0, cropY, image.getWidth(), cropHeight));
        }

        imageView.setFitWidth(targetWidth);
        imageView.setFitHeight(targetHeight);
        clip.setWidth(targetWidth);
        clip.setHeight(targetHeight);
    }

    private void showError(Label label, String message) {
        label.setText(message);
        label.setVisible(true);
        label.setManaged(true);
    }

    public Parent getView() {
        return root;
    }
}