package org.nouscolls;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import org.nouscolls.repository.DataRepository;
import org.nouscolls.repository.DatabaseSeeder;
import org.nouscolls.repository.MongoConnection;
import org.nouscolls.repository.MongoDataRepository;
import org.nouscolls.service.I18nManager;
import org.nouscolls.service.QuizService;
import org.nouscolls.view.HistoryView;
import org.nouscolls.view.QuizView;
import org.nouscolls.view.SummaryView;
import org.nouscolls.view.WelcomeView;

import java.io.InputStream;
import java.util.Objects;

public class MainApp extends Application {
    private Stage primaryStage;
    private QuizService quizService;
    private Scene mainScene;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        InputStream iconStream = getClass().getResourceAsStream("/images/favicon.png");
        if (iconStream != null) {
            stage.getIcons().add(new Image(iconStream));
        }

        Font.loadFont(getClass().getResourceAsStream("/fonts/PatrickHand-Regular.ttf"), 16);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Lato-Regular.ttf"), 14);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Lato-Bold.ttf"), 14);

        // 1. Pantalla de carga inicial mientras se conecta o descarga MongoDB embebido
        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setStyle("-fx-progress-color: #8A9A86;");
        spinner.setPrefSize(48, 48);

        Label statusLabel = new Label("Nous Colls — Preparing database...");
        statusLabel.setStyle("-fx-font-family: 'Lato', sans-serif; -fx-font-size: 15px; -fx-font-weight: bold; -fx-text-fill: #25211E;");
        statusLabel.setWrapText(true);
        statusLabel.setTextAlignment(TextAlignment.CENTER);

        Label hintLabel = new Label("First launch may take a few seconds if starting embedded MongoDB.");
        hintLabel.setStyle("-fx-font-family: 'Lato', sans-serif; -fx-font-size: 12px; -fx-text-fill: #6E5D4F;");
        hintLabel.setWrapText(true);
        hintLabel.setTextAlignment(TextAlignment.CENTER);

        VBox loadingPane = new VBox(14, spinner, statusLabel, hintLabel);
        loadingPane.setAlignment(Pos.CENTER);
        loadingPane.setPadding(new Insets(40));
        loadingPane.setStyle("-fx-background-color: #F7F4EF;");

        this.mainScene = new Scene(loadingPane, 820, 640);
        this.mainScene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles/nous-colls.css")).toExternalForm()
        );

        stage.setTitle(I18nManager.get("app.title"));
        stage.setScene(mainScene);
        stage.setMinWidth(740);
        stage.setMinHeight(580);
        stage.show();

        Task<QuizService> initTask = new Task<>() {
            @Override
            protected QuizService call() {
                DataRepository repository = new MongoDataRepository();
                DatabaseSeeder.seedIfEmpty(repository);
                return new QuizService(repository);
            }
        };

        initTask.setOnSucceeded(event -> {
            this.quizService = initTask.getValue();
            showWelcomeView();
        });

        initTask.setOnFailed(event -> {
            Throwable error = initTask.getException();
            spinner.setVisible(false);
            spinner.setManaged(false);
            statusLabel.setText("Database connection error");
            statusLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #922B21;");
            hintLabel.setText(
                    "Could not connect to local MongoDB or start embedded MongoDB.\n" +
                            "If this is the first run without local MongoDB, check your internet connection.\n\n" +
                            (error != null ? error.getMessage() : "")
            );
        });

        Thread backgroundThread = new Thread(initTask, "mongodb-init-thread");
        backgroundThread.setDaemon(true);
        backgroundThread.start();
    }

    public void showWelcomeView() {
        primaryStage.setTitle(I18nManager.get("app.title"));
        mainScene.setRoot(new WelcomeView(this, quizService).getView());
    }

    public void showQuizView() {
        mainScene.setRoot(new QuizView(this, quizService).getView());
    }

    public void showSummaryView() {
        mainScene.setRoot(new SummaryView(this, quizService).getView());
    }

    public void showHistoryView() {
        mainScene.setRoot(new HistoryView(this, quizService).getView());
    }

    @Override
    public void stop() {
        MongoConnection.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}