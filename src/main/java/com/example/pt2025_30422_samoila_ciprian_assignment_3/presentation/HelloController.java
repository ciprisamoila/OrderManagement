package com.example.pt2025_30422_samoila_ciprian_assignment_3.presentation;

import com.example.pt2025_30422_samoila_ciprian_assignment_3.HelloApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controller for the main menu of the application
 */
public class HelloController {
    /**
     * The logger used for logging
     */
    private static final Logger LOGGER = Logger.getLogger(HelloController.class.getName());

    /**
     * Method that shows clients screen
     */
    public void onClientsButtonClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("clients-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("Clients screen");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, e.getMessage());
        }
    }

    /**
     * Method that shows products screen
     */
    public void onProductsButtonClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("products-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("Products screen");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, e.getMessage());
        }
    }

    /**
     * Method that shows orders screen
     */
    public void onOrdersButtonClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("orders-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("Orders screen");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, e.getMessage());
        }
    }

    /**
     * Method that shows bills screen
     */
    public void onBillsButtonClick() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("bills-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle("Bills screen");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, e.getMessage());
        }
    }
}