package com.example.movieapp.controllers;

import com.example.movieapp.utils.Session;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.stage.Stage;

import java.io.IOException;

public class MovieListController {

    @FXML
    private ListView<String> movieListView;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        ObservableList<String> movies = FXCollections.observableArrayList(
                "Inception", "The Dark Knight", "Interstellar", "Avengers: Endgame", "Titanic", "KGF Chapter 1", "KGF Chapter 2", "Kantara", "Ugramm", "Lucia", "Mungaru Male", "Sholay", "Dangal", "3 Idiots", "Lagaan","Baahubali: The Beginning", "Baahubali: The Conclusion","Enthiran", "Baashha", "Vikram");
        movieListView.setItems(movies);
        movieListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }

    @FXML
    private void handleNext(ActionEvent event) {
        String selectedMovie = movieListView.getSelectionModel().getSelectedItem();
        if (selectedMovie == null) {
            messageLabel.setText("Please select a movie.");
            return;
        }

        Session.setSelectedMovie(selectedMovie);
        messageLabel.setText("");
        loadScene(event, "/fxml/theatre_selection.fxml");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        Session.clearSession();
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
            messageLabel.setText("Failed to load the screen.");
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        try {
            System.out.println("Going back to movie_list.fxml...");

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            System.err.println("Failed to load movie_list.fxml:");
            e.printStackTrace();
        }
}
}
