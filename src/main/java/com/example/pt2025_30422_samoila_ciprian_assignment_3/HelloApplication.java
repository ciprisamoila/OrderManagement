package com.example.pt2025_30422_samoila_ciprian_assignment_3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Main class of the application. It contains the main() method
 */
public class HelloApplication extends Application {
    /**
     * Shows the main screen of the app
     * @param stage the stage on which the scene is shown
     * @throws IOException thrown in case of errors
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Orders app");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Main method of the app
     * @param args not used
     */
    public static void main(String[] args) {
        launch();
    }
}