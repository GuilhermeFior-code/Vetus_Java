package br.com.vetus.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class NavigationUtil {
    private static Stage stage;

    public static void setStage(Stage stage) {
        NavigationUtil.stage = stage;
    }

    public static void navigate(String fxml) {
        try {
            Parent root = FXMLLoader.load(NavigationUtil.class.getResource("/br/com/vetus/view/" + fxml + ".fxml"));
            Scene scene = stage.getScene();
            if (scene == null) {
                scene = new Scene(root);
                stage.setScene(scene);
            } else {
                stage.getScene().setRoot(root);
            }
            stage.sizeToScene();
            stage.centerOnScreen();
        } catch (IOException e) {
            AlertUtil.showError("Erro de Navegação", "Não foi possível carregar a tela: " + fxml);
            e.printStackTrace();
        }
    }
}
