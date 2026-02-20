package laptop.jay.module3_w4_lab;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class HelloController {

    @FXML private VBox splashScreen;
    @FXML private VBox loginScreen;
    @FXML private VBox registerScreen;
    @FXML private VBox landingScreen;

    private void hideAll() {
        splashScreen.setVisible(false);
        loginScreen.setVisible(false);
        registerScreen.setVisible(false);
        landingScreen.setVisible(false);
    }

    @FXML
    private void showLogin() {
        hideAll();
        loginScreen.setVisible(true);
    }

    @FXML
    private void showRegister() {
        hideAll();
        registerScreen.setVisible(true);
    }

    @FXML
    private void showLanding() {
        hideAll();
        landingScreen.setVisible(true);
    }

    @FXML
    private void showSplash() {
        hideAll();
        splashScreen.setVisible(true);
    }
}