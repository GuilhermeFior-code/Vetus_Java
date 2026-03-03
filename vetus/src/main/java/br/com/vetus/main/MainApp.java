package br.com.vetus.main;

import br.com.vetus.util.NavigationUtil;
import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        NavigationUtil.setStage(primaryStage);
        primaryStage.setTitle("Vetus - Gestão de ILPI");
        NavigationUtil.navigate("login");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
