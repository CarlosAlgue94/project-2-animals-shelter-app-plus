package org.nouscolls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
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

        DataRepository repository = new MongoDataRepository();
        DatabaseSeeder.seedIfEmpty(repository);
        this.quizService = new QuizService(repository);

        WelcomeView welcomeView = new WelcomeView(this, quizService);
        Font.loadFont(getClass().getResourceAsStream("/fonts/PatrickHand-Regular.ttf"), 16);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Lato-Regular.ttf"), 14);
        Font.loadFont(getClass().getResourceAsStream("/fonts/Lato-Bold.ttf"), 14);
        this.mainScene = new Scene(welcomeView.getView(), 820, 640);
        this.mainScene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles/nous-colls.css")).toExternalForm()
        );

        stage.setTitle(I18nManager.get("app.title"));
        stage.setScene(mainScene);
        stage.setMinWidth(740);
        stage.setMinHeight(580);
        stage.show();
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