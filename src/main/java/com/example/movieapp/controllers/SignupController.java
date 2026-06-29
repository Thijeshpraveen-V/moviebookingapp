package com.example.movieapp.controllers;

import com.example.movieapp.models.User;
import com.example.movieapp.utils.JSONUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class SignupController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField emailOrPhoneField;

    @FXML
    private void handleSignup(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String emailOrPhone = emailOrPhoneField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || emailOrPhone.isEmpty()) {
            showAlert("Validation Error", "All fields are required.");
            return;
        }

        List<User> users = JSONUtils.loadUsers();
        boolean userExists = users.stream()
                .anyMatch(u -> u.getUsername().equalsIgnoreCase(username));

        if (userExists) {
            showAlert("Error", "Username already exists. Please choose another.");
            return;
        }

        User newUser = new User(username, password, emailOrPhone);
        JSONUtils.addUser(newUser);

        showAlert("Success", "Signup successful! Please login.");

        // Redirect to login
        loadScene(event, "/fxml/login.fxml");
    }

    @FXML
    private void handleBackToLogin(ActionEvent event) {
        loadScene(event, "/fxml/login.fxml");
    }

    private void loadScene(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to load the screen.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
