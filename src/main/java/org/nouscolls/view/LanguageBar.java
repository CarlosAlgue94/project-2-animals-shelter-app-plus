package org.nouscolls.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import org.nouscolls.service.I18nManager;

public class LanguageBar extends HBox {

    public LanguageBar(Runnable onLanguageChanged) {
        super(8);
        setAlignment(Pos.CENTER_RIGHT);

        for (String lang : new String[]{"EN", "CA", "ES"}) {
            Button langBtn = new Button(lang);
            langBtn.getStyleClass().add(
                    I18nManager.getCurrentLanguageCode().equalsIgnoreCase(lang) ? "btn-primary" : "btn-secondary"
            );
            langBtn.setOnAction(e -> {
                if (!I18nManager.getCurrentLanguageCode().equalsIgnoreCase(lang)) {
                    I18nManager.setLanguage(lang);
                    onLanguageChanged.run();
                }
            });
            getChildren().add(langBtn);
        }
    }
}