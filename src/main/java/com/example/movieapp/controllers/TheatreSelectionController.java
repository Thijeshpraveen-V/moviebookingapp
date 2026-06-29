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
import javafx.stage.Stage;

import java.io.IOException;

public class TheatreSelectionController {

    @FXML
    private Label movieLabel;

    @FXML
    private ListView<String> theatreListView;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        String selectedMovie = Session.getSelectedMovie();
        movieLabel.setText("Movie: " + selectedMovie);

        // For demo, simple list of theatres
        ObservableList<String> theatres = FXCollections.observableArrayList(
                "Santosh Theatre", "Urvashi Theatre", "Balaji Theatre", "Nartaki Theatre", "Plaza Theatre", "Bhumika Theatre", "Sri Balaji Theatre","PVR Orion Mall", "PVR Phoenix Marketcity", "PVR Vega City", "PVR Forum Mall", "PVR Vaishnavi Sapphire", "INOX Garuda Mall"
        );

        theatreListView.setItems(theatres);
        
    }

   @FXML
private void handleNext(ActionEvent event) {
    try {

        String selectedTheatre = theatreListView.getSelectionModel().getSelectedItem();
        Session.setSelectedTheatre(selectedTheatre);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/seat_booking.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
        

        System.out.println("Moved to Seat Booking.");
    } catch (IOException e) {
        System.err.println("Error loading seat_booking.fxml");
        e.printStackTrace();
    }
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
            

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/movie_list.fxml"));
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
