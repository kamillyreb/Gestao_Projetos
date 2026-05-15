package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    public static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        stage.setTitle("Sistema de Gestao de Projetos e Equipes");
        stage.setMinWidth(640);
        stage.setMinHeight(480);
        showScene(new LoginView().getScene());
    }

    public static void showScene(Scene scene) {
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
