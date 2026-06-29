package com.example.movieapp.controllers;

import com.example.movieapp.models.User;
import com.example.movieapp.utils.JSONUtils;
import com.example.movieapp.utils.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label loginMessage;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            loginMessage.setText("Please enter both username and password.");
            return;
        }

        User user = JSONUtils.findUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            Session.setLoggedInUser(username);
            loginMessage.setText("");
            loadScene(event, "/fxml/movie_list.fxml"); // go to movie selection screen
        } else {
            loginMessage.setText("Invalid username or password.");
        }
    }

    @FXML
    private void handleSignup(ActionEvent event) {
        loadScene(event, "/fxml/signup.fxml");
    }

    private void loadScene(ActionEvent event, String fxmlPath) {
        try {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
        Scene scene = new Scene(root);

        // Add this line to apply the CSS
        scene.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    } 
    catch (IOException e) {
        e.printStackTrace();
    }
    }
}
