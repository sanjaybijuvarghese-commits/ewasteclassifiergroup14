package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.animation.FadeTransition;
import javafx.util.Duration;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
    	
    	
    	 
        primaryStage = stage;
        primaryStage.setTitle("E-Waste Classification System");
        switchScene("login1.fxml");
        
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    public static void switchScene(String fxml) throws Exception {
        Parent newRoot = FXMLLoader.load(
            Main.class.getResource(fxml)
        );

        // If no scene yet, just set it
        if (primaryStage.getScene() == null) {
            primaryStage.setScene(new Scene(newRoot));
            return;
        }

        // Fade out old, then swap, then fade in new
        Parent oldRoot = primaryStage.getScene().getRoot();

        FadeTransition fadeOut = new FadeTransition(Duration.millis(200), oldRoot);
        fadeOut.setFromValue(1);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(e -> {
            primaryStage.getScene().setRoot(newRoot);
            newRoot.setOpacity(0);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(200), newRoot);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);
            fadeIn.play();
        });

        fadeOut.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}