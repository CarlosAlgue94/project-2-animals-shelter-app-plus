package org.nouscolls.view;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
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
import java.util.List;
import java.util.Map;

public class WelcomeView {
    private final MainApp app;
    private final QuizService quizService;
    private final BorderPane root;

    private record CategoryItem(String code, String label, String imagePath) {}

    public WelcomeView(MainApp app, QuizService quizService) {
        this.app = app;
        this.quizService = quizService;
        this.root = new BorderPane();
        buildUI();
    }

    private void buildUI() {
        root.setPadding(new Insets(20, 40, 18, 40));

        // --- TOP BRAND HEADER (idéntico a HistoryView, QuizView y SummaryView) ---
        root.setTop(buildTopBrandBar());

        // --- RESPONSIVE BREAKPOINTS ---
        DoubleBinding containerWidth = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getWidth() - 80, 680), 1240),
                root.widthProperty()
        );
        DoubleBinding cardHeightBinding = Bindings.createDoubleBinding(
                () -> Math.min(Math.max(root.getHeight() - 165, 440), 560),
                root.heightProperty()
        );

        DoubleBinding heroWidthBinding = containerWidth.multiply(0.45);
        DoubleBinding formWidthBinding = containerWidth.multiply(0.51);

        root.widthProperty().addListener((obs, oldV, newV) -> updateBreakpointClass());
        root.heightProperty().addListener((obs, oldV, newV) -> updateBreakpointClass());

        // --- LEFT COLUMN: Responsive Hero Image Card ---
        StackPane heroPane = buildHeroImagePane(heroWidthBinding, cardHeightBinding);

        // --- RIGHT COLUMN: Outer .card container keeps rounded corners & shadow intact ---
        VBox outerCard = new VBox();
        outerCard.getStyleClass().add("card");
        outerCard.prefWidthProperty().bind(formWidthBinding);
        outerCard.maxWidthProperty().bind(formWidthBinding);
        outerCard.prefHeightProperty().bind(cardHeightBinding);
        outerCard.minHeightProperty().bind(cardHeightBinding);
        outerCard.maxHeightProperty().bind(cardHeightBinding);
        outerCard.setAlignment(Pos.CENTER);

        VBox formContent = new VBox(12);
        formContent.setAlignment(Pos.CENTER_LEFT);
        formContent.setPadding(new Insets(2, 6, 2, 2));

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

        // Accordion Category Selector with Visual Cards
        Label categoryLabel = new Label(I18nManager.get("welcome.category.label"));
        categoryLabel.getStyleClass().add("section-label");

        ObjectProperty<CategoryItem> selectedCategory = new SimpleObjectProperty<>();
        TitledPane categoryAccordion = buildCategoryAccordion(selectedCategory);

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

            CategoryItem chosen = selectedCategory.get();
            if (chosen == null) {
                return;
            }

            int questionCount = countSpinner.getValue();

            try {
                quizService.startNewSession(rawName, chosen.code(), I18nManager.getCurrentLanguageCode(), questionCount);
                app.showQuizView();
            } catch (Exception ex) {
                showError(errorLabel, ex.getMessage());
            }
        });

        formContent.getChildren().addAll(
                title, subtitle, new Separator(),
                nameLabel, nameField,
                categoryLabel, categoryAccordion,
                countLabel, countSpinner,
                errorLabel, startBtn, historyBtn
        );

        // Inner ScrollPane stays inside outerCard padding so rounded corners never break
        ScrollPane innerScroll = new ScrollPane(formContent);
        innerScroll.setFitToWidth(true);
        innerScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        innerScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        innerScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-padding: 0;");
        VBox.setVgrow(innerScroll, Priority.ALWAYS);

        outerCard.getChildren().add(innerScroll);

        HBox splitLayout = new HBox(24, heroPane, outerCard);
        splitLayout.setAlignment(Pos.CENTER);

        VBox centerWrapper = new VBox(splitLayout);
        centerWrapper.setAlignment(Pos.CENTER);
        root.setCenter(centerWrapper);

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

        LanguageBar languageBar = new LanguageBar(app::showWelcomeView);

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

    private TitledPane buildCategoryAccordion(ObjectProperty<CategoryItem> selectedCategory) {
        List<CategoryItem> items = List.of(
                new CategoryItem("DOGS", I18nManager.getCategoryName("DOGS"), "/images/cat-dogs.png"),
                new CategoryItem("CATS", I18nManager.getCategoryName("CATS"), "/images/cat-cats.png"),
                new CategoryItem("BIRDS", I18nManager.getCategoryName("BIRDS"), "/images/cat-birds.png"),
                new CategoryItem("SMALL_MAMMALS", I18nManager.getCategoryName("SMALL_MAMMALS"), "/images/cat-small-mammals.png"),
                new CategoryItem("REPTILES_AMPHIBIANS", I18nManager.getCategoryName("REPTILES_AMPHIBIANS"), "/images/cat-reptiles-amphibians.png")
        );

        String previousCat = quizService.getCurrentCategory();
        CategoryItem initial = items.stream()
                .filter(i -> i.code().equals(previousCat))
                .findFirst()
                .orElse(items.get(0));
        selectedCategory.set(initial);

        TitledPane accordion = new TitledPane();
        accordion.getStyleClass().add("category-accordion");
        accordion.setExpanded(false);
        accordion.setMaxWidth(Double.MAX_VALUE);
        accordion.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);

        Runnable refreshHeader = () -> {
            CategoryItem current = selectedCategory.get();
            HBox headerBox = new HBox(12);
            headerBox.setAlignment(Pos.CENTER_LEFT);
            StackPane miniThumb = createCroppedImageBox(current, 32, 32, 7);
            Label headerLabel = new Label(current.label());
            headerLabel.setStyle("-fx-text-fill: #25211E; -fx-font-family: 'Lato'; -fx-font-size: 14px; -fx-font-weight: bold;");
            headerBox.getChildren().addAll(miniThumb, headerLabel);
            accordion.setGraphic(headerBox);
        };
        refreshHeader.run();

        FlowPane grid = new FlowPane(10, 10);
        grid.setAlignment(Pos.CENTER);

        Map<String, VBox> cardNodes = new LinkedHashMap<>();

        for (CategoryItem item : items) {
            VBox itemCard = new VBox(0);
            itemCard.getStyleClass().add("cat-card");
            if (item.code().equals(initial.code())) {
                itemCard.getStyleClass().add("cat-card-selected");
            }
            itemCard.setPrefWidth(144);
            itemCard.setMinWidth(144);
            itemCard.setMaxWidth(144);
            itemCard.setAlignment(Pos.TOP_CENTER);

            StackPane photoPane = createTopRoundedPhoto(item, 141, 86);

            Label nameLbl = new Label(item.label());
            nameLbl.getStyleClass().add("cat-card-label");
            nameLbl.setWrapText(true);
            nameLbl.setTextOverrun(OverrunStyle.CLIP);
            nameLbl.setPrefWidth(134);
            nameLbl.setMaxWidth(134);
            nameLbl.setMinHeight(42);
            nameLbl.setPrefHeight(Region.USE_PREF_SIZE);
            nameLbl.setAlignment(Pos.CENTER);
            nameLbl.setPadding(new Insets(5, 6, 6, 6));
            nameLbl.setStyle("-fx-text-alignment: center;");

            itemCard.getChildren().addAll(photoPane, nameLbl);
            cardNodes.put(item.code(), itemCard);

            itemCard.setOnMouseClicked(e -> {
                selectedCategory.set(item);
                cardNodes.values().forEach(node -> node.getStyleClass().remove("cat-card-selected"));
                itemCard.getStyleClass().add("cat-card-selected");
                refreshHeader.run();
                accordion.setExpanded(false);
            });

            grid.getChildren().add(itemCard);
        }

        accordion.setContent(grid);
        return accordion;
    }

    private StackPane createTopRoundedPhoto(CategoryItem item, double w, double h) {
        StackPane box = new StackPane();
        box.setPrefSize(w, h);
        box.setMinSize(w, h);
        box.setMaxSize(w, h);

        InputStream stream = getClass().getResourceAsStream(item.imagePath());
        if (stream != null) {
            Image img = new Image(stream);
            ImageView iv = new ImageView(img);
            double imgRatio = img.getWidth() / img.getHeight();
            double boxRatio = w / h;

            if (imgRatio > boxRatio) {
                double cropW = img.getHeight() * boxRatio;
                iv.setViewport(new Rectangle2D((img.getWidth() - cropW) / 2.0, 0, cropW, img.getHeight()));
            } else {
                double cropH = img.getWidth() / boxRatio;
                iv.setViewport(new Rectangle2D(0, (img.getHeight() - cropH) / 2.0, img.getWidth(), cropH));
            }

            iv.setFitWidth(w);
            iv.setFitHeight(h);
            iv.setPreserveRatio(false);
            iv.setSmooth(true);

            Rectangle clip = new Rectangle(w, h);
            clip.setArcWidth(18);
            clip.setArcHeight(18);
            iv.setClip(clip);

            box.getChildren().add(iv);
        } else {
            Label fallback = new Label(item.label().substring(0, 1).toUpperCase());
            fallback.setStyle("-fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-font-size: 18px;");
            box.getChildren().add(fallback);
        }
        return box;
    }

    private StackPane createCroppedImageBox(CategoryItem item, double w, double h, double radius) {
        StackPane container = new StackPane();
        container.setPrefSize(w, h);
        container.setMinSize(w, h);
        container.setMaxSize(w, h);
        container.setStyle(
                "-fx-background-color: #8A9A86;" +
                        "-fx-background-radius: " + radius + "px;" +
                        "-fx-border-color: #6E5D4F;" +
                        "-fx-border-radius: " + radius + "px;" +
                        "-fx-border-width: 1px;"
        );

        InputStream stream = getClass().getResourceAsStream(item.imagePath());
        if (stream != null) {
            Image img = new Image(stream);
            ImageView iv = new ImageView(img);
            double innerW = w - 2;
            double innerH = h - 2;
            double minSide = Math.min(img.getWidth(), img.getHeight());
            iv.setViewport(new Rectangle2D((img.getWidth() - minSide) / 2.0, (img.getHeight() - minSide) / 2.0, minSide, minSide));
            iv.setFitWidth(innerW);
            iv.setFitHeight(innerH);
            iv.setPreserveRatio(false);
            iv.setSmooth(true);

            Rectangle clip = new Rectangle(innerW, innerH);
            clip.setArcWidth(radius * 1.8);
            clip.setArcHeight(radius * 1.8);
            iv.setClip(clip);
            container.getChildren().add(iv);
        }
        return container;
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