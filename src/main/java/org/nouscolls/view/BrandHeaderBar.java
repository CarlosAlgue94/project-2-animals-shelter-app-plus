package org.nouscolls.view;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.nouscolls.service.I18nManager;

import java.io.InputStream;

public class BrandHeaderBar extends HBox {

    private static final String LOGO_PATH = "/images/logo-nous-colls.png";
    private static final double MAX_LOGO_HEIGHT = 118.0;
    private static final double MIN_LOGO_HEIGHT = 72.0;

    public BrandHeaderBar(Runnable onLanguageChanged) {
        Node brandLeft = buildBrandNode();

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label mottoLabel = new Label(I18nManager.get("brand.motto"));
        mottoLabel.setStyle("-fx-font-family: 'Patrick Hand', 'Lato', sans-serif; -fx-font-size: 14px; -fx-text-fill: #25211E;");

        LanguageBar languageBar = new LanguageBar(onLanguageChanged);

        HBox rightHeader = new HBox(18, mottoLabel, languageBar);
        rightHeader.setAlignment(Pos.CENTER_RIGHT);
        rightHeader.setPadding(new Insets(6, 0, 0, 0));

        getChildren().addAll(brandLeft, spacer, rightHeader);
        setAlignment(Pos.TOP_CENTER);
        setPadding(new Insets(0, 0, 10, 0));
    }

    private Node buildBrandNode() {
        InputStream stream = getClass().getResourceAsStream(LOGO_PATH);
        if (stream != null) {
            Image logoImg = new Image(stream);
            ImageView logoView = new ImageView(logoImg);
            logoView.setFitHeight(MAX_LOGO_HEIGHT);
            logoView.setPreserveRatio(true);
            logoView.setSmooth(true);

            // Escala automáticamente el logo entre 72px y 118px según el tamaño de la ventana
            sceneProperty().addListener((obs, oldScene, newScene) -> {
                if (newScene != null) {
                    bindResponsiveLogoHeight(logoView, newScene);
                }
            });
            if (getScene() != null) {
                bindResponsiveLogoHeight(logoView, getScene());
            }

            return logoView;
        }

        // Fallback si no se encuentra la imagen
        Label pawIcon = new Label("🐾");
        pawIcon.setStyle("-fx-font-size: 20px; -fx-text-fill: #8A9A86;");
        Label brandTitle = new Label("Nous Colls");
        brandTitle.setStyle("-fx-font-family: 'Patrick Hand', 'Lato', sans-serif; -fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #25211E;");
        Label brandSub = new Label(I18nManager.get("brand.shelter"));
        brandSub.setStyle("-fx-font-size: 8.5px; -fx-font-weight: bold; -fx-text-fill: #25211E;");
        HBox fallback = new HBox(8, pawIcon, new VBox(0, brandTitle, brandSub));
        fallback.setAlignment(Pos.CENTER_LEFT);
        return fallback;
    }

    private void bindResponsiveLogoHeight(ImageView logoView, Scene scene) {
        DoubleBinding dynamicHeight = Bindings.createDoubleBinding(() -> {
            double byWidth = scene.getWidth() * 0.105;
            double byHeight = scene.getHeight() * 0.155;
            double target = Math.min(byWidth, byHeight);
            return Math.max(MIN_LOGO_HEIGHT, Math.min(MAX_LOGO_HEIGHT, target));
        }, scene.widthProperty(), scene.heightProperty());

        logoView.fitHeightProperty().bind(dynamicHeight);
    }
}