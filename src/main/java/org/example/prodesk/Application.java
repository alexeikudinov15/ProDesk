package org.example.prodesk;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("/org/example/prodesk/auth/login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 520, 340);

        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("styles/style.css")).toExternalForm());
        stage.setTitle("ProDesk");
        stage.setScene(scene);
        stage.setMinWidth(520);
        stage.setMinHeight(340);
        stage.show();
    }
}
