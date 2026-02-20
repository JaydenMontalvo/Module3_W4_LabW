package laptop.jay.module3_w4_lab;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 340);
        stage.setTitle("Lab Assignment");
        stage.setScene(scene);
        stage.setResizable(false);
        scene.getStylesheets().add(HelloApplication.class.getResource("style.css").toExternalForm());
        stage.show();
    }
}
