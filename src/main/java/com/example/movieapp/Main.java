package com.example.movieapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the login.fxml file
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));

        // Create the scene and add CSS
        Scene scene = new Scene(root);

        // Load the CSS file correctly
        String css = getClass().getResource("/styles/style.css").toExternalForm();
        scene.getStylesheets().add(css);

        // Set stage properties
        primaryStage.setScene(scene);
        primaryStage.setTitle("Movie Booking App");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
